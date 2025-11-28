<template>
  <div class="app-container">
<!--    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>-->

<!--    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['dec:costDict:add']"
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
          v-hasPermi="['dec:costDict:edit']"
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
          v-hasPermi="['dec:costDict:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:costDict:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>-->

    <el-table v-loading="loading" :data="costDictList" @selection-change="handleSelectionChange" border :cell-style="{padding:'5px 0'}">
      <el-table-column type="index" label="序号" width="50" align="center" />
      <el-table-column label="区域" align="center" prop="region">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_region" :value="scope.row.region"/>
        </template>
      </el-table-column>
      <el-table-column label="首重金额" align="center" prop="initWeightMoney" />
      <el-table-column label="续重金额" align="center" prop="continueWeightMoney" />
      <el-table-column label="代煎费用" align="center" prop="decoctMoney" />
      <el-table-column label="其他金额" align="center" prop="otherMoney" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:costDict:edit']"
          >修改</el-button>
<!--          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:costDict:remove']"
          >删除</el-button>-->
        </template>
      </el-table-column>
    </el-table>

<!--    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />-->

    <!-- 添加或修改费用字典对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="区域" prop="region">
          <el-select v-model="form.region" placeholder="请选择区域" :disabled="true" style="width: 460px">
            <el-option
              v-for="dict in dict.type.dec_region"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="首重金额" prop="initWeightMoney">
          <el-input-number style="width: 460px" :precision="2" :min="0" v-model="form.initWeightMoney" placeholder="请输入首重金额" />
        </el-form-item>
        <el-form-item label="续重金额" prop="continueWeightMoney">
          <el-input-number style="width: 460px" :precision="2" :min="0" v-model="form.continueWeightMoney" placeholder="请输入续重金额" />
        </el-form-item>
        <el-form-item label="其他金额" prop="otherMoney">
          <el-input-number style="width: 460px" :precision="2" :min="0" v-model="form.otherMoney" placeholder="请输入其他金额" />
        </el-form-item>
        <el-form-item label="代煎费用" prop="decoctMoney">
          <el-input-number style="width: 460px" :precision="2" :min="0" v-model="form.decoctMoney" placeholder="请输入代煎费用" />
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
import { listCostDict, getCostDict, delCostDict, addCostDict, updateCostDict } from "@/api/decUser/costDict";

export default {
  name: "CostDict",
  dicts: ['dec_region'],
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
      // 费用字典表格数据
      costDictList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        region: [
          { required: true, message: "是否省内不能为空", trigger: "blur" }
        ],
        initWeightMoney: [
          { required: true, message: "首重金额不能为空", trigger: "blur" }
        ],
        continueWeightMoney: [
          { required: true, message: "续重金额不能为空", trigger: "blur" }
        ],
        otherMoney: [
          { required: true, message: "其他金额不能为空", trigger: "blur" }
        ],
        decoctMoney: [
          { required: true, message: "代煎费用不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询费用字典列表 */
    getList() {
      this.loading = true;
      listCostDict(this.queryParams).then(response => {
        this.costDictList = response.rows;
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
        region: undefined,
        initWeightMoney: undefined,
        continueWeightMoney: undefined,
        otherMoney: undefined,
        decoctMoney: undefined,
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加费用字典";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getCostDict(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改费用字典";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateCostDict(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addCostDict(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除费用字典编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delCostDict(ids);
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
      this.download('dec/costDict/export', {
        ...this.queryParams
      }, `costDict_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
