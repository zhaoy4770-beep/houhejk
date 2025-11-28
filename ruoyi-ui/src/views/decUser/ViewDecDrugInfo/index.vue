<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="药品编码" prop="drugCode">
        <el-input v-model="queryParams.drugCode" placeholder="请输入药品编码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="药品名称" prop="drugName">
        <el-input v-model="queryParams.drugName" placeholder="请输入药品名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="供货商" prop="drugSupplier">
        <el-select v-model="queryParams.drugSupplier" placeholder="请选择供货商" clearable :style="{ width: '100%' }"
          filterable>
          <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label"
            :value="dict.value"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="生产厂商" prop="drugProducer">
        <el-select v-model="queryParams.drugProducer" placeholder="请选择生产厂商" clearable :style="{ width: '100%' }"
          filterable>
          <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label"
            :value="dict.label"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <!-- <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['decUser:ViewDecDrugInfo:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['decUser:ViewDecDrugInfo:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['decUser:ViewDecDrugInfo:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['decUser:ViewDecDrugInfo:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ViewDecDrugInfoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="药品类型" align="center" prop="drugType" width="110">
        <el-table-column label="drug_type" align="center" prop="drugType"  width="110">
          <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_medicinal_type" :value="scope.row.drugType" />
        </template>
        </el-table-column>
      </el-table-column>
      <el-table-column label="药品编码" align="center" prop="drugCode" >
        <el-table-column label="drug_code" align="center" prop="drugCode" ></el-table-column>
      </el-table-column>
      <el-table-column label="药品名称" align="center" prop="drugName" >
      <el-table-column label="drug_name" align="center" prop="drugName" />
      </el-table-column>
      <el-table-column label="药品规格" align="center" prop="drugSpecifications" >
      <el-table-column label="drug_specifications" align="center" prop="drugSpecifications" />

      </el-table-column>
      <el-table-column label="药品单位" align="center" prop="drugUnit" >
      <el-table-column label="drug_unit" align="center" prop="drugUnit" />

      </el-table-column>
      <el-table-column label="供货商" align="center" prop="drugSupplier" >
      <el-table-column label="drug_supplier" align="center" prop="drugSupplier" />

      </el-table-column>
      <el-table-column label="生产厂商" align="center" prop="drugProducer" >
      <el-table-column label="drug_producer" align="center" prop="drugProducer" />

      </el-table-column>

      <el-table-column label="产地" align="center" prop="drugOrigin" >
      <el-table-column label="drug_origin" align="center" prop="drugOrigin" />

      </el-table-column>
      <!-- <el-table-column label="状态" align="center" prop="status" /> -->
      <el-table-column label="状态" align="center" prop="status" width="110">
          <!-- <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status" />
        </template> -->
        <el-table-column label="status" align="center" prop="status" width="110">
          <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status" />
        </template>
      </el-table-column>
      </el-table-column>
      <el-table-column label="拼音助记码" align="center" prop="pinyin" >
      <el-table-column label="pinyin" align="center" prop="pinyin" />

      </el-table-column>
      <el-table-column label="零售单价" align="center" prop="drugSellingPrice" >
      <el-table-column label="drug_selling_price" align="center" prop="drugSellingPrice" />

      </el-table-column>
      <el-table-column label="成本单价" align="center" prop="drugSechengPrice" >
      <el-table-column label="drug_secheng_price" align="center" prop="drugSechengPrice" />
      </el-table-column>
      <el-table-column label="药品库存" align="center" prop="drugAmount" >
      <el-table-column label="drug_amount" align="center" prop="drugAmount" />
      </el-table-column>
      <el-table-column label="修改时间" align="center" prop="updateTime" >
      <el-table-column label="update_time" align="center" prop="updateTime" />
      </el-table-column>
      
      <!-- <el-table-column label="1:一级库房;2:二级药房" align="center" prop="warehouseType" /> -->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['decUser:ViewDecDrugInfo:edit']">查看</el-button>
          <!-- <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['decUser:ViewDecDrugInfo:remove']"
          >删除</el-button> -->
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <!-- 添加或修改药品信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="710px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px" :inline="true" class="dialogForm">
        <el-form-item label="药品编码" prop="drugCode">
          <el-input v-model="form.drugCode" placeholder="请输入药品编码" disabled/>
        </el-form-item>
        <el-form-item label="药品名称" prop="drugName">
          <el-input v-model="form.drugName" placeholder="请输入药品名称" disabled/>
        </el-form-item>
        <el-form-item label="药品类型" prop="drugType">
          <el-select v-model="form.drugType" placeholder="请选择药品类型" clearable :style="{width: '100%'}" filterable disabled>
            <el-option v-for="dict in dict.type.dec_medicinal_type" :key="dict.value" :label="dict.label" :value="dict.value" ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="药品规格" prop="drugSpecifications">
          <el-input v-model="form.drugSpecifications" placeholder="请输入药品规格" disabled/>
        </el-form-item>
        <el-form-item label="药品单位" prop="drugUnit">
          <el-input v-model="form.drugUnit" placeholder="请输入药品单位" disabled/>
        </el-form-item>
        <el-form-item label="供货商" prop="drugSupplier">
          <el-select v-model="form.drugSupplier" placeholder="请选择供货商" clearable :style="{width: '100%'}" filterable disabled>
            <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label" :value="dict.label" ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="生产厂商" prop="drugProducer">
          <el-select v-model="form.drugProducer" placeholder="请选择生产厂商" clearable :style="{width: '100%'}" filterable disabled>
            <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label" :value="dict.label" ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="产地" prop="drugOrigin">
          <el-input v-model="form.drugOrigin" placeholder="请输入产地" disabled/>
        </el-form-item>
        <el-form-item label="货位号" prop="drugPlace">
          <el-input v-model="form.drugPlace" placeholder="请输入货位号" disabled/>
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status" disabled>
            <el-radio
              v-for="dict in dict.type.sys_normal_disable"
              :key="dict.value"
              :label="dict.value"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <!-- <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button> -->
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listViewDecDrugInfo, getViewDecDrugInfo, delViewDecDrugInfo, addViewDecDrugInfo, updateViewDecDrugInfo } from "@/api/decUser/ViewDecDrugInfo";

export default {
  dicts: ['dec_supplier', 'dec_manufacturer', 'dec_medicinal_type','sys_normal_disable'],
  name: "ViewDecDrugInfo",
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 药材视图表格数据
      ViewDecDrugInfoList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        drugType: undefined,
        drugCode: undefined,
        drugName: undefined,
        drugSpecifications: undefined,
        drugUnit: undefined,
        drugSupplier: undefined,
        drugOrigin: undefined,
        status: undefined,
        pinyin: undefined,
        drugSellingPrice: undefined,
        drugSechengPrice: undefined,
        warehouseType: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "药品字典id不能为空", trigger: "blur" }
        ],
        drugType: [
          { required: true, message: "药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义不能为空", trigger: "change" }
        ],
        drugCode: [
          { required: true, message: "药品编码不能为空", trigger: "blur" }
        ],
        drugName: [
          { required: true, message: "药品名称不能为空", trigger: "blur" }
        ],
        drugSpecifications: [
          { required: true, message: "药品规格不能为空", trigger: "blur" }
        ],
        drugUnit: [
          { required: true, message: "药品单位不能为空", trigger: "blur" }
        ],
        drugSupplier: [
          { required: true, message: "供货商不能为空", trigger: "blur" }
        ],
        drugOrigin: [
          { required: true, message: "产地不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "状态不能为空", trigger: "change" }
        ],
        pinyin: [
          { required: true, message: "拼音助记码不能为空", trigger: "blur" }
        ],
        drugSellingPrice: [
          { required: true, message: "零售单价不能为空", trigger: "blur" }
        ],
        drugSechengPrice: [
          { required: true, message: "成本单价不能为空", trigger: "blur" }
        ],
        createBy: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        createTime: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        warehouseType: [
          { required: true, message: "1:一级库房;2:二级药房不能为空", trigger: "change" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询药材视图列表 */
    getList() {
      this.loading = true;
      listViewDecDrugInfo(this.queryParams).then(response => {
        this.ViewDecDrugInfoList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        drugType: undefined,
        drugCode: undefined,
        drugName: undefined,
        drugSpecifications: undefined,
        drugUnit: undefined,
        drugSupplier: undefined,
        drugOrigin: undefined,
        status: undefined,
        pinyin: undefined,
        drugSellingPrice: undefined,
        drugSechengPrice: undefined,
        createBy: undefined,
        createTime: undefined,
        warehouseType: undefined
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加药材视图";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getViewDecDrugInfo(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改药材视图";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateViewDecDrugInfo(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addViewDecDrugInfo(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除药材视图编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delViewDecDrugInfo(ids);
      }).then(() => {
        this.loading = false;
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      }).finally(() => {
        this.loading = false;
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('decUser/ViewDecDrugInfo/export', {
        ...this.queryParams
      }, `ViewDecDrugInfo_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
<style scoped>
/* 弹窗input长度 */
.dialogForm /deep/ .el-form-item__content, .dialogForm /deep/ .el-select {
  width: 240px;
}
</style>