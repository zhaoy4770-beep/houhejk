<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-row class="nowrap">
        <!-- <el-form-item label="助记码" prop="pinyin">
          <el-input
            v-model="queryParams.pinyin"
            placeholder="请输入助记码"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item> -->
        <el-form-item label="库存状态" prop="sxxstatus" >
        <el-select v-model="queryParams.sxxstatus" placeholder="请选择库存状态" clearable :style="{width: '100%'}" filterable @change="handleQuery">
            <el-option v-for="dict in dict.type.inventory_status" :key="dict.value" :label="dict.label" :value="dict.value" ></el-option>
          </el-select>
      </el-form-item>
        <el-form-item label="检索" prop="drugName">
          <el-input
            v-model="queryParams.drugName"
            placeholder="请输入药品信息检索药材"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="供货商" prop="drugSupplier">
          <el-select v-model="queryParams.drugSupplier" placeholder="请选择供货商" clearable :style="{width: '100%'}" filterable>
            <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label" :value="dict.label" ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
        <el-form-item class="flex">
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-row>
<!--      <el-form-item label="货位号" prop="drugPlace" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.drugPlace"
          placeholder="请输入货位号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>-->
<!--      <el-form-item label="批号" prop="batchNumber" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.batchNumber"
          placeholder="请输入批号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>-->
      <el-form-item label="药品编码" prop="drugCode" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.drugCode"
          placeholder="请输入药品编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="生产厂商" prop="drugProducer" v-if="gaojiSearch">
        <el-select v-model="queryParams.drugProducer" placeholder="请选择生产厂商" clearable :style="{width: '100%'}" filterable>
          <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label" :value="dict.label" ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="产地" prop="drugOrigin" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.drugOrigin"
          placeholder="请输入产地"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库名称" prop="warehouseName" v-if="gaojiSearch">
          <el-input
            v-model="queryParams.warehouseName"
            placeholder="请输入仓库名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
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
          v-hasPermi="['dec:inventory:add']"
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
          v-hasPermi="['dec:inventory:edit']"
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
          v-hasPermi="['dec:inventory:remove']"
        >删除</el-button> 
      </el-col>-->
      <el-col :span="1.5">
        <el-button 
        type="primary" 
        icon="el-icon-search" 
        size="mini" 
        @click="replenishOrder">补货单</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:inventory:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5" style="position: absolute;right: 100px;top: 5px;">
        成本总价：{{ Number(cbtotalMoney.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        零售总价：{{ Number(lstotalMoney.toFixed(2)) }} 元
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table ref="tables" v-loading="loading" :data="inventoryList" @selection-change="handleSelectionChange" :cell-style="cellStayle" @sort-change="handleSortChange" border class="tableStock">
      <!-- <el-table-column type="selection" width="55" align="center" /> -->
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="仓库名称" align="center" prop="warehouseName" width="200" :show-overflow-tooltip="true" />
      <el-table-column label="助记码" align="center" prop="pinyin" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="药品名称" align="center" prop="drugName" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="药品总数量" align="center" prop="drugAmount" sortable="custom" :sort-orders="['descending', 'ascending']" width="120">
        <template slot-scope="scope">
          <span>{{ Number(scope.row.drugAmount) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="二级库存" align="center" prop="drugAmountTwo"  width="120">
        <template slot-scope="scope">
          <span>{{ Number(scope.row.drugAmountTwo) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="药品规格" align="center" prop="drugSpecifications" :show-overflow-tooltip="true" />
      <el-table-column label="药品单位" align="center" prop="drugUnit" :show-overflow-tooltip="true" />
      <el-table-column label="成本单价" align="center" prop="drugSechengPrice" width="120" />
      <el-table-column label="零售单价" align="center" prop="drugSellingPrice" width="120" />
      <el-table-column label="成本总价" align="center"  width="120" >
        <template slot-scope="scope">
          <span>{{ Number(scope.row.drugSechengPriceAmount.toFixed(2)) }}</span>
        </template>
      </el-table-column>

      <el-table-column label="零售总价" align="center" width="120" >
        <template slot-scope="scope">
          <span>{{ Number(scope.row.drugSellingPriceAmount.toFixed(2)) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="库存上限" align="center" prop="inventoryMaximum">
        <template slot-scope="scope">
          <span>{{ Number(scope.row.inventoryMaximum) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="库存下限" align="center" prop="inventoryMinimal">
        <template slot-scope="scope">
          <span>{{ Number(scope.row.inventoryMinimal) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="货位号" align="center" prop="drugPlace" sortable="custom" :sort-orders="['descending', 'ascending']" width="100" />
<!--      <el-table-column label="批号" align="center" prop="batchNumber" />-->
      <el-table-column label="药品编码" align="center" prop="drugCode" width="200" />
      <el-table-column label="供货商" align="center" prop="drugSupplier" width="200" :show-overflow-tooltip="true" />
      <el-table-column label="生产厂商" align="center" prop="drugProducer" width="200" :show-overflow-tooltip="true" />
      <el-table-column label="产地" align="center" prop="drugOrigin" width="200"/>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <!-- <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/> -->
          <el-switch
            v-model="scope.row.status"
            active-value= "0"
            inactive-value= "1"
            @change="handleStatusChange(scope.row)"
          ></el-switch>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180px" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:inventory:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleOutboundUpdate(scope.row)"
            v-hasPermi="['dec:inventory:edit1']"
          >出库</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:inventory:remove']"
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

    <!-- 添加或修改库存信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="82px" :inline="true" class="dialogForm">
        <el-form-item label="仓库名称" prop="warehouseName">
          <el-input v-model="form.warehouseName" placeholder="请输入仓库名称" disabled />
        </el-form-item>
        <!-- <el-form-item label="货位号" prop="drugPlace">
          <el-input v-model="form.drugPlace" placeholder="请输入货位号" disabled />
        </el-form-item> -->
<!--        <el-form-item label="批号" prop="batchNumber">
          <el-input v-model="form.batchNumber" placeholder="请输入批号" disabled />
        </el-form-item>-->
        <el-form-item label="药品编码" prop="drugCode">
          <el-input v-model="form.drugCode" placeholder="请输入药品编码" disabled />
        </el-form-item>
        <el-form-item label="药品名称" prop="drugName">
          <el-input v-model="form.drugName" placeholder="请输入药品名称" disabled />
        </el-form-item>
        <el-form-item label="药品总数量" prop="drugAmount">
          <el-input v-model="form.drugAmount" placeholder="请输入药品总数量" disabled />
        </el-form-item>
        <el-form-item label="出库数量" prop="drugOutBoundAmount" v-if="!ifShow">
          <el-input-number style="width: 260px" :min="0" :precision="2" v-model="form.drugOutBoundAmount" placeholder="请输入药品出库数量" />
        </el-form-item>
        <el-form-item label="出库说明" prop="drugOutBoundRemark" v-if="!ifShow">
          <el-input type="textarea" v-model="form.drugOutBoundRemark" placeholder="请输入出库说明" />
        </el-form-item>
        <el-form-item label="药品规格" prop="drugSpecifications" v-if="ifShow">
          <el-input v-model="form.drugSpecifications" placeholder="请输入药品规格" disabled />
        </el-form-item>
        <el-form-item label="药品单位" prop="drugUnit" v-if="ifShow">
          <el-input v-model="form.drugUnit" placeholder="请输入药品单位" disabled />
        </el-form-item>
        <el-form-item label="供货商" prop="drugSupplier" v-if="ifShow">
          <el-select v-model="form.drugSupplier" placeholder="请选择供货商" disabled>
            <el-option
              v-for="dict in dict.type.dec_supplier"
              :key="dict.value"
              :label="dict.label"
              :value="dict.label"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="生产厂商" prop="drugProducer" v-if="ifShow">
          <el-select v-model="form.drugProducer" placeholder="请选择生产厂商" disabled>
            <el-option
              v-for="dict in dict.type.dec_manufacturer"
              :key="dict.value"
              :label="dict.label"
              :value="dict.label"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="产地" prop="drugOrigin" v-if="ifShow">
          <el-input v-model="form.drugOrigin" placeholder="请输入产地" disabled />
        </el-form-item>
        <el-form-item label="状态" prop="status" v-if="ifShow">
          <el-switch
            v-model="form.status"
            active-value= "0"
            inactive-value= "1"
            @change="handleStatusChange(form, 1)"
          ></el-switch>
        </el-form-item>
        <el-row>
          <el-col :span="23 / 2">
            <el-form-item label="成本单价" prop="drugSechengPrice" v-if="ifShow">
              <el-input-number style="width: 260px" :min="0" v-model="form.drugSechengPrice" placeholder="请输入成本单价"  />
            </el-form-item>
          </el-col>
          <el-col :span="23 / 2">
            <el-form-item label="零售单价" prop="drugSellingPrice" v-if="ifShow">
              <el-input-number style="width: 260px" :min="0" v-model="form.drugSellingPrice" placeholder="请输入零售单价" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="库存上限" prop="inventoryMaximum" v-if="ifShow">
          <el-input-number style="width: 260px" :min="0" :precision="0" v-model="form.inventoryMaximum" placeholder="请输入库存上限" />
        </el-form-item>
        <el-form-item label="库存下限" prop="inventoryMinimal" v-if="ifShow">
          <el-input-number style="width: 260px" :min="0" :precision="0" v-model="form.inventoryMinimal" placeholder="请输入库存下限" />
        </el-form-item>

        <el-form-item label="货位号" prop="drugPlace">
          <el-input v-model="form.drugPlace" placeholder="请输入货位号" />
        </el-form-item>

        <el-form-item label="医院:" prop="hospitalCode" v-if="!ifShow">
          <el-select v-model="form.hospitalCode" placeholder="请选择所属医院" clearable style="width: 220px" filterable>
            <el-option v-for="dict in dict.type.hospital_dict" :key="dict.label" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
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
import { listInventory, getInventory, delInventory, addInventory, updateInventory } from "@/api/decUser/inventory";
import { updateDrugInfo } from '@/api/decUser/drugInfo'

export default {
  name: "inventory",
  dicts: ['dec_supplier', 'dec_manufacturer','inventory_status','hospital_dict'],
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      drugNames: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 库存信息表格数据
      inventoryList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        warehouseName: undefined,
        drugPlace: undefined,
        batchNumber: undefined,
        drugCode: undefined,
        drugName: undefined,
        drugSupplier: undefined,
        drugProducer: undefined,
        drugOrigin: undefined,
        status: undefined,
        warehouseType: "1",
      },
      // 表单参数
      form: {
        warehouseType: "1",
      },
      // 表单校验
      rules: {
      //   id: [
      //     { required: true, message: "不能为空", trigger: "blur" }
      //   ],
      //   warehouseName: [
      //     { required: true, message: "仓库名称不能为空", trigger: "blur" }
      //   ],
      //   drugPlace: [
      //     { required: true, message: "货位号不能为空", trigger: "blur" }
      //   ],
      //   batchNumber: [
      //     { required: true, message: "批号不能为空", trigger: "blur" }
      //   ],
      //   drugCode: [
      //     { required: true, message: "药品编码不能为空", trigger: "blur" }
      //   ],
      //   drugName: [
      //     { required: true, message: "药品名称不能为空", trigger: "blur" }
      //   ],
      //   drugAmount: [
      //     { required: true, message: "药品总数量不能为空", trigger: "blur" }
      //   ],
      //   drugSpecifications: [
      //     { required: true, message: "药品规格不能为空", trigger: "blur" }
      //   ],
      //   drugUnit: [
      //     { required: true, message: "药品单位不能为空", trigger: "blur" }
      //   ],
      //   drugSupplier: [
      //     { required: true, message: "供货商不能为空", trigger: "blur" }
      //   ],
      //   drugProducer: [
      //     { required: true, message: "生产厂商不能为空", trigger: "blur" }
      //   ],
      //   drugOrigin: [
      //     { required: true, message: "产地不能为空", trigger: "blur" }
      //   ],
      //  inventoryMaximum: [
      //     { required: true, message: "库存上限不能为空", trigger: "blur" }
      //   ],
      //  inventoryMinimal: [
      //     { required: true, message: "库存下限不能为空", trigger: "blur" }
      //   ],
        drugOutBoundAmount: [
          { required: true, message: "出库数量不能为空", trigger: "blur" }
        ],
        hospitalCode: [
          { required: true, message: "所属医院不能为空", trigger: "blur" }
        ],
      },
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容
      ifShow: true,//是否展示
      cbtotalMoney: 0, // 成本总价
      lstotalMoney: 0, // 零售总价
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
    cellStayle(row) {
      if (Number(row.row.inventoryMinimal) == Number(row.row.drugAmount)) {
        return "background-color : #f1e79e";
      } else if (Number(row.row.inventoryMinimal) > Number(row.row.drugAmount)) {
        return "background-color : #f3cdcd";
      }
    },
    /** 查询库存信息列表 */
    getList() {
      this.loading = true;
      listInventory(this.queryParams).then(response => {
        this.cbtotalMoney = 0; // 成本总价
        this.lstotalMoney = 0; // 零售总价
        this.inventoryList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.inventoryList.forEach(item => {
          item.drugSechengPriceAmount = (Number(item.drugAmount) * Number(item.drugSechengPrice)) * 100 / 100;
          item.drugSellingPriceAmount = (Number(item.drugAmount) * Number(item.drugSellingPrice)) * 100 / 100;
          this.cbtotalMoney += item.drugSechengPriceAmount;
          this.lstotalMoney += item.drugSellingPriceAmount;
        })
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
        warehouseName: undefined,
        drugPlace: undefined,
        batchNumber: undefined,
        drugCode: undefined,
        drugName: undefined,
        drugAmount: undefined,
        drugSpecifications: undefined,
        drugUnit: undefined,
        drugSupplier: undefined,
        drugProducer: undefined,
        drugOrigin: undefined,
        drugSechengPrice: undefined,
        drugSellingPrice: undefined,
        inventoryMaximum: undefined,
        inventoryMinimal: undefined,
        delFlag: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        drugInfoId: undefined,
        status: '0',
        drugOutBoundAmount: 1,
        drugOutBoundRemark: undefined,
        warehouseType: "1",
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.queryParams.isAsc = undefined;
      if (this.$refs.tables) {
        this.$refs.tables.clearSort();
      }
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
      this.drugNames = selection.map(item => item.drugName)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 排序触发事件 */
    handleSortChange(column, prop, order) {
      this.queryParams.orderByColumn = column.prop;
      this.queryParams.isAsc = column.order;
      this.getList();
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加库存信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.ifShow = true;
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getInventory(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.form.drugAmount = Number(this.form.drugAmount);
        this.open = true;
        this.title = "修改库存信息";
      });
    },
    /** 出库按钮操作 */
    handleOutboundUpdate(row) {
      this.ifShow = false;
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getInventory(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "药品出库";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if(Number(this.form.limitedPrice) != 0 && Number(this.form.drugSellingPrice) > Number(this.form.limitedPrice)){
          this.$modal.msg("该药材的零售价大于限价，请重新输入!");
          return
        }
        if (valid) {
          this.buttonLoading = true;
          this.form.flag = !this.ifShow;
          this.form.outType = 2;
          if (this.form.id != null) {
            updateInventory(this.form).then(response => {
              this.$modal.msgSuccess(this.ifShow ? "修改成功" : "出库成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addInventory(this.form).then(response => {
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
      const drugNames = row.drugName || this.drugNames.join(',');
      this.$modal.confirm('是否确认删除药品名称为"' + drugNames + '"的数据项？').then(() => {
        this.loading = true;
        return delInventory(ids);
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
      this.download('dec/inventory/export', {
        ...this.queryParams
      }, `一级库房库存记录_${new Date().getTime()}.xlsx`)
    },
    handleStatusChange(row, num) {
      let that = this;
      let text = row.status == "1" ? "停用" : "启用";
      if (!row.drugSellingPrice) {
        row.status = !row.status;
        that.$modal.msg('零售单价为空，请设置零售单价再次开启!');
        return
      }
      if (num == 1) {
        return
      }
      that.$modal.confirm('确认要"' + text + '"药品名称为"' + row.drugName + '"的数据吗？').then(function() {
        return updateInventory(row);
      }).then(() => {
        that.$modal.msgSuccess(text + "成功");
      }).catch(function() {
        that.$modal.msg('已取消操作');
        row.status = row.status == "1" ? "0" : "1";
      });
    },
    replenishOrder(){
      var data = { status: "0", warehouseType: "1", warehouseName: this.queryParams.warehouseName, sxxstatus: "1" }
      this.download('dec/inventory/export', {
        ...data
      }, `一级库房补货单_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>

<style scoped>
/* 弹窗input长度 */
.dialogForm /deep/ .el-form-item__content, .dialogForm /deep/ .el-select {
  width: 260px;
}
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
.tableStock /deep/ .el-table__cell {
  padding: 5px 0;
}
</style>
