<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="时间">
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
        <!-- :disabled-date="disabledDate" -->
        </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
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
          v-hasPermi="['dec:prescriptionStatus:add']"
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
          v-hasPermi="['dec:prescriptionStatus:edit']"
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
          v-hasPermi="['dec:prescriptionStatus:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:prescriptionStatus:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>-->

    <el-table v-loading="loading" :data="prescriptionStatusList" @selection-change="handleSelectionChange" :cell-style="{padding:'5px 0'}" border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="人员信息" align="center" prop="name" />
      <el-table-column label="工作量" align="center" prop="totalRecordCount" />
      <!-- <el-table-column label="流程" align="center" prop="currentStatusName" /> -->

      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:prescriptionStatus:edit']"
          >查看详情</el-button>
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

    <!-- 添加或修改处方流程状态对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form>
        <el-form-item>
          <el-radio v-model="queryParamsChildren.orderType" label="1" @change="handleChildrenQuery">详细信息</el-radio>
          <el-radio v-model="queryParamsChildren.orderType" label="2" @change="handleChildrenQuery">简略信息</el-radio>
        </el-form-item>
      </el-form>
      <el-table v-loading="loading" :data="prescriptionStatusChildrenList"  :cell-style="{padding:'5px 0'}" border>
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column type="index" label="序号" align="center" />
        <el-table-column label="流程" align="center" prop="currentStatusName" />
        <el-table-column label="工作量" align="center" prop="totalRecordCount" v-if="queryParamsChildren.orderType == 2" />
        <el-table-column label="处方号" align="center" prop="prescriptionNo" v-if="queryParamsChildren.orderType == 1" />    
        <el-table-column label="时间" align="center" prop="createTime" v-if="queryParamsChildren.orderType == 1" /> 
        <!-- <el-table-column label="流程" align="center" prop="currentStatusName" /> -->
      </el-table>

        <pagination
        v-show="childrenTotal>0"
        :total="childrenTotal"
        :page.sync="queryParamsChildren.pageNum"
        :limit.sync="queryParamsChildren.pageSize"
        @pagination="getChildrenList"
      />
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPrescriptionStatus, getPrescriptionStatus,listPrescriptionStatusChildren, delPrescriptionStatus, addPrescriptionStatus, updatePrescriptionStatus,listPrescriptionStatusWorkload } from "@/api/decUser/prescriptionStatus";

export default {
  name: "PrescriptionStatus",
  dicts: ['dec_prescription_status'],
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
      childrenTotal: 0,
      // 处方流程状态表格数据
      prescriptionStatusList: [],
      // 处方流程状态表格数据
      prescriptionStatusChildrenList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      dateRange: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        prescriptionNo: undefined,
        hospitalCode: undefined,
        hospitalName: undefined,
        currentStatusCode: undefined,
        currentStatusName: undefined,
        prescriptionDetailId: undefined,
      },
      queryParamsChildren: {
        pageNum: 1,
        pageSize: 10,
        orderType: '1',
      },
      // 表单参数
      form: {},
      radio: '1',
      // 表单校验
      rules: {
        id: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        prescriptionNo: [
          { required: true, message: "处方号不能为空", trigger: "blur" }
        ],
        hospitalCode: [
          { required: true, message: "医院编码不能为空", trigger: "blur" }
        ],
        hospitalName: [
          { required: true, message: "医院名称不能为空", trigger: "blur" }
        ],
        currentStatusCode: [
          { required: true, message: "当前状态编码不能为空", trigger: "blur" }
        ],
        currentStatusName: [
          { required: true, message: "当前状态名称不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询处方流程状态列表 */
    getList() {
      // this.queryParams.orderType='workload'
      this.loading = true;
      listPrescriptionStatusWorkload(this.queryParams).then(response => {
        this.prescriptionStatusList = response.rows;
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
        hospitalCode: undefined,
        hospitalName: undefined,
        currentStatusCode: undefined,
        currentStatusName: undefined,
        prescriptionDetailId: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      if (this.dateRange && this.dateRange.length > 0) {
        this.queryParams.beginTime = this.dateRange[0];
        this.queryParams.endTime = this.dateRange[1];
        this.queryParamsChildren.beginTime = this.dateRange[0];
        this.queryParamsChildren.endTime = this.dateRange[1];
      } else {
        this.queryParams.beginTime = undefined;
        this.queryParams.endTime = undefined;
        this.queryParamsChildren.beginTime = undefined;
        this.queryParamsChildren.endTime = undefined;
      }
      this.queryParams.pageNum = 1;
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加处方流程状态";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      // this.loading = true;
      this.reset();
      this.open = true;
      // const id = row.id || this.ids
      this.queryParamsChildren = {
        ...this.queryParamsChildren,
        updateBy: row.updateBy,
      }
      this.getChildrenList()
    },
    /** 搜索按钮操作 */
    handleChildrenQuery() {
      this.queryParamsChildren.pageNum = 1;
      this.getChildrenList();
    },
    getChildrenList() {
      this.loading = true;
      listPrescriptionStatusChildren(this.queryParamsChildren).then(response => {
        this.prescriptionStatusChildrenList = response.rows;
        this.childrenTotal = response.total;
        this.loading = false;
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updatePrescriptionStatus(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addPrescriptionStatus(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除处方流程状态编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delPrescriptionStatus(ids);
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
      this.download('dec/prescriptionStatus/export', {
        ...this.queryParams
      }, `prescriptionStatus_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
