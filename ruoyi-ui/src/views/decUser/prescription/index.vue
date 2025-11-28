<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="处方号" prop="prescriptionNo">
        <el-input
          v-model="queryParams.prescriptionNo"
          placeholder="请输入处方号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="医院" prop="receiveHospital">
        <el-input
          v-model="queryParams.receiveHospital"
          placeholder="请输入医院"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="医院" prop="receiveHospital">
          <el-select v-model="queryParams.receiveHospital" placeholder="请选择医院" clearable filterable style="width: 140px;" @change="handleQuery">
            <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
      <el-form-item label="数据来源" prop="receiveSource">
        <el-input
          v-model="queryParams.receiveSource"
          placeholder="请输入数据来源"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="prescriptionList" @selection-change="handleSelectionChange" :cell-style="{padding:'5px 0'}" border>
      <!-- <el-table-column type="selection" width="55" align="center" /> -->
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" />
      <el-table-column label="医院" align="center" prop="receiveHospital" />
      <el-table-column label="数据来源" align="center" prop="receiveSource" />
      <el-table-column label="状态" align="center" prop="receiveStatus" />
      <el-table-column label="接收时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:prescription:edit']"
          >数据源</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改处方列对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="650px" append-to-body>
      <el-tabs v-model="activeName" class="demo-tabs">
        <el-tab-pane label="处方基本信息" name="first">
          <pre>{{ form.receiveData1 }}</pre>
        </el-tab-pane>
        <el-tab-pane label="处方药品信息" name="second">
          <pre>{{ form.receiveData2 }}</pre>
        </el-tab-pane>
        <el-tab-pane label="处方原始数据" name="three">
          <pre>{{ form.receiveData3 }}</pre>
        </el-tab-pane>
      </el-tabs>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancel">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPrescription, getPrescription, delPrescription, addPrescription, updatePrescription } from "@/api/decUser/prescription";

export default {
  name: "Prescription",
  dicts: ['hospital_dict'],
  data() {
    return {
      activeName: 'first',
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
      // 处方列表格数据
      prescriptionList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        prescriptionNo: undefined,
        receiveHospital: undefined,
        receiveSource: undefined,
        receiveStatus: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        // id: [
        //   { required: true, message: "不能为空", trigger: "blur" }
        // ],
        // prescriptionNo: [
        //   { required: true, message: "处方号不能为空", trigger: "blur" }
        // ],
        // receiveHospital: [
        //   { required: true, message: "医院不能为空", trigger: "blur" }
        // ],
        // receiveType: [
        //   { required: true, message: "接收处方不能为空", trigger: "change" }
        // ],
        // receiveStatus: [
        //   { required: true, message: "状态	未处理、已处理、异常不能为空", trigger: "change" }
        // ],
        // receiveData1: [
        //   { required: true, message: "原始数据集1	不能为空", trigger: "blur" }
        // ],
        // receiveData2: [
        //   { required: true, message: "原始数据集2不能为空", trigger: "blur" }
        // ],
        // receiveData3: [
        //   { required: true, message: "原始数据集3不能为空", trigger: "blur" }
        // ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询处方列列表 */
    getList() {
      this.loading = true;
      listPrescription(this.queryParams).then(response => {
        this.prescriptionList = response.rows;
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
        prescriptionNo: undefined,
        receiveHospital: undefined,
        receiveType: undefined,
        receiveStatus: undefined,
        createTime: undefined,
        receiveData1: undefined,
        receiveData2: undefined,
        receiveData3: undefined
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加处方列";
    },
    /** 查看按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids;
      this.activeName = 'first';
      getPrescription(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "数据源";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updatePrescription(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addPrescription(this.form).then(response => {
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
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/prescription/export', {
        ...this.queryParams
      }, `prescription_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
<style scoped>
pre {
  background-color: #f5f5f5;
  padding: 10px;
  border-radius: 5px;
  overflow: auto;
}
</style>
