<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="96px">
      <el-row class="nowrap">
        <el-form-item label="收货人名称" prop="name">
          <el-input
            v-model="queryParams.name"
            placeholder="请输入收货人名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="收货人手机号" prop="phoneNumber">
          <el-input
            v-model="queryParams.phoneNumber"
            placeholder="请输入收货人手机号"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="省份/直辖市" prop="province">
          <el-input
            v-model="queryParams.province"
            placeholder="请输入省份/直辖市"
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
      <el-form-item label="处方号" prop="prescriptionNo" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.prescriptionNo"
          placeholder="请输入处方号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="邮政编码" prop="postCode" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.postCode"
          placeholder="请输入邮政编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="城市" prop="city" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.city"
          placeholder="请输入城市"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="区" prop="region" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.region"
          placeholder="请输入区"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="备注" prop="remarks" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.remarks"
          placeholder="请输入备注"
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
          v-hasPermi="['decUser:userReceiveAddress:add']"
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
          v-hasPermi="['decUser:userReceiveAddress:edit']"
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
          v-hasPermi="['decUser:userReceiveAddress:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['decUser:userReceiveAddress:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="userReceiveAddressList" @selection-change="handleSelectionChange" :cell-style="{padding:'5px 0'}" border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" type="index" width="50" align="center" />
      <el-table-column label="收货人名称" align="center" prop="name" :show-overflow-tooltip="true" width="100" />
      <el-table-column label="收货人手机号" align="center" prop="phoneNumber" :show-overflow-tooltip="true" width="120" />
      <el-table-column label="邮政编码" align="center" prop="postCode" :show-overflow-tooltip="true" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="省份/直辖市" align="center" prop="province" :show-overflow-tooltip="true" width="120" />
      <el-table-column label="城市" align="center" prop="city" :show-overflow-tooltip="true" />
      <el-table-column label="区" align="center" prop="region" :show-overflow-tooltip="true" />
      <el-table-column label="详细地址(街道)" align="center" prop="detailAddress" :show-overflow-tooltip="true" width="220" />
      <el-table-column label="是否为默认" align="center" prop="defaultStatus" :show-overflow-tooltip="true" width="110">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.defaultStatus"
            :active-value = "1"
            :inactive-value = "0"
            @change="handleStatusChange(scope.row)"
          ></el-switch>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remarks" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="发货状态" align="center" prop="shippingstatus" :show-overflow-tooltip="true" />
      <el-table-column label="快递订单号" align="center" prop="ordercode" :show-overflow-tooltip="true" width="240" />
      <el-table-column label="快递付费金额" align="center" prop="expressfee" :show-overflow-tooltip="true" width="110" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['decUser:userReceiveAddress:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['decUser:userReceiveAddress:remove']"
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

    <!-- 添加或修改用户收货地址对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="115px">
        <el-form-item label="用户id" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户id" />
        </el-form-item>
        <el-form-item label="收货人名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入收货人名称" />
        </el-form-item>
        <el-form-item label="收货人手机号" prop="phoneNumber">
          <el-input v-model="form.phoneNumber" placeholder="请输入收货人手机号" />
        </el-form-item>
        <el-form-item label="邮政编码" prop="postCode">
          <el-input v-model="form.postCode" placeholder="请输入邮政编码" />
        </el-form-item>
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="form.prescriptionNo" placeholder="请输入处方号" />
        </el-form-item>
        <el-form-item label="所在地区" prop="yuliu1" class="cityWidth">
          <el-cascader
            size="large"
            :options="provincesList"
            v-model="form.yuliu1"
            @change="handleChange"
            placeholder="请选择所在地区"
            ref="cascader"
            filterable
            :props="{ label: 'label', value: 'label', children: 'children' }">
          </el-cascader>
        </el-form-item>
        <!-- <el-form-item label="城市" prop="city">
          <el-input v-model="form.city" placeholder="请输入城市" />
        </el-form-item>
        <el-form-item label="区" prop="region">
          <el-input v-model="form.region" placeholder="请输入区" />
        </el-form-item> -->
        <el-form-item label="详细地址(街道)" prop="detailAddress">
          <el-input v-model="form.detailAddress" placeholder="请输入详细地址(街道)" />
        </el-form-item>
        <el-form-item label="是否默认" prop="defaultStatus">
          <el-radio-group v-model="form.defaultStatus">
            <el-radio v-for="(item, index) in defaultStatusOptions" :key="index" :label="item.value">{{ item.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="form.remarks" placeholder="请输入备注" />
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
import { regionData } from 'element-china-area-data'
import { listUserReceiveAddress, getUserReceiveAddress, delUserReceiveAddress, addUserReceiveAddress, updateUserReceiveAddress } from "@/api/decUser/userReceiveAddress";

export default {
  name: "UserReceiveAddress",
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      names: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 用户收货地址表格数据
      userReceiveAddressList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        name: null,
        phoneNumber: null,
        defaultStatus: null,
        postCode: null,
        province: null,
        city: null,
        region: null,
        detailAddress: null,
        remarks: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          { required: true, message: "用户id不能为空", trigger: "blur" }
        ],
        name: [
          { required: true, message: "收货人名称不能为空", trigger: "blur" }
        ],
        phoneNumber: [
          { required: true, message: "收货人手机号不能为空", trigger: "blur" }
        ],
        defaultStatus: [
          { required: true, message: "是否为默认不能为空", trigger: "change" }
        ],
        // postCode: [
        //   { required: true, message: "邮政编码不能为空", trigger: "blur" }
        // ],
        yuliu1: [
          { required: true, message: "所在地区不能为空", trigger: "change" }
        ],
        city: [
          { required: true, message: "城市不能为空", trigger: "blur" }
        ],
        region: [
          { required: true, message: "区不能为空", trigger: "blur" }
        ],
        detailAddress: [
          { required: true, message: "详细地址(街道)不能为空", trigger: "blur" }
        ],
        remarks: [
          { required: true, message: "备注不能为空", trigger: "blur" }
        ]
      },
      provincesList: regionData, // 选择省市区
      defaultStatusOptions: [{
        label: "否",
        value: 0
      }, {
        label: "是",
        value: 1
      }],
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
    handleChange(value) {
      this.form.province = value[0];
      this.form.city = value[1];
      this.form.region = value[2];
      this.form.cantCode = this.$refs['cascader'].getCheckedNodes()[0].data.value;
    },
    /** 查询用户收货地址列表 */
    getList() {
      this.loading = true;
      listUserReceiveAddress(this.queryParams).then(response => {
        this.userReceiveAddressList = response.rows;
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
        id: null,
        userId: null,
        name: null,
        phoneNumber: null,
        defaultStatus: 0,
        postCode: null,
        province: null,
        city: null,
        region: null,
        detailAddress: null,
        remarks: null,
        yuliu1: []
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
      this.names = selection.map(item => item.name)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加用户收货地址";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getUserReceiveAddress(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改用户收货地址";
        this.form.yuliu1 = [this.form.province, this.form.city, this.form.region];
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateUserReceiveAddress(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addUserReceiveAddress(this.form).then(response => {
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
      const names = row.name || this.names;
      this.$modal.confirm('是否确认删除收货人名称为"' + names + '"的数据项？').then(() => {
        this.loading = true;
        return delUserReceiveAddress(ids);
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
      this.download('decUser/userReceiveAddress/export', {
        ...this.queryParams
      }, `userReceiveAddress_${new Date().getTime()}.xlsx`)
    },
    handleStatusChange(row) {
      let text = row.defaultStatus == 0 ? "取消" : "设置";
      let that = this;
      that.$modal.confirm('确认要"' + text + '"收货人姓名为"' + row.name + '"的数据为默认吗?').then(function() {
        return updateUserReceiveAddress(row);
      }).then(() => {
        that.$modal.msgSuccess(text + "成功");
      }).catch(function() {
        that.$modal.msg('已取消操作');
        row.defaultStatus = row.defaultStatus == 0 ? 1 : 0;
      });
    },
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
.cityWidth /deep/ .el-cascader {
  width: 100%;
}
</style>