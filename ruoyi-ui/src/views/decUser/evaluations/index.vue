<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="物流评分" prop="logisticsRating">
        <el-select v-model="queryParams.logisticsRating" placeholder="请选择物流评分" clearable style="width: 120px;" multiple>
          <el-option
            v-for="dict in dict.type.evaluate"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="药房评分" prop="pharmacyRating">
        <el-select v-model="queryParams.pharmacyRating" placeholder="请选择药房评分" clearable style="width: 120px;" multiple>
          <el-option
            v-for="dict in dict.type.evaluate"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="疗效评分" prop="efficacyRating">
        <el-select v-model="queryParams.efficacyRating" placeholder="请选择疗效评分" clearable style="width: 120px;" multiple>
          <el-option
            v-for="dict in dict.type.evaluate"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="电话号码" prop="phonenumber">
        <el-input
          v-model="queryParams.phonenumber"
          placeholder="请输入电话号码"
          clearable
          @keyup.enter.native="handleQuery"
          style="width: 120px;"
        />
      </el-form-item>
      <el-form-item label="收货人" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入收货人名称"
          clearable
          @keyup.enter.native="handleQuery"
          style="width: 120px;"
        />
      </el-form-item>
      <el-form-item label="处方号" prop="prescriptionNo">
        <el-input
          v-model="queryParams.prescriptionNo"
          placeholder="请输入处方号"
          clearable
          @keyup.enter.native="handleQuery"
          style="width: 120px;"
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
          v-hasPermi="['decUser:evaluations:add']"
        >新增</el-button>
      </el-col> -->
      <!-- <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['decUser:evaluations:edit']"
        >修改</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['decUser:evaluations:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['decUser:evaluations:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="evaluationsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="物流评分" align="center" prop="logisticsRating" />
      <el-table-column label="物流评价" align="center" prop="logisticsComment" :show-overflow-tooltip="true" />
      <el-table-column label="药房评分" align="center" prop="pharmacyRating"  />
      <el-table-column label="药房评价" align="center" prop="pharmacyComment" :show-overflow-tooltip="true"/>
      <el-table-column label="疗效评分" align="center" prop="efficacyRating" />
      <el-table-column label="疗效评价" align="center" prop="efficacyComment" :show-overflow-tooltip="true"/>
      <el-table-column label="电话号码" align="center" prop="phonenumber" />
      <el-table-column label="收货人名称" align="center" prop="name" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" :show-overflow-tooltip="true"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['decUser:evaluations:edit']"
          >查看</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['decUser:evaluations:remove']"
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

    <!-- 添加或修改用户评价，包含物流、药房和疗效的评价信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="物流评分" prop="logisticsRating">
          <el-input v-model="form.logisticsRating" placeholder="请输入物流评分" :disabled="false" />
        </el-form-item>
        <el-form-item label="物流评价" prop="logisticsComment">
          <el-input v-model="form.logisticsComment" type="textarea" placeholder="请输入物流评价" />
        </el-form-item>
        <el-form-item label="药房评分" prop="pharmacyRating">
          <el-input v-model="form.pharmacyRating" placeholder="请输入药房评分" />
        </el-form-item>
        <el-form-item label="药房评价" prop="pharmacyComment">
          <el-input v-model="form.pharmacyComment" type="textarea" placeholder="请输入药房评价" />
        </el-form-item>
        <el-form-item label="疗效评分" prop="efficacyRating">
          <el-input v-model="form.efficacyRating" placeholder="请输入疗效评分" />
        </el-form-item>
        <el-form-item label="疗效评价" prop="efficacyComment">
          <el-input v-model="form.efficacyComment" type="textarea" placeholder="请输入内容疗效评价" />
        </el-form-item>
        <el-form-item label="电话号码" prop="phonenumber">
          <el-input v-model="form.phonenumber" placeholder="请输入电话号码" />
        </el-form-item>
        <el-form-item label="收货人" prop="name">
          <el-input v-model="form.name" placeholder="请输入地址id" />
        </el-form-item>
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="form.prescriptionNo" placeholder="请输入创建人" />
        </el-form-item>
        <el-form-item label="收货人" prop="name">
          <el-input v-model="form.name" placeholder="请输入收货人名称" />
        </el-form-item>
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="form.prescriptionNo" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="物流评价" :visible.sync="opens" width="780px" append-to-body>
  <el-form ref="form" :model="form" size="small" label-width="100px" class="evaluation-form">
    <div class="form-section">
      <h4 class="section-title">物流信息</h4>
      <el-row :gutter="20">
        <el-col :span="4">
          <el-form-item label="物流评分:" prop="logisticsRating">
            <span>{{ form.logisticsRating }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="20">
          <el-form-item label="物流评价:" prop="logisticsComment">
            <span>{{ form.logisticsComment }}</span>
          </el-form-item>
        </el-col>
      </el-row>
    </div>

    <div class="form-section">
      <h4 class="section-title">药房信息</h4>
      <el-row :gutter="20">
        <el-col :span="4">
          <el-form-item label="药房评分：" prop="pharmacyRating">
            <span>{{ form.pharmacyRating }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="20">
          <el-form-item label="药房评价：" prop="pharmacyComment">
            <span>{{ form.pharmacyComment }}</span>
          </el-form-item>
        </el-col>
      </el-row>
    </div>

    <div class="form-section">
      <h4 class="section-title">疗效信息</h4>
      <el-row :gutter="20">
        <el-col :span="4">
          <el-form-item label="疗效评分：" prop="efficacyRating">
            <span>{{ form.efficacyRating }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="20">
          <el-form-item label="疗效评价：" prop="efficacyComment">
            <span>{{ form.efficacyComment }}</span>
          </el-form-item>
        </el-col>
      </el-row>
    </div>

    <div class="form-section">
      <h4 class="section-title">收货信息</h4>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="电话号码：" prop="phonenumber">
            <span>{{ form.phonenumber }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="收货人：" prop="name">
            <span>{{ form.name }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="处方号：" prop="prescriptionNo">
            <span>{{ form.prescriptionNo }}</span>
          </el-form-item>
        </el-col>
      </el-row>
    </div>
  </el-form>
  
  <div slot="footer" class="dialog-footer">
    <el-button @click="opens = false">取 消</el-button>
  </div>
</el-dialog>
  </div>
</template>

<script>
import { listEvaluations, getEvaluations, delEvaluations, addEvaluations, updateEvaluations } from "@/api/decUser/evaluations";

export default {
  name: "Evaluations",
  dicts: ['evaluate'],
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
      // 用户评价，包含物流、药房和疗效的评价信息表格数据
      evaluationsList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      opens: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        logisticsRating: [], // 改为数组
        pharmacyRating: [],  // 改为数组
        efficacyRating: [],  // 改为数组
        phonenumber: undefined,
        name: undefined,
        prescriptionNo: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "唯一标识每条评价记录不能为空", trigger: "blur" }
        ],
        logisticsRating: [
          { required: true, message: "物流评分，整数不能为空", trigger: "blur" }
        ],
        logisticsComment: [
          { required: true, message: "物流评价的文本内容不能为空", trigger: "blur" }
        ],
        pharmacyRating: [
          { required: true, message: "药房评分，整数不能为空", trigger: "blur" }
        ],
        pharmacyComment: [
          { required: true, message: "药房评价的文本内容不能为空", trigger: "blur" }
        ],
        efficacyRating: [
          { required: true, message: "疗效评分，整数不能为空", trigger: "blur" }
        ],
        efficacyComment: [
          { required: true, message: "疗效评价的文本内容不能为空", trigger: "blur" }
        ],
        phonenumber: [
          { required: true, message: "用户的电话号码不能为空", trigger: "blur" }
        ],
        addressId: [
          { required: true, message: "快递地址id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询用户评价，包含物流、药房和疗效的评价信息列表 */
    getList() {
      this.loading = true;
      
      // 将数组转换为逗号分隔的字符串
      const params = {
        ...this.queryParams,
        logisticsRating: this.queryParams.logisticsRating.join(','),
        pharmacyRating: this.queryParams.pharmacyRating.join(','),
        efficacyRating: this.queryParams.efficacyRating.join(',')
      };

      listEvaluations(params).then(response => {
        this.evaluationsList = response.rows;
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
        logisticsRating: undefined,
        logisticsComment: undefined,
        pharmacyRating: undefined,
        pharmacyComment: undefined,
        efficacyRating: undefined,
        efficacyComment: undefined,
        phonenumber: undefined,
        addressId: undefined,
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
      this.title = "添加用户评价，包含物流、药房和疗效的评价信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getEvaluations(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.opens = true;
        this.title = "修改用户评价，包含物流、药房和疗效的评价信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateEvaluations(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addEvaluations(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除用户评价，包含物流、药房和疗效的评价信息编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delEvaluations(ids);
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
      this.download('decUser/evaluations/export', {
        ...this.queryParams
      }, `evaluations_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
<style scoped>
.evaluation-form {
  padding: 10px 20px;
}

.form-section {
  margin-bottom: 20px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.section-title {
  margin-top: 0;
  margin-bottom: 15px;
  color: #606266;
  font-size: 14px;
}

.el-form-item {
  margin-bottom: 12px;
}

.el-form-item__content {
  line-height: 1.5;
}
</style>
