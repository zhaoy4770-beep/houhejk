<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="处方号" prop="prescriptionNo">
        <el-input
          v-model="queryParams.prescriptionNo"
          placeholder="请输入处方号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医院编码" prop="hospitalCode">
        <el-input
          v-model="queryParams.hospitalCode"
          placeholder="请输入医院编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医院名称" prop="hospitalName">
        <el-input
          v-model="queryParams.hospitalName"
          placeholder="请输入医院名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:prescriptionRecord:add']"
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
          v-hasPermi="['system:prescriptionRecord:edit']"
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
          v-hasPermi="['system:prescriptionRecord:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:prescriptionRecord:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="prescriptionRecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="主键ID" align="center" prop="id" v-if="true"/> -->
      <el-table-column label="处方号" align="center" prop="prescriptionNo" />
      <el-table-column label="医院名称" align="center" prop="hospitalName" />
      <el-table-column label="历史是否代煎" align="center" prop="historyIsdaijian" />
      <el-table-column label="新是否代煎" align="center" prop="newIsdaijian" />
      <el-table-column label="历史代煎费" align="center" prop="historyDecoctMoney" />
      <el-table-column label="新代煎费" align="center" prop="newDecoctMoney" />
      <el-table-column label="历史总价" align="center" prop="historyTotalAmount" />
      <el-table-column label="新总价" align="center" prop="newTotalAmount" />
      <el-table-column label="原因或备注" align="center" prop="remark" />
      <el-table-column label="时间" align="center" prop="createTime" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:prescriptionRecord:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:prescriptionRecord:remove']"
          >删除</el-button>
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

    <!-- 添加或修改处方记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="form.prescriptionNo" placeholder="请输入处方号" />
        </el-form-item>
        <el-form-item label="医院编码" prop="hospitalCode">
          <el-input v-model="form.hospitalCode" placeholder="请输入医院编码" />
        </el-form-item>
        <el-form-item label="医院名称" prop="hospitalName">
          <el-input v-model="form.hospitalName" placeholder="请输入医院名称" />
        </el-form-item>
        <el-form-item label="历史是否代煎" prop="historyIsdaijian">
          <el-input v-model="form.historyIsdaijian" placeholder="请输入历史是否代煎" />
        </el-form-item>
        <el-form-item label="新是否代煎" prop="newIsdaijian">
          <el-input v-model="form.newIsdaijian" placeholder="请输入新是否代煎" />
        </el-form-item>
        <el-form-item label="历史代煎费" prop="historyDecoctMoney">
          <el-input v-model="form.historyDecoctMoney" placeholder="请输入历史代煎费" />
        </el-form-item>
        <el-form-item label="新代煎费" prop="newDecoctMoney">
          <el-input v-model="form.newDecoctMoney" placeholder="请输入新代煎费" />
        </el-form-item>
        <el-form-item label="历史总价" prop="historyTotalAmount">
          <el-input v-model="form.historyTotalAmount" placeholder="请输入历史总价" />
        </el-form-item>
        <el-form-item label="新总价" prop="newTotalAmount">
          <el-input v-model="form.newTotalAmount" placeholder="请输入新总价" />
        </el-form-item>
        <el-form-item label="原因或备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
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
import { listPrescriptionRecord, getPrescriptionRecord, delPrescriptionRecord, addPrescriptionRecord, updatePrescriptionRecord } from "@/api/decUser/prescriptionRecord";

export default {
  name: "PrescriptionRecord",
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
      // 处方记录表格数据
      prescriptionRecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        prescriptionNo: undefined,
        hospitalCode: undefined,
        hospitalName: undefined,
        historyIsdaijian: undefined,
        newIsdaijian: undefined,
        historyDecoctMoney: undefined,
        newDecoctMoney: undefined,
        historyTotalAmount: undefined,
        newTotalAmount: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "主键ID不能为空", trigger: "blur" }
        ],
        prescriptionNo: [
          { required: true, message: "处方号不能为空", trigger: "blur" }
        ],
        createTime: [
          { required: true, message: "创建时间不能为空", trigger: "blur" }
        ],
        hospitalCode: [
          { required: true, message: "医院编码不能为空", trigger: "blur" }
        ],
        hospitalName: [
          { required: true, message: "医院名称不能为空", trigger: "blur" }
        ],
        historyIsdaijian: [
          { required: true, message: "历史是否代煎不能为空", trigger: "blur" }
        ],
        newIsdaijian: [
          { required: true, message: "新是否代煎不能为空", trigger: "blur" }
        ],
        historyDecoctMoney: [
          { required: true, message: "历史代煎费不能为空", trigger: "blur" }
        ],
        newDecoctMoney: [
          { required: true, message: "新代煎费不能为空", trigger: "blur" }
        ],
        historyTotalAmount: [
          { required: true, message: "历史总价不能为空", trigger: "blur" }
        ],
        newTotalAmount: [
          { required: true, message: "新总价不能为空", trigger: "blur" }
        ],
        remark: [
          { required: true, message: "原因或备注不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询处方记录列表 */
    getList() {
      this.loading = true;
      listPrescriptionRecord(this.queryParams).then(response => {
        this.prescriptionRecordList = response.rows;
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
        createTime: undefined,
        hospitalCode: undefined,
        hospitalName: undefined,
        historyIsdaijian: undefined,
        newIsdaijian: undefined,
        historyDecoctMoney: undefined,
        newDecoctMoney: undefined,
        historyTotalAmount: undefined,
        newTotalAmount: undefined,
        remark: undefined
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
      this.title = "添加处方记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getPrescriptionRecord(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改处方记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updatePrescriptionRecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addPrescriptionRecord(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除处方记录编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delPrescriptionRecord(ids);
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
      this.download('system/prescriptionRecord/export', {
        ...this.queryParams
      }, `prescriptionRecord_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
