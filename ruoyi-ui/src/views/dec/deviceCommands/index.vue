<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="82px">
      <el-row class="nowrap">
        <el-form-item label="设备ID" prop="device">
          <el-input
            v-model="queryParams.device"
            placeholder="请输入设备ID"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="设备名称" prop="name">
          <el-input
            v-model="queryParams.name"
            placeholder="请输入设备名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="设备IP地址" prop="ip">
          <el-input
            v-model="queryParams.ip"
            placeholder="请输入设备IP地址"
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
      <el-form-item label="待发送指令" prop="command" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.command"
          placeholder="请输入待发送指令，可选值：startHeat"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="一段温度" prop="p1Temp" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.p1Temp"
          placeholder="请输入一段温度，单位为摄氏度"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="一段时间" prop="p1Time" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.p1Time"
          placeholder="请输入一段时间，单位为分钟，允许为空"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="二段温度" prop="p2Temp" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.p2Temp"
          placeholder="请输入二段温度，单位为摄氏度"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="二段时间" prop="p2Time" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.p2Time"
          placeholder="请输入二段时间，单位为分钟，允许为空"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="三段温度" prop="p3Temp" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.p3Temp"
          placeholder="请输入三段温度，单位为摄氏度"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="三段时间" prop="p3Time" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.p3Time"
          placeholder="请输入三段时间，单位为分钟"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="包装袋数" prop="packPacket" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.packPacket"
          placeholder="请输入包装袋数，单位为个"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="包装容量" prop="packVolume" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.packVolume"
          placeholder="请输入包装容量，单位为毫升或克"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="指令创建时间" prop="makeTime">
        <el-date-picker
          type="datetime"
          v-model="queryParams.makeTime"
          format="yyyy-MM-dd HH:mm:ss"
          value-format="yyyy-MM-dd HH:mm:ss"
          placeholder="请选择指令创建时间，格式为YYYY-MM-DD HH:MM:SS"
          clearable>
        </el-date-picker>
      </el-form-item> -->
    </el-form>

    <el-row :gutter="10" class="mb8">
      <!-- <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['dec:deviceCommands:add']"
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
          v-hasPermi="['dec:deviceCommands:edit']"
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
          v-hasPermi="['dec:deviceCommands:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:deviceCommands:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="deviceCommandsList" @selection-change="handleSelectionChange" :cell-style="{padding:'5px 0'}" border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键" align="center" prop="id" v-if="true" width="180" :show-overflow-tooltip="true" />
      <el-table-column label="设备ID" align="center" prop="device" width="100" :show-overflow-tooltip="true" />
      <el-table-column label="设备名称" align="center" prop="name" width="180" :show-overflow-tooltip="true" />
      <el-table-column label="煎煮ID" align="center" prop="prescriptionId" width="180" :show-overflow-tooltip="true" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" width="180" :show-overflow-tooltip="true" />
      <el-table-column label="设备IP地址" align="center" prop="ip" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="待发送指令" align="center" prop="command" width="100" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_command" :value="scope.row.command" />
        </template>
      </el-table-column>
      <el-table-column label="一段温度(℃)" align="center" prop="p1Temp" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="一段时间(分)" align="center" prop="p1Time" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="二段温度(℃)" align="center" prop="p2Temp" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="二段时间(分)" align="center" prop="p2Time" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="三段温度(℃)" align="center" prop="p3Temp" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="三段时间(分)" align="center" prop="p3Time" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="包装袋数(个)" align="center" prop="packPacket" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="包装容量(ml/g)" align="center" prop="packVolume" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="指令创建时间" align="center" prop="makeTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.makeTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注说明" align="center" prop="remark" width="200" :show-overflow-tooltip="true" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150px" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:deviceCommands:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:deviceCommands:remove']"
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

    <!-- 添加或修改设备指令对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="116px">
        <el-form-item label="设备ID" prop="device">
          <el-input v-model="form.device" placeholder="请输入设备ID" />
        </el-form-item>
        <el-form-item label="设备名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入设备名称" />
        </el-form-item>
        <el-form-item label="设备IP地址" prop="ip">
          <el-input v-model="form.ip" placeholder="请输入设备IP地址" />
        </el-form-item>
        <el-form-item label="待发送指令" prop="command">
          <el-input v-model="form.command" placeholder="请输入待发送指令，可选值：startHeat" />
        </el-form-item>
        <el-form-item label="一段温度(℃)" prop="p1Temp">
          <el-input v-model="form.p1Temp" placeholder="请输入一段温度，单位为摄氏度" />
        </el-form-item>
        <el-form-item label="一段时间(分)" prop="p1Time">
          <el-input v-model="form.p1Time" placeholder="请输入一段时间，单位为分钟，允许为空" />
        </el-form-item>
        <el-form-item label="二段温度(℃)" prop="p2Temp">
          <el-input v-model="form.p2Temp" placeholder="请输入二段温度，单位为摄氏度" />
        </el-form-item>
        <el-form-item label="二段时间(分)" prop="p2Time">
          <el-input v-model="form.p2Time" placeholder="请输入二段时间，单位为分钟，允许为空" />
        </el-form-item>
        <el-form-item label="三段温度(℃)" prop="p3Temp">
          <el-input v-model="form.p3Temp" placeholder="请输入三段温度，单位为摄氏度" />
        </el-form-item>
        <el-form-item label="三段时间(分)" prop="p3Time">
          <el-input v-model="form.p3Time" placeholder="请输入三段时间，单位为分钟" />
        </el-form-item>
        <el-form-item label="包装袋数(个)" prop="packPacket">
          <el-input v-model="form.packPacket" placeholder="请输入包装袋数，单位为个" />
        </el-form-item>
        <el-form-item label="包装容量(ml/g)" prop="packVolume">
          <el-input v-model="form.packVolume" placeholder="请输入包装容量，单位为毫升或克" />
        </el-form-item>
        <el-form-item label="指令创建时间" prop="makeTime">
          <el-date-picker clearable
            v-model="form.makeTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择指令创建时间，格式为YYYY-MM-DD HH:MM:SS">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="备注说明" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注说明" />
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
import { listDeviceCommands, getDeviceCommands, delDeviceCommands, addDeviceCommands, updateDeviceCommands } from "@/api/dec/deviceCommands";

