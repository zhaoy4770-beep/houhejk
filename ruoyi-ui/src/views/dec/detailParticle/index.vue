<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="药品编码" prop="HisCode">
        <el-input
          v-model="queryParams.hisCode"
          placeholder="请输入药品编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="药品名称" prop="Name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入药品名称"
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
      <!-- <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['dec:detailParticle:add']"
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
          v-hasPermi="['dec:detailParticle:edit']"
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
          v-hasPermi="['dec:detailParticle:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:detailParticle:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="detailParticleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="药品编码" align="center" prop="hisCode" />
      <el-table-column label="药品名称" align="center" prop="name" />
      <el-table-column label="药品数量(一副药)" align="center" prop="herbDose" />
      <el-table-column label="药品单位" align="center" prop="unit" />
      <el-table-column label="零售单价(一副药)" align="center" prop="unitPrice" />
      <el-table-column label="" align="center" prop="total" />
      <el-table-column label="" align="center" prop="indexNo" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:detailParticle:edit']"
          >查看</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:detailParticle:remove']"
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

    <!-- 添加或修改颗粒药材对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <!-- <el-form-item label="" prop="prescriptionId">
          <el-input v-model="form.prescriptionId" placeholder="请输入" />
        </el-form-item>
        <el-form-item label="" prop="detailId">
          <el-input v-model="form.detailId" placeholder="请输入" />
        </el-form-item> -->
        <el-form-item label="药品编码" prop="hisCode">
          <el-input v-model="form.hisCode" placeholder="请输入药品编码" />
        </el-form-item>
        <el-form-item label="药品名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入药品名称" />
        </el-form-item>
        <el-form-item label="药品数量(一副药)" prop="herbDose">
          <el-input v-model="form.herbDose" placeholder="请输入药品数量(一副药)" />
        </el-form-item>
        <el-form-item label="药品单位" prop="unit">
          <el-input v-model="form.unit" placeholder="请输入药品单位" />
        </el-form-item>
        <el-form-item label="零售单价(一副药)" prop="unitPrice">
          <el-input v-model="form.unitPrice" placeholder="请输入零售单价(一副药)" />
        </el-form-item>
        <el-form-item label="" prop="total">
          <el-input v-model="form.total" placeholder="请输入" />
        </el-form-item>
        <el-form-item label="" prop="indexNo">
          <el-input v-model="form.indexNo" placeholder="请输入" />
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
import { listDetailParticle, getDetailParticle, delDetailParticle, addDetailParticle, updateDetailParticle } from "@/api/dec/detailParticle";

export default {
  name: "DetailParticle",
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
      // 颗粒药材表格数据
      detailParticleList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        HisCode: undefined,
        Name: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        PrescriptionId: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        DetailId: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        HisCode: [
          { required: true, message: "药品编码不能为空", trigger: "blur" }
        ],
        Name: [
          { required: true, message: "药品名称不能为空", trigger: "blur" }
        ],
        HerbDose: [
          { required: true, message: "药品数量(一副药)不能为空", trigger: "blur" }
        ],
        Unit: [
          { required: true, message: "药品单位不能为空", trigger: "blur" }
        ],
        UnitPrice: [
          { required: true, message: "零售单价(一副药)不能为空", trigger: "blur" }
        ],
        Total: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        IndexNo: [
          { required: true, message: "不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询颗粒药材列表 */
    getList() {
      this.loading = true;
      listDetailParticle(this.queryParams).then(response => {
        this.detailParticleList = response.rows;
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
        PrescriptionId: undefined,
        DetailId: undefined,
        HisCode: undefined,
        Name: undefined,
        HerbDose: undefined,
        Unit: undefined,
        UnitPrice: undefined,
        Total: undefined,
        IndexNo: undefined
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
      this.ids = selection.map(item => item.detailId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加颗粒药材";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const detailId = row.detailId || this.ids
      getDetailParticle(detailId).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改颗粒药材";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.detailId != null) {
            updateDetailParticle(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addDetailParticle(this.form).then(response => {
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
      const detailIds = row.detailId || this.ids;
      this.$modal.confirm('是否确认删除颗粒药材编号为"' + detailIds + '"的数据项？').then(() => {
        this.loading = true;
        return delDetailParticle(detailIds);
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
      this.download('dec/detailParticle/export', {
        ...this.queryParams
      }, `detailParticle_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
