<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-row class="nowrap">
        <el-form-item label="助记码" prop="pinyin">
          <el-input
            v-model="queryParams.pinyin"
            placeholder="请输入助记码"
            clearable
            @keyup.enter.native="handleQuery"
            style="width: 130px;"
          />
        </el-form-item>
        <el-form-item label="药品名称" prop="drugName">
          <el-input
            v-model="queryParams.drugName"
            placeholder="请输入药品名称"
            clearable
            @keyup.enter.native="handleQuery"
            style="width: 150px;"
          />
        </el-form-item>
          <!-- 仓库级别类型 默认1级 -->
          <el-form-item label="仓库级别" prop="warehouseType">
          <el-select v-model="queryParams.warehouseType" placeholder="请选择仓库级别"  filterable style="width: 140px;" @change="handleQuery">
            <el-option v-for="dict in dict.type.warehouse_type" :key="dict.value" :label="dict.label" 
              :value="dict.value"></el-option>
          </el-select>
          
        </el-form-item>
          <el-form-item label="库存状态" prop="inventoryDiscrepancy">
          <el-select v-model="queryParams.inventoryDiscrepancy" placeholder="请选择库存状态" clearable filterable style="width: 140px;" @change="handleQuery">
            <el-option v-for="dict in dict.type.inventory_discrepancy" :key="dict.value" :label="dict.label" 
              :value="dict.value"></el-option>
          </el-select>
          
        </el-form-item>
        <!-- 时间默认今天 -->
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
        <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-row>
          <el-form-item label="处方状态" prop="prescriptionDifference" v-if="gaojiSearch">
          <el-select v-model="queryParams.prescriptionDifference" placeholder="请选择处方出库状态" clearable filterable style="width: 140px;" @change="handleQuery">
            <el-option v-for="dict in dict.type.inventory_discrepancy" :key="dict.value" :label="dict.label" 
              :value="dict.value"></el-option>
          </el-select>
          
        </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:inventoryCheck:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5" style="position: absolute;right: 100px;top: 5px;">
        库存总金额：{{ Number(totalAmount.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        入库总金额：{{ Number(totalInventoryPrice.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        出库总金额：{{ Number(totalOutboundPric.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        处方总金额：{{ Number(totalPOutboundPrice.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        其他总金额：{{ Number(totalNOutboundPrice.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        结余总金额：{{ Number(surplusInventoryPrice.toFixed(2)) }} 元
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table ref="tables" v-loading="loading" :data="inventoryCheckList" @selection-change="handleSelectionChange" @sort-change="handleSortChange" :cell-style="cellStayle" border>
      <el-table-column type="index" label="序号" align="center" />
      <!-- <el-table-column label="仓库名称" align="center" prop="warehouseName" :show-overflow-tooltip="true" /> -->
      <el-table-column label="药品编码" align="center" prop="drugCode" />
      <el-table-column label="药品名称" align="center" prop="drugName" width="100" sortable="custom" :sort-orders="['descending', 'ascending']" />
      <el-table-column label="规格" align="center" prop="drugSpecifications" />
      <el-table-column label="单位" align="center" prop="drugUnit" />
      <el-table-column label="货位号" align="center" prop="drugPlace" width="85" sortable="custom" :sort-orders="['descending', 'ascending']" />
      <el-table-column label="零售单价" align="center" prop="drugSellingPrice" width="100" sortable="custom" :sort-orders="['descending', 'ascending']" />
      <!-- 系统库存 = 当前系统库存数 -->
      <el-table-column label="库存" align="center" prop="drugAmount" sortable="custom" :sort-orders="['descending', 'ascending']"/>
      <!-- <el-table-column label="库存总价" align="center" prop="totalAmount" /> -->
      <!-- 入库数量 =  查询开始时间之前（默认今天）入库数量-->
      <el-table-column label="入库数量" align="center" prop="totalInventory" />
      <!-- <el-table-column label="入库总价" align="center" prop="totalInventoryPrice" /> -->
      <el-table-column label="出库数量" align="center" prop="totalOutbound" />
      <!-- <el-table-column label="出库总价" align="center" prop="totalOutboundPric" /> -->
      <el-table-column label="处方出库记录" align="center" prop="totalPOutbound" width="100"/>
      <!-- <el-table-column label="处方总价" align="center" prop="totalPOutboundPrice" /> -->
      <el-table-column label="实际处方出库" align="center" prop="prescriptionOutbound" width="100"/>
      <el-table-column label="其他出库" align="center" prop="totalNOutbound" />
      <!-- <el-table-column label="其他总价" align="center" prop="totalNOutboundPrice" /> -->
      <el-table-column label="结余库存" align="center" prop="surplusInventory" />
      <!-- <el-table-column label="结余总价" align="center" prop="surplusInventoryPrice" width="100" /> -->
      <el-table-column label="库存差值" align="center" prop="inventoryDiscrepancy" width="100" sortable="custom" :sort-orders="['descending', 'ascending']" />
      <el-table-column label="处方差值" align="center" prop="prescriptionDifference" width="100" sortable="custom" :sort-orders="['descending', 'ascending']" />
      
      <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
            v-hasPermi="['dec:inventoryCheck:query']"
          >查看</el-button>
        </template>
      </el-table-column> -->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </div>
</template>

<script>
// 这里需要根据实际情况引入相关API
// import { listInventoryCheck, getInventoryCheck, delInventoryCheck, addInventoryCheck, updateInventoryCheck, confirmInventoryCheck } from "@/api/decUser/inventoryCheck";
import { listInventory,getinventoryCount } from "@/api/decUser/inventory";
import { listWarehouse } from "@/api/decUser/warehouse";
import { listDrugInfo } from "@/api/decUser/drugInfo";
import { parseTime } from '@/utils/ruoyi';

export default {
  name: "inventoryCheck",
  dicts: ['warehouse_type','inventory_discrepancy'],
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
      // 盘点信息表格数据
      inventoryCheckList: [],
      // 仓库选项
      warehouseOptions: [],
      // 药品选项
      drugOptions: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 是否显示查看弹出层
      viewOpen: false,
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        pinyin: undefined,
        warehouseName: undefined,
        drugName: undefined,
        batchNumber: undefined
      },
      // 表单参数
      form: {
        id: undefined,
        checkNo: undefined,
        warehouseName: undefined,
        drugCode: undefined,
        drugName: undefined,
        batchNumber: undefined,
        drugAmount: 0,
        actualAmount: 0,
        diffAmount: 0,
        checkTime: undefined,
        checkBy: undefined,
        checkStatus: '0',
        checkRemark: undefined
      },
      // 查看表单
      viewForm: {},
      // 表单校验
      rules: {
        warehouseName: [
          { required: true, message: "仓库名称不能为空", trigger: "blur" }
        ],
        drugName: [
          { required: true, message: "药品名称不能为空", trigger: "blur" }
        ],
        batchNumber: [
          { required: true, message: "批号不能为空", trigger: "blur" }
        ],
        actualAmount: [
          { required: true, message: "实际库存不能为空", trigger: "blur" }
        ]
      },
      // 日期范围
      dateRange: [],
      totalAmount: 0, //系统总价
      totalInventoryPrice: 0, //入库总价
      totalOutboundPric: 0, //出库总价
      totalPOutboundPrice: 0, //处方出库总价
      totalNOutboundPrice: 0, //其他出库总价
      surplusInventoryPrice: 0, //结余总价
    };
  },
  created() {
    this.queryParams.warehouseType = '1';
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
    // disabledDate(time) {
    //   // 设置最小日期为6个月前
    //   const today = new Date();
    //   today.setHours(0, 0, 0, 0);
      
    //   return time.getTime() > today.getTime();
    // },
    handleSortChange(column){
      // console.log(column);
      this.queryParams.orderByColumn = column.prop;
      this.queryParams.isAsc = column.order == 'descending' ? 'desc':'asc';
      this.getList();
    },
    cellStayle(row) {
      if (Number(row.row.inventoryDiscrepancy) > 0) {
        return "background-color : #f1e79e";
      } else if (Number(row.row.inventoryDiscrepancy) < 0) {
        return "background-color : #f3cdcd";
      }
    },
    /** 查询盘点列表 */
    getList() {
      this.loading = true;
        getinventoryCount(this.queryParams).then(response => {
          this.inventoryCheckList = response.rows;
          this.total = response.total;
          this.totalAmount = 0;
          this.totalInventoryPrice = 0; //入库总价
          this.totalOutboundPric = 0; //出库总价
          this.totalPOutboundPrice = 0; //处方出库总价
          this.totalNOutboundPrice = 0; //其他出库总价
          this.surplusInventoryPrice = 0; //结余总价
          this.inventoryCheckList.forEach(item => {
            item.totalInventory = Number(item.historicalInventory) + Number(item.currentInventory);
            item.totalOutbound = Number(item.historicalOutbound) + Number(item.currentOutbound);
            if(this.queryParams.beginTime != null && this.queryParams.endTime != null ){

              item.totalPOutbound = Number(item.currentPOutbound);
            }else{

              item.totalPOutbound = Number(item.historicalPOutbound) + Number(item.currentPOutbound);
            }

            item.totalNOutbound = Number(item.historicalNOutbound) + Number(item.currentNOutbound);
            item.totalAmount = (Number(item.drugAmount) * Number(item.drugSellingPrice)).toFixed(2);
            item.totalInventoryPrice = (Number(item.totalInventory) * Number(item.drugSellingPrice)).toFixed(2);
            item.totalOutboundPric = (Number(item.totalOutbound) * Number(item.drugSellingPrice)).toFixed(2);
            item.totalPOutboundPrice = (Number(item.totalPOutbound) * Number(item.drugSellingPrice)).toFixed(2);
            item.totalNOutboundPrice = (Number(item.totalNOutbound) * Number(item.drugSellingPrice)).toFixed(2);
            item.surplusInventoryPrice = (Number(item.surplusInventory) * Number(item.drugSellingPrice)).toFixed(2);

            this.totalAmount += Number(item.totalAmount);
            this.totalInventoryPrice += Number(item.totalInventoryPrice);
            this.totalOutboundPric += Number(item.totalOutboundPric);
            this.totalPOutboundPrice += Number(item.totalPOutboundPrice);
            this.totalNOutboundPrice += Number(item.totalNOutboundPrice);
            this.surplusInventoryPrice += Number(item.surplusInventoryPrice);
          });
          this.loading = false;
        });
        // console.log(this.inventoryCheckList);


    },
    /** 计算差异数量 */
    calculateDiff() {
      this.form.diffAmount = this.form.actualAmount - this.form.drugAmount;
    },
    // 表单重置
    reset() {
      this.form = {
        id: undefined,
        checkNo: undefined,
        warehouseName: undefined,
        drugCode: undefined,
        drugName: undefined,
        batchNumber: undefined,
        drugAmount: 0,
        actualAmount: 0,
        diffAmount: 0,
        checkTime: undefined,
        checkBy: undefined,
        checkStatus: '0',
        checkRemark: undefined
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.queryParams.orderByColumn = '';
      this.queryParams.isAsc = undefined;
      if (this.dateRange && this.dateRange.length > 0) {
        this.queryParams.beginTime = this.dateRange[0];
        this.queryParams.endTime = this.dateRange[1];
      } else {
        this.queryParams.beginTime = undefined;
        this.queryParams.endTime = undefined;
      }
      if (this.$refs.tables) {
        this.$refs.tables.clearSort();
      }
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
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加盘点记录";
    },
    /** 查看按钮操作 */
    handleView(row) {
      this.viewForm = JSON.parse(JSON.stringify(row));
      this.viewOpen = true;
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dec/inventory/inventoryCountExport', {
        ...this.queryParams
      }, `盘点记录_${new Date().getTime()}.xlsx`)
    },
    /** 取消按钮 */
    cancel() {
      this.open = false;
      this.reset();
    },
    // 解析时间
    parseTime
  }
};
</script>

<style scoped>
.el-table /deep/ .el-table__cell {
  padding: 5px 0;
}
</style>
