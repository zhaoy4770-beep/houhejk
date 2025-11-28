<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="82px">
      <el-row class="nowrap">
        <el-form-item label="序列号" prop="serialNo">
          <el-input
            v-model="queryParams.serialNo"
            placeholder="请输入序列号"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="返回代码" prop="retCode">
          <el-input
            v-model="queryParams.retCode"
            placeholder="请输入返回代码"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="返回消息" prop="retMsg">
          <el-input
            v-model="queryParams.retMsg"
            placeholder="请输入返回消息"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
        <el-form-item class="flex">
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-row>
      
      <el-form-item label="返回体" prop="retBody" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.retBody"
          placeholder="请输入返回体"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="返回日期" prop="retDate" v-if="gaojiSearch">
        <el-date-picker clearable
          v-model="queryParams.retDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择返回日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="是否成功" prop="success" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.success"
          placeholder="请输入是否成功"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运单号" prop="waybillNo" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.waybillNo"
          placeholder="请输入运单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="内部订单号" prop="innerOrderNo" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.innerOrderNo"
          placeholder="请输入内部订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="快递地址id" prop="addressId" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.addressId"
          placeholder="请输入快递地址id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="快递订单号" prop="ordercode" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.ordercode"
          placeholder="请输入快递订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
          v-hasPermi="['dec:devResponseData:add']"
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
          v-hasPermi="['dec:devResponseData:edit']"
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
          v-hasPermi="['dec:devResponseData:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:devResponseData:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="devResponseDataList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="" align="center" prop="id" v-if="true"/>
      <el-table-column label="序列号" align="center" prop="serialNo" />
      <el-table-column label="返回代码" align="center" prop="retCode" />
      <el-table-column label="返回消息" align="center" prop="retMsg" />
      <el-table-column label="返回体" align="center" prop="retBody" />
      <el-table-column label="返回日期" align="center" prop="retDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.retDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="是否成功" align="center" prop="success" />
      <el-table-column label="运单号" align="center" prop="waybillNo" />
      <el-table-column label="内部订单号" align="center" prop="innerOrderNo" />
      <el-table-column label="快递地址id" align="center" prop="addressId" />
      <el-table-column label="快递订单号" align="center" prop="ordercode" />
      <el-table-column label="发货状态" align="center" prop="shippingstatus" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:devResponseData:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:devResponseData:remove']"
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

    <!-- 添加或修改邮政接口返回参数对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="序列号" prop="serialNo">
          <el-input v-model="form.serialNo" placeholder="请输入序列号" />
        </el-form-item>
        <el-form-item label="返回代码" prop="retCode">
          <el-input v-model="form.retCode" placeholder="请输入返回代码" />
        </el-form-item>
        <el-form-item label="返回消息" prop="retMsg">
          <el-input v-model="form.retMsg" placeholder="请输入返回消息" />
        </el-form-item>
        <el-form-item label="返回体" prop="retBody">
          <el-input v-model="form.retBody" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="返回日期" prop="retDate">
          <el-date-picker clearable
            v-model="form.retDate"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择返回日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="是否成功" prop="success">
          <el-input v-model="form.success" placeholder="请输入是否成功" />
        </el-form-item>
        <el-form-item label="运单号" prop="waybillNo">
          <el-input v-model="form.waybillNo" placeholder="请输入运单号" />
        </el-form-item>
        <el-form-item label="内部订单号" prop="innerOrderNo">
          <el-input v-model="form.innerOrderNo" placeholder="请输入内部订单号" />
        </el-form-item>
        <el-form-item label="快递地址id" prop="addressId">
          <el-input v-model="form.addressId" placeholder="请输入快递地址id" />
        </el-form-item>
        <el-form-item label="快递订单号" prop="ordercode">
          <el-input v-model="form.ordercode" placeholder="请输入快递订单号" />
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
import { listDevResponseData, getDevResponseData, delDevResponseData, addDevResponseData, updateDevResponseData } from "@/api/dec/devResponseData";

export default {
  name: "DevResponseData",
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
      // 邮政接口返回参数表格数据
      devResponseDataList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        serialNo: undefined,
        retCode: undefined,
        retMsg: undefined,
        retBody: undefined,
        retDate: undefined,
        success: undefined,
        waybillNo: undefined,
        innerOrderNo: undefined,
        addressId: undefined,
        ordercode: undefined,
        shippingstatus: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        retDate: [
          { required: true, message: "返回日期不能为空", trigger: "blur" }
        ],
      },
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容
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
    /** 查询邮政接口返回参数列表 */
    getList() {
      this.loading = true;
      listDevResponseData(this.queryParams).then(response => {
        this.devResponseDataList = response.rows;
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
        serialNo: undefined,
        retCode: undefined,
        retMsg: undefined,
        retBody: undefined,
        retDate: undefined,
        success: undefined,
        waybillNo: undefined,
        innerOrderNo: undefined,
        addressId: undefined,
        ordercode: undefined,
        shippingstatus: undefined,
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
      this.title = "添加邮政接口返回参数";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getDevResponseData(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改邮政接口返回参数";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateDevResponseData(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addDevResponseData(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除邮政接口返回参数编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delDevResponseData(ids);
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
      this.download('dec/devResponseData/export', {
        ...this.queryParams
      }, `devResponseData_${new Date().getTime()}.xlsx`)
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
.flex /deep/ .el-form-item__content {
  display: flex;
}
.marleftauto {
  margin-left: auto;
}
</style>