export default {
  name: "DeviceCommands",
  dicts: ['dec_command'],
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
      // 设备指令表格数据
      deviceCommandsList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        device: undefined,
        name: undefined,
        ip: undefined,
        command: undefined,
        p1Temp: undefined,
        p1Time: undefined,
        p2Temp: undefined,
        p2Time: undefined,
        p3Temp: undefined,
        p3Time: undefined,
        packPacket: undefined,
        packVolume: undefined,
        makeTime: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "主键，自增不能为空", trigger: "blur" }
        ],
        device: [
          { required: true, message: "设备ID不能为空", trigger: "blur" }
        ],
        name: [
          { required: true, message: "设备名称不能为空", trigger: "blur" }
        ],
        ip: [
          { required: true, message: "设备IP地址不能为空", trigger: "blur" }
        ],
        command: [
          { required: true, message: "待发送指令，可选值：startHeat不能为空", trigger: "blur" }
        ],
        p1Temp: [
          { required: true, message: "一段温度，单位为摄氏度不能为空", trigger: "blur" }
        ],
        p1Time: [
          { required: true, message: "一段时间，单位为分钟，允许为空不能为空", trigger: "blur" }
        ],
        p2Temp: [
          { required: true, message: "二段温度，单位为摄氏度不能为空", trigger: "blur" }
        ],
        p2Time: [
          { required: true, message: "二段时间，单位为分钟，允许为空不能为空", trigger: "blur" }
        ],
        p3Temp: [
          { required: true, message: "三段温度，单位为摄氏度不能为空", trigger: "blur" }
        ],
        p3Time: [
          { required: true, message: "三段时间，单位为分钟不能为空", trigger: "blur" }
        ],
        packPacket: [
          { required: true, message: "包装袋数，单位为个不能为空", trigger: "blur" }
        ],
        packVolume: [
          { required: true, message: "包装容量，单位为毫升或克不能为空", trigger: "blur" }
        ],
        makeTime: [
          { required: true, message: "指令创建时间，格式为YYYY-MM-DD HH:MM:SS不能为空", trigger: "blur" }
        ],
        remark: [
          { required: true, message: "备注说明不能为空", trigger: "blur" }
        ]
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
    /** 查询设备指令列表 */
    getList() {
      this.loading = true;
      listDeviceCommands(this.queryParams).then(response => {
        this.deviceCommandsList = response.rows;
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
        device: undefined,
        name: undefined,
        ip: undefined,
        command: undefined,
        p1Temp: undefined,
        p1Time: undefined,
        p2Temp: undefined,
        p2Time: undefined,
        p3Temp: undefined,
        p3Time: undefined,
        packPacket: undefined,
        packVolume: undefined,
        makeTime: undefined,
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
      this.title = "添加设备指令";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getDeviceCommands(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改设备指令";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateDeviceCommands(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addDeviceCommands(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除设备指令编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delDeviceCommands(ids);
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
      this.download('dec/deviceCommands/export', {
        ...this.queryParams
      }, `deviceCommands_${new Date().getTime()}.xlsx`)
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