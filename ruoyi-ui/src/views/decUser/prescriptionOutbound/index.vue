<!--处方出库-->
<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-row class="nowrap">
        <!-- <el-form-item label="医院名称" prop="hospitalName">
          <el-input v-model="queryParams.hospitalName" placeholder="请输入医院名称" clearable
            @keyup.enter.native="handleQuery" />
        </el-form-item> -->
        <el-form-item label="医院名称" prop="hospitalName">
          <el-select v-model="queryParams.hospitalName" placeholder="请选择医院名称" clearable filterable style="width: 140px;">
            <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="搜索类型" prop="searchType">
          <el-select v-model="queryParams.searchType" placeholder="请选择搜索类型" clearable style="width: 140px;" @change="handleQuery">
            <el-option v-for="dict in dict.type.search_type" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="出库时间">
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
      </el-form-item>
      <el-form-item label="处方状态" prop="prescriptionStatus" >
          <el-select v-model="queryParams.prescriptionStatus" placeholder="请选择处方状态" clearable filterable
            style="width: 140px;">
            <el-option key="1" label="标准出库" value="1"></el-option>
            <el-option key="2" label="退药出库" value="2"></el-option>
            <el-option key="3" label="退药补库存" value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="是否集采" prop="isJiCai" >
          <el-select v-model="queryParams.isJiCai" placeholder="是否集采" clearable filterable
            style="width: 100px;">
            <el-option key="1" label="是" value="1"></el-option>
            <el-option key="2" label="否" value="2"></el-option>
          </el-select>
        </el-form-item>
        <!--  @change="handleQuery" -->
        <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
        <el-form-item class="flex">
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-row>

      <el-form-item label="助记码" prop="pinyin" v-if="gaojiSearch">
        <el-input v-model="queryParams.pinyin" placeholder="请输入助记码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="处方号" prop="prescriptionNo" v-if="gaojiSearch">
        <el-input v-model="queryParams.prescriptionNo" placeholder="请输入处方号" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="药品编码" prop="drugCode" v-if="gaojiSearch">
        <el-input v-model="queryParams.drugCode" placeholder="请输入药品编码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="药品名称" prop="drugName" v-if="gaojiSearch">
        <el-input v-model="queryParams.drugName" placeholder="请输入药品名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="医院编码" prop="hospitalCode" v-if="gaojiSearch">
        <el-input v-model="queryParams.hospitalCode" placeholder="请输入医院编码" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>

      <el-form-item label="患者姓名" prop="patientName" v-if="gaojiSearch">
        <el-input v-model="queryParams.patientName" placeholder="请输入患者姓名" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="仓库级别" prop="warehouseType" v-if="gaojiSearch">
        <el-select v-model="queryParams.warehouseType" placeholder="请选择仓库级别" disabled>
          <el-option v-for="dict in dict.type.warehouse_type" :key="dict.value" :label="dict.label" :value="dict.value"
            clearable @keyup.enter.native="handleQuery"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="开方时间" v-if="gaojiSearch">
          <el-date-picker v-model="dateRange2" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss"
              type="daterange" range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
              :default-time="['00:00:00', '23:59:59']"  @change="handleQuery"></el-date-picker>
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
          v-hasPermi="['dec:prescriptionOutbound:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5" style="position: absolute;right: 100px;top: 5px;" v-if="queryParams.searchType === '医院'">
        出库数量：{{ Number(quantityUsed.toFixed(2)) }} 
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        集采金额：{{ Number(jicaiTotalAmount.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        进货金额：{{ Number(totalSechengPrice.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        总金额：{{ Number(totalAmount.toFixed(2)) }} 元
      </el-col>
      <el-col :span="1.5" style="position: absolute;right: 100px;top: 5px;" v-else>
        出库数量：{{ Number(quantityUsed.toFixed(2)) }} 
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        总金额：{{ Number(totalAmount.toFixed(2)) }} 元
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-if="queryParams.searchType === '医院'" v-loading="loading" :data="prescriptionOutboundList" 
      @selection-change="handleSelectionChange" :cell-style="{ padding: '5px 0' }" border style="table-layout: fixed;">
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="处方数量" align="center" prop="prescriptionSum" width="180px" />
      <el-table-column label="医院名称" align="center" prop="hospitalName" />
      <el-table-column label="医院编码" align="center" prop="hospitalCode" />
      <el-table-column label="副数" align="center" prop="pairs" />
      <el-table-column label="出库数量" align="center" prop="drugAmount" />
      <el-table-column label="进货总价" align="center" prop="totalSechengPrice" />
      <el-table-column label="集采金额" align="center" prop="drugMoney" />
      <el-table-column label="总金额" align="center" prop="drugPrice" />
    </el-table>
    
    <!-- 药材搜索类型表格 -->
    <el-table v-else-if="queryParams.searchType === '药材'" v-loading="loading" :data="prescriptionOutboundList" 
      @selection-change="handleSelectionChange" :cell-style="{ padding: '5px 0' }" border style="table-layout: fixed;">
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="药品编码" align="center" prop="drugCode" />
      <el-table-column label="助记码" align="center" prop="pinyin" />
      <el-table-column label="药品名称" align="center" prop="drugName" />
      <el-table-column label="成本单价" align="center" prop="drugSechengPrice" />
      <el-table-column label="零售单价" align="center" prop="drugSellingPrice" />
      <el-table-column label="药品规格" align="center" prop="drugSpecifications" />
      <el-table-column label="出库数量" align="center" prop="drugAmount" />
      <el-table-column label="药品单位" align="center" prop="drugUnit" />
      <el-table-column label="药材成本价" align="center" prop="costPrice"/>
      <el-table-column label="药材零售价" align="center" prop="drugPrice">
      </el-table-column>
    </el-table>
    
    <!-- 默认表格（其他搜索类型或未选择） -->
    <el-table v-else v-loading="loading" :data="prescriptionOutboundList" 
      @selection-change="handleSelectionChange" :cell-style="{ padding: '5px 0' }" border style="table-layout: fixed;">
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" width="180px" />
      <el-table-column label="医院名称" align="center" prop="hospitalName" width="180px"/>
      <el-table-column label="医院编码" align="center" prop="hospitalCode" width="200px"/>
      <el-table-column label="患者姓名" align="center" prop="patientName" />
      <el-table-column label="药品编码" align="center" prop="drugCode" width="180px"/>
      <el-table-column label="助记码" align="center" prop="pinyin" />
      <el-table-column label="药品名称" align="center" prop="drugName" />
      <el-table-column label="成本单价" align="center" prop="drugSechengPrice" />
      <el-table-column label="零售单价" align="center" prop="drugSellingPrice" />
      <el-table-column label="副数" align="center" prop="pairs" />
      <el-table-column label="出库数量" align="center" prop="drugAmount" />
      <el-table-column label="药品规格" align="center" prop="drugSpecifications" />
      <el-table-column label="药品单位" align="center" prop="drugUnit" />
      <el-table-column label="操作人" align="center" prop="createBy" />
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" :pageSizes="[10, 20, 30, 50, total]" />
  </div>
</template>

<script>
import { listPrescriptionOutbound, getPrescriptionOutbound, delPrescriptionOutbound, addPrescriptionOutbound, updatePrescriptionOutbound } from "@/api/decUser/prescriptionOutbound";

export default {
  name: "PrescriptionOutbound",
  dicts: ['warehouse_type', 'search_type','hospital_dict'],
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
      // 处方出库管理表格数据
      prescriptionOutboundList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        searchType: "",
        prescriptionNo: undefined,
        hospitalName: undefined,
        hospitalCode: undefined,
        patientName: undefined,
        pinyin: undefined,
        drugCode: undefined,
        drugName: undefined,
        warehouseType: "2"
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      },
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容  
      quantityUsed: 0, // 数量
      totalAmount: 0, // 总价
      jicaiTotalAmount: 0, // 集采金额
      totalSechengPrice: 0, // 总进价
      // 日期范围
      dateRange: [],
      dateRange2: [],
    };
  },
  created() {
    this.queryParams.searchType = undefined; 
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
    /** 查询处方出库管理列表 */
    getList() {
      this.loading = true;
      listPrescriptionOutbound(this.queryParams).then(response => {
        this.quantityUsed = 0;
        this.totalAmount = 0;
        this.jicaiTotalAmount = 0;
        this.totalSechengPrice = 0;
        this.prescriptionOutboundList = response.rows;
        this.total = response.total;
        this.loading = false;
        if (this.queryParams.searchType === '医院') {
          this.prescriptionOutboundList.forEach(item => {
            this.quantityUsed += parseFloat(item.drugAmount || 0);
            this.totalAmount += parseFloat(item.drugPrice || 0);
            this.jicaiTotalAmount += parseFloat(item.drugMoney || 0);
            this.totalSechengPrice += parseFloat(item.totalSechengPrice || 0);

          });
        } else {
          // 默认按药材方式计算总金额
          this.prescriptionOutboundList.forEach(item => {
            const amount = parseFloat(item.drugAmount || 0);
            const price = parseFloat(item.drugSellingPrice || 0);
            item.costPrice = (item.drugPrice / 1.25).toFixed(4);
            item.totalAmount = (amount * price).toFixed(2);
            this.quantityUsed += amount;
            // this.totalAmount += amount * price;
            this.totalAmount += parseFloat(item.drugPrice || 0);

            item.drugSechengPrice = Number(item.drugSechengPrice).toFixed(2)
          });
        }``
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
        hospitalName: undefined,
        hospitalCode: undefined,
        patientName: undefined,
        pairs: undefined,
        pinyin: undefined,
        drugCode: undefined,
        drugName: undefined,
        drugSpecifications: undefined,
        drugUnit: undefined,
        drugSellingPrice: undefined,
        drugSechengPrice: undefined,
        drugAmount: undefined,
        createTime: undefined
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      if (this.dateRange && this.dateRange.length > 0) {
        this.queryParams.beginTime = this.dateRange[0];
        this.queryParams.endTime = this.dateRange[1];
      } else {
        this.queryParams.beginTime = undefined;
        this.queryParams.endTime = undefined;
      }
      if (this.dateRange2 && this.dateRange2.length > 0) {
        this.queryParams.beginPrescriptionTime = this.dateRange2[0];
        this.queryParams.endPrescriptionTime = this.dateRange2[1];
      } else {
        this.queryParams.beginPrescriptionTime = undefined;
        this.queryParams.endPrescriptionTime = undefined;
      }
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = [];
      this.dateRange2 = [];

      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dec/prescriptionOutbound/export', {
        ...this.queryParams
      }, `处方出库记录_${this.queryParams.searchType==undefined? '' : this.queryParams.searchType}${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
<style scoped>
/* 弹窗input长度 */
.dialogForm /deep/ .el-form-item__content,
.dialogForm /deep/ .el-select {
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
</style>
