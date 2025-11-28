<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="设备ID" prop="device">
        <el-input
          v-model="queryParams.device"
          placeholder="请输入设备ID，关联设备表中的设备"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="当前温度" prop="temp">
        <el-input
          v-model="queryParams.temp"
          placeholder="请输入当前温度，单位为摄氏度"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="采集时间" prop="makeTime">
        <el-date-picker clearable
          v-model="queryParams.makeTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择采集时间">
        </el-date-picker>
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
          v-hasPermi="['dec:deviceDynamicData:add']"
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
          v-hasPermi="['dec:deviceDynamicData:edit']"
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
          v-hasPermi="['dec:deviceDynamicData:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:deviceDynamicData:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="deviceDynamicDataList" @selection-change="handleSelectionChange" :cell-style="{padding:'5px 0'}" border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="记录ID" align="center" prop="id" v-if="true"/>
      <el-table-column label="设备ID" align="center" prop="device" />
      <el-table-column label="设备名称" align="center" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <span v-for="(dict, index) in dict.type.device_commands" :key="index" v-if="dict.raw.remark == scope.row.device">
            {{ dict.label }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="当前状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_status" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column label="当前温度(℃)" align="center" prop="temp" />
      <el-table-column label="采集时间" align="center" prop="makeTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.makeTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注说明" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:deviceDynamicData:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:deviceDynamicData:remove']"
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

    <!-- 添加或修改设备动态采集对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="700px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="102px">
        <!-- <el-form-item label="设备ID" prop="device">
          <el-input v-model="form.device" placeholder="请输入设备ID，关联设备表中的设备" />
        </el-form-item> -->
        <el-form-item label="设备名称" prop="device">
          <el-select v-model="form.device" placeholder="请选择设备名称">
            <el-option
              v-for="dict in dict.type.device_commands"
              :key="dict.value"
              :label="dict.label"
              :value="dict.raw.remark"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="当前状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择当前状态">
            <el-option
              v-for="dict in dict.type.dec_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="当前温度(℃)" prop="temp">
          <el-input v-model="form.temp" placeholder="请输入当前温度，单位为摄氏度" />
        </el-form-item>
        <el-form-item label="采集时间" prop="makeTime">
          <el-date-picker clearable
            v-model="form.makeTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择采集时间，格式为YYYY-MM-DD HH:MM:SS">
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
import { listDeviceDynamicData, getDeviceDynamicData, delDeviceDynamicData, addDeviceDynamicData, updateDeviceDynamicData } from "@/api/dec/deviceDynamicData";

export default {
  name: "DeviceDynamicData",
  dicts: ['device_commands', 'dec_status'],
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
      // 设备动态采集表格数据
      deviceDynamicDataList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        device: undefined,
        status: undefined,
        temp: undefined,
        makeTime: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "记录ID，主键不能为空", trigger: "blur" }
        ],
        device: [
          { required: true, message: "设备ID，关联设备表中的设备不能为空", trigger: "blur" }
        ],
        status: [
          { required: true, message: "当前状态，可选值：heating不能为空", trigger: "change" }
        ],
        temp: [
          { required: true, message: "当前温度，单位为摄氏度不能为空", trigger: "blur" }
        ],
        makeTime: [
          { required: true, message: "采集时间，格式为YYYY-MM-DD HH:MM:SS不能为空", trigger: "blur" }
        ],
        // remark: [
        //   { required: true, message: "备注说明不能为空", trigger: "blur" }
        // ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    // 根据数字获取待发送指令
    statusFormat(row) {
      if (row.status == 'heating') {
        return '加热中'
      } else if (row.status == 'free') {
        return '空闲中'
      } else {
        return row.status
      }
    },
    /** 查询设备动态采集列表 */
    getList() {
      this.loading = true;
      listDeviceDynamicData(this.queryParams).then(response => {
        this.deviceDynamicDataList = response.rows;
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
        status: undefined,
        temp: undefined,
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
      this.title = "添加设备动态采集";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getDeviceDynamicData(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改设备动态采集";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateDeviceDynamicData(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addDeviceDynamicData(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除设备动态采集编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delDeviceDynamicData(ids);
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
      this.download('dec/deviceDynamicData/export', {
        ...this.queryParams
      }, `deviceDynamicData_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
