<!--非处方出库-->
<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-row class="nowrap">
        <!-- <el-form-item label="助记码" prop="pinyin">
        <el-input
          v-model="queryParams.pinyin"
          placeholder="请输入助记码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="药品编码" prop="drugCode">
        <el-input
          v-model="queryParams.drugCode"
          placeholder="请输入药品编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="药品名称" prop="drugName">
        <el-input
          v-model="queryParams.drugName"
          placeholder="请输入药品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库级别" prop="warehouseType">
        <el-select v-model="queryParams.warehouseType" placeholder="请选择仓库级别">
          <el-option
            v-for="dict in dict.type.warehouse_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
            clearable
            @keyup.enter.native="handleQuery"
          ></el-option>
        </el-select>
      </el-form-item>
      
      <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
      </el-row>
      <el-form-item label="搜索类型" prop="orderType" v-if="gaojiSearch">
          <el-select v-model="queryParams.orderType" placeholder="请选择搜索类型" clearable @change="handleQuery">
            <el-option v-for="dict in dict.type.search_type" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="出库类型" prop="outType" v-if="gaojiSearch">
          <el-select v-model="queryParams.outType" placeholder="请选择出库类型" clearable @change="handleQuery">
            <el-option v-for="dict in dict.type.out_type" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="出库时间" v-if="gaojiSearch">
        <el-date-picker
          v-model="dateRange"
          style="width: 240px"
          value-format="yyyy-MM-dd HH:mm:ss"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="['00:00:00', '23:59:59']"
        ></el-date-picker>
      </el-form-item>

    </el-form>

<!--    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['dec:outWarehouse:add']"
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
          v-hasPermi="['dec:outWarehouse:edit']"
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
          v-hasPermi="['dec:outWarehouse:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:outWarehouse:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>-->

    <el-table v-loading="loading" :data="outWarehouseList" @selection-change="handleSelectionChange" :cell-style="{padding:'5px 0'}" border>
