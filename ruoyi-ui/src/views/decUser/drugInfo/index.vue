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
        <el-form-item label="药品名称" prop="drugName">
          <el-input v-model="queryParams.drugName" placeholder="请输入药品名称" clearable @keyup.enter.native="handleQuery" />
        </el-form-item>
        <el-form-item label="药品编码" prop="drugCode">
          <el-input v-model="queryParams.drugCode" placeholder="请输入药品编码" clearable @keyup.enter.native="handleQuery" />
        </el-form-item>
        <el-form-item label="供货商" prop="drugSupplier">
          <el-select v-model="queryParams.drugSupplier" placeholder="请选择供货商" clearable :style="{ width: '100%' }"
            filterable>
            <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
        <el-form-item class="flex">
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-row>
      <el-form-item label="药品类型" prop="drugType" v-if="gaojiSearch">
        <el-select v-model="queryParams.drugType" placeholder="请选择药品类型" clearable :style="{ width: '100%' }" filterable>
          <el-option v-for="dict in dict.type.dec_medicinal_type" :key="dict.value" :label="dict.label"
            :value="dict.value"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="生产厂商" prop="drugProducer" v-if="gaojiSearch">
        <el-select v-model="queryParams.drugProducer" placeholder="请选择生产厂商" clearable :style="{ width: '100%' }"
          filterable>
          <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label"
            :value="dict.label"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status" v-if="gaojiSearch">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable :style="{ width: '100%' }" filterable>
          <el-option v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.label"
            :value="dict.label"></el-option>
        </el-select>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd"
          v-hasPermi="['dec:drugInfo:add']">新增</el-button>
      </el-col>
      <!--      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['dec:drugInfo:edit']"
        >修改</el-button>
      </el-col>-->
      <!--      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['dec:drugInfo:remove']"
        >删除</el-button>
      </el-col>-->
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['dec:drugInfo:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="drugInfoList" @selection-change="handleSelectionChange"
      :cell-style="{ padding: '5px 0' }" border>
      <!--      <el-table-column type="selection" width="55" align="center" />-->
      <!--      <el-table-column label="" align="center" prop="id" v-if="true"/>-->
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="药品名称" align="center" prop="drugName" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="药品规格" align="center" prop="drugSpecifications" :show-overflow-tooltip="true" />
      <el-table-column label="药品单位" align="center" prop="drugUnit" :show-overflow-tooltip="true" />
      <el-table-column label="药品类型" align="center" prop="drugType" width="110">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_medicinal_type" :value="scope.row.drugType" />
        </template>
      </el-table-column>
      <!-- <el-table-column label="药品单位" align="center" prop="drugUnit" /> -->
      <!--      <el-table-column label="零售单价" align="center" prop="drugSellingPrice" />-->
      <el-table-column label="供货商" align="center" prop="drugSupplier" :show-overflow-tooltip="true" width="220" />
      <el-table-column label="生产厂商" align="center" prop="drugProducer" :show-overflow-tooltip="true" width="220" />
      <el-table-column label="产地" align="center" prop="drugOrigin" :show-overflow-tooltip="true" />
      <el-table-column label="货位号" align="center" prop="drugPlace" :show-overflow-tooltip="true" />
      <el-table-column label="药品编码" align="center" prop="drugCode" :show-overflow-tooltip="true" />
      <el-table-column label="药品拼音" align="center" prop="pinyin" width="130" :show-overflow-tooltip="true" />
      <el-table-column label="最低补货数量" align="center" prop="minReplenish" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="吸水系数" align="center" prop="absorptionCoefficient" :show-overflow-tooltip="true" />
      <el-table-column label="限价" align="center" prop="limitedPrice" :show-overflow-tooltip="true" />
      <el-table-column label="最大用量" align="center" prop="maxAmount" :show-overflow-tooltip="true" />

      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <!-- <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/> -->
          <el-switch v-model="scope.row.status" active-value="0" inactive-value="1"
            @change="handleStatusChange(scope.row)"></el-switch>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <!--        <template slot-scope="scope">-->
        <!--          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>-->
        <!--        </template>-->
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:drugInfo:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)"
            v-hasPermi="['dec:drugInfo:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <!-- 添加或修改药品信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="710px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px" :inline="true" class="dialogForm">
        <el-form-item label="药品编码" prop="drugCode">
          <el-input v-model="form.drugCode" placeholder="请输入药品编码" :disabled="ifAdmin && isAdd" />
        </el-form-item>
        <el-form-item label="药品名称" prop="drugName">
          <el-input v-model="form.drugName" placeholder="请输入药品名称" :disabled="ifAdmin && isAdd" />
        </el-form-item>
        <el-form-item label="药品类型" prop="drugType">
          <el-select v-model="form.drugType" placeholder="请选择药品类型" clearable :style="{ width: '100%' }" filterable :disabled="ifAdmin && isAdd">
            <el-option v-for="dict in dict.type.dec_medicinal_type" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="药品规格" prop="drugSpecifications">
          <el-input v-model="form.drugSpecifications" placeholder="请输入药品规格" :disabled="ifAdmin && isAdd" />
        </el-form-item>
        <el-form-item label="药品单位" prop="drugUnit">
          <el-input v-model="form.drugUnit" placeholder="请输入药品单位" :disabled="ifAdmin && isAdd" />
        </el-form-item>
        <!-- <el-form-item label="零售单价" prop="drugSellingPrice">
          <el-input v-model="form.drugSellingPrice" placeholder="请输入零售单价" />
        </el-form-item> -->
        <el-form-item label="供货商" prop="drugSupplier">
          <el-select v-model="form.drugSupplier" placeholder="请选择供货商" clearable :style="{ width: '100%' }" filterable :disabled="ifAdmin && isAdd">
            <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="生产厂商" prop="drugProducer">
          <el-select v-model="form.drugProducer" placeholder="请选择生产厂商" clearable :style="{ width: '100%' }" filterable :disabled="ifAdmin && isAdd">
            <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="产地" prop="drugOrigin">
          <el-input v-model="form.drugOrigin" placeholder="请输入产地" :disabled="ifAdmin && isAdd" />
        </el-form-item>
        <el-form-item label="货位号" prop="drugPlace">
          <el-input v-model="form.drugPlace" placeholder="请输入货位号" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio v-for="dict in dict.type.sys_normal_disable" :key="dict.value"
              :label="dict.value">{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="补货数量" prop="minReplenish">
          <el-input v-model="form.minReplenish" placeholder="请输入最低补货数量" />
        </el-form-item>
        <el-form-item label="吸水系数" prop="absorptionCoefficient">
          <el-input-number style="width: 220px" :min="0" :precision="4" v-model="form.absorptionCoefficient"
            placeholder="请输入吸水系数" />
        </el-form-item>
        <el-form-item label="限定价格" prop="limitedPrice">
          <el-input-number style="width: 220px" :min="0" :precision="4" v-model="form.limitedPrice"
            placeholder="请输入最高限定价格" />
        </el-form-item>
        <el-form-item label="最大用量" prop="maxAmount">
          <el-input-number style="width: 220px" :min="0" :precision="2" v-model="form.maxAmount"
            placeholder="请输入单付最大用量" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listDrugInfo, getDrugInfo, delDrugInfo, addDrugInfo, updateDrugInfo } from "@/api/decUser/drugInfo";

