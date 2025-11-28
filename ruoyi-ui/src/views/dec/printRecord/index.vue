<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="打印编号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入打印编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="处方号" prop="prescriptionNo">
        <el-input
          v-model="queryParams.prescriptionNo"
          placeholder="请输入处方号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="打印人员名称" prop="printUser">
        <el-input
          v-model="queryParams.printUser"
          placeholder="请输入打印人员名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="打印人员唯一id" prop="printUserId">
        <el-input
          v-model="queryParams.printUserId"
          placeholder="请输入打印人员唯一id"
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
          v-hasPermi="['dec:printRecord:add']"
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
          v-hasPermi="['dec:printRecord:edit']"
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
          v-hasPermi="['dec:printRecord:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:printRecord:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="printRecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="唯一id" align="center" prop="id" v-if="true"/>
      <el-table-column label="打印编号" align="center" prop="code" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" />
      <el-table-column label="打印人员名称" align="center" prop="printUser" />
      <el-table-column label="打印人员唯一id" align="center" prop="printUserId" />
      <el-table-column label="配送单" align="center" prop="peisongd" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.peisongd" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="上传状态" align="center" prop="status" />
      <el-table-column label="上传人" align="center" prop="shangchuanBy" />
      <el-table-column label="上传时间" align="center" prop="shangchuanTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.shangchuanTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:printRecord:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:printRecord:remove']"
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

    <!-- 添加或修改打印记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="打印编号" prop="code">
          <el-input v-model="form.code" placeholder="请输入打印编号" />
        </el-form-item>
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="form.prescriptionNo" placeholder="请输入处方号" />
        </el-form-item>
        <el-form-item label="打印人员名称" prop="printUser">
          <el-input v-model="form.printUser" placeholder="请输入打印人员名称" />
        </el-form-item>
        <el-form-item label="打印人员唯一id" prop="printUserId">
          <el-input v-model="form.printUserId" placeholder="请输入打印人员唯一id" />
        </el-form-item>
        <el-form-item label="配送单" prop="peisongd">
          <image-upload v-model="form.peisongd"/>
        </el-form-item>
        <el-form-item label="上传状态" prop="status">
          <el-input v-model="form.status" placeholder="请输入上传状态" />
        </el-form-item>
        <el-form-item label="上传人" prop="shangchuanBy">
          <el-input v-model="form.shangchuanBy" placeholder="请输入上传人" />
        </el-form-item>
        <el-form-item label="上传时间" prop="shangchuanTime">
          <el-date-picker clearable
            v-model="form.shangchuanTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择上传时间">
          </el-date-picker>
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
import { listPrintRecord, getPrintRecord, delPrintRecord, addPrintRecord, updatePrintRecord } from "@/api/dec/printRecord";

export default {
  name: "PrintRecord",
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
      // 打印记录表格数据
      printRecordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: undefined,
        prescriptionNo: undefined,
        printUser: undefined,
        printUserId: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询打印记录列表 */
    getList() {
      this.loading = true;
      listPrintRecord(this.queryParams).then(response => {
        this.printRecordList = response.rows;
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
        code: undefined,
        prescriptionNo: undefined,
        printUser: undefined,
        printUserId: undefined,
        peisongd: undefined,
        status: undefined,
        shangchuanBy: undefined,
        shangchuanTime: undefined,
        createTime: undefined,
        createBy: undefined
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
      this.title = "添加打印记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getPrintRecord(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改打印记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updatePrintRecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addPrintRecord(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除打印记录编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delPrintRecord(ids);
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
      this.download('dec/printRecord/export', {
        ...this.queryParams
      }, `printRecord_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