<!--      <el-table-column type="selection" width="55" align="center" />-->
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="助记码" align="center" prop="pinyin" />
      <el-table-column label="药品编码" align="center" prop="drugCode"  width="200"/>
      <el-table-column label="药品名称" align="center" prop="drugName" />
      <el-table-column label="药品规格" align="center" prop="drugSpecifications" />
      <el-table-column label="药品单位" align="center" prop="drugUnit" />
      <el-table-column label="成本单价" align="center" prop="drugSechengPrice" />
      <el-table-column label="零售单价" align="center" prop="drugSellingPrice" />
      <el-table-column label="出库数量" align="center" prop="drugAmount" :show-overflow-tooltip="true" width="100">
        <template slot-scope="scope">
          <span>{{ Number(scope.row.drugAmount) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="仓库级别" align="center" prop="warehouseType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.warehouse_type" :value="scope.row.warehouseType"/>
        </template>
      </el-table-column>
      <el-table-column label="出库说明" align="center" prop="outboundRemark" :show-overflow-tooltip="true" />
      <el-table-column label="出库类型" align="center" prop="outType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.out_type" :value="scope.row.outType"/>
        </template>
      </el-table-column>
      <el-table-column label="出库医院" align="center" prop="hospitalCode"  width="130">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.hospital_dict" :value="scope.row.hospitalCode"/>
        </template>
      </el-table-column>
<!--      <el-table-column label="出库类型" align="center" prop="outboundType" />-->
      <el-table-column label="出库时间" align="center" prop="createTime" width="180">
<!--        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>-->
      </el-table-column>
<!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:outWarehouse:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:outWarehouse:remove']"
          >删除</el-button>
        </template>
      </el-table-column>-->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改出库信息对话框 -->
<!--    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="医院名称" prop="receiveHospital">
          <el-input v-model="form.receiveHospital" placeholder="请输入医院名称" />
        </el-form-item>
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="form.prescriptionNo" placeholder="请输入处方号" />
        </el-form-item>
        <el-form-item label="药品编码" prop="drugCode">
          <el-input v-model="form.drugCode" placeholder="请输入药品编码" />
        </el-form-item>
        <el-form-item label="药品名称" prop="drugName">
          <el-input v-model="form.drugName" placeholder="请输入药品名称" />
        </el-form-item>
        <el-form-item label="药品规格" prop="drugSpecifications">
          <el-input v-model="form.drugSpecifications" placeholder="请输入药品规格" />
        </el-form-item>
        <el-form-item label="药品单位" prop="drugUnit">
          <el-input v-model="form.drugUnit" placeholder="请输入药品单位" />
        </el-form-item>
        <el-form-item label="零售单价" prop="drugSellingPrice">
          <el-input-number style="width: 480px" :min="0" :precision="2" v-model="form.drugSellingPrice" placeholder="请输入零售单价" />
        </el-form-item>
        <el-form-item label="药品数量" prop="drugAmount">
          <el-input-number style="width: 480px" :min="1" :precision="0" v-model="form.drugAmount" placeholder="请输入药品数量" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>-->
  </div>
</template>

<script>
import { listOutWarehouse, getOutWarehouse, delOutWarehouse, addOutWarehouse, updateOutWarehouse } from "@/api/decUser/outWarehouse";

export default {
  name: "OutWarehouse",
  dicts: ['warehouse_type','search_type','out_type','hospital_dict'],
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      drugNames: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 出库信息表格数据
      outWarehouseList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 日期范围
      dateRange: [],
      gaojiSearch: false, // 是否显示高级搜索内容
      activeModel: 'flood',
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        receiveHospital: undefined,
        prescriptionNo: undefined,
        outboundType: "0",
        warehouseType: "1"
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        receiveHospital: [
          { required: true, message: "医院名称不能为空", trigger: "blur" }
        ],
        prescriptionNo: [
          { required: true, message: "处方号不能为空", trigger: "blur" }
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
        drugSellingPrice: [
          { required: true, message: "零售单价不能为空", trigger: "blur" }
        ],
        drugAmount: [
          { required: true, message: "药品数量不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    onRadioChange(e) {
      if (this.activeModel === e) {
        this.activeModel = ''
        this.gaojiSearch = true
        return
      } else {
        this.activeModel = e
        this.gaojiSearch = false
      }
    },
    /** 查询出库信息列表 */
    getList() {
      this.loading = true;
      listOutWarehouse(this.queryParams).then(response => {
        this.outWarehouseList = response.rows;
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
        receiveHospital: undefined,
        prescriptionNo: undefined,
        drugCode: undefined,
        drugName: undefined,
        drugSpecifications: undefined,
        drugUnit: undefined,
        drugSellingPrice: 0,
        drugAmount: 1,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        prescriptionDetailId: undefined,
        drugInfoId: undefined
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      if (this.dateRange && this.dateRange.length > 0) {
        this.queryParams.beginTime = this.dateRange[0];
        this.queryParams.endTime = this.dateRange[1];
      } else {
        this.queryParams.beginTime = undefined;
        this.queryParams.endTime = undefined;
      }
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.drugNames = selection.map(item => item.drugName)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加出库信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getOutWarehouse(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改出库信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateOutWarehouse(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addOutWarehouse(this.form).then(response => {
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
      const drugNames = row.drugName || this.drugNames.join(',');
      this.$modal.confirm('是否确认删除药品名称为"' + drugNames + '"的数据项？').then(() => {
        this.loading = true;
        return delOutWarehouse(ids);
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
      this.download('dec/outWarehouse/export', {
        ...this.queryParams
      }, `outWarehouse_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
<style scoped>
.el-form /deep/ .el-row {
  display: flex;
}
.nowrap /deep/ .el-form-item {
  display: flex;
}
.nowrap /deep/ .el-form-item__label {
  white-space: nowrap;
}
</style>