export default {
  name: "DrugInfo",
  dicts: ['sys_normal_disable', 'dec_medicinal_type', 'dec_supplier', 'dec_manufacturer'],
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
      // 药品信息表格数据
      drugInfoList: [],
      isAdd: true,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      ifAdmin: true,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        drugType: undefined,
        drugCode: undefined,
        drugName: undefined,
        drugSupplier: undefined,
        drugProducer: undefined,
        drugPlace: undefined,
        status: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        drugType: [
          { required: true, message: "药品类型不能为空", trigger: "change" }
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
        drugProducer: [
          { required: true, message: "生产厂商不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "状态不能为空", trigger: "change" }
        ],
      },
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容
    };
  },
  created() {
    this.ifAdmin = !this.$store.state.user.permissions.includes('*:*:*');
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
    /** 查询药品信息列表 */
    getList() {
      this.loading = true;
      listDrugInfo(this.queryParams).then(response => {
        this.drugInfoList = response.rows;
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
        drugSellingPrice: undefined,
        drugSupplier: undefined,
        drugProducer: undefined,
        drugOrigin: undefined,
        drugPlace: undefined,
        status: '0',
        delFlag: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined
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
      this.drugNames = selection.map(item => item.drugName)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.isAdd = false;
      this.title = "添加药品信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getDrugInfo(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.isAdd = true;
        this.title = "修改药品信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateDrugInfo(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addDrugInfo(this.form).then(response => {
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
        return delDrugInfo(ids);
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
      this.download('dec/drugInfo/export', {
        ...this.queryParams
      }, `drugInfo_${new Date().getTime()}.xlsx`)
    },
    handleStatusChange(row) {
      let text = row.status == "1" ? "停用" : "启用";
      let that = this;
      that.$modal.confirm('确认要"' + text + '"药品名称为"' + row.drugName + '"的数据吗？').then(function () {
        return updateDrugInfo(row);
      }).then(() => {
        that.$modal.msgSuccess(text + "成功");
      }).catch(function () {
        that.$modal.msg('已取消操作');
        row.status = row.status == "1" ? "0" : "1";
      });
    },
  }
};
</script>
<style scoped>
/* 弹窗input长度 */
.dialogForm /deep/ .el-form-item__content,
.dialogForm /deep/ .el-select {
  width: 240px;
}

.el-form /deep/ .el-row {
  display: flex;
}

.nowrap /deep/ .el-form-item {
  display: flex;
}

.nowrap /deep/ .el-form-item__label {
  white-space: nowrap;
}

.flex /deep/ .el-form-item__content {
  display: flex;
}

.marleftauto {
  margin-left: auto;
}
</style>
