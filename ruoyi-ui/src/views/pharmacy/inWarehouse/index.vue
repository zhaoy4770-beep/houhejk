<!--二级药房入库管理-->
<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-row class="nowrap">
        <el-form-item label="入库单号" prop="warehouseReceipt">
          <el-input v-model="queryParams.warehouseReceipt" placeholder="请输入入库单号" clearable
            @keyup.enter.native="handleQuery" style="width: 180px" />
        </el-form-item>
        <el-form-item label="药材名称" prop="drugName">
          <el-input v-model="queryParams.drugName" placeholder="药材名称" clearable @keyup.enter.native="handleQuery"
            style="width: 150px" />
        </el-form-item>
        <el-form-item label="申请状态" prop="inStatus">
          <el-select v-model="queryParams.inStatus" placeholder="申请状态" clearable @change="handleQuery"
            style="width: 100px">
            <el-option v-for="dict in dict.type.in_warehouse_status" :key="dict.value" :label="dict.label"
              :value="dict.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="单据时间">
          <el-date-picker v-model="dateRange" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss" type="daterange"
            range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
            :default-time="['00:00:00', '23:59:59']"></el-date-picker>
        </el-form-item>

        <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-row>
      <el-form-item label="仓库名称" prop="warehouseName" v-if="gaojiSearch">
          <el-input v-model="queryParams.warehouseName" placeholder="请输入仓库名称" clearable
            @keyup.enter.native="handleQuery" style="width: 180px" />
        </el-form-item>
      <el-form-item label="供应商" prop="drugSupplier" v-if="gaojiSearch">
        <el-select v-model="queryParams.drugSupplier" placeholder="请选择生产厂商" clearable :style="{ width: '100%' }"
          filterable>
          <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label"
            :value="dict.label"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="生产厂商" prop="drugProducer" v-if="gaojiSearch">
        <el-select v-model="queryParams.drugProducer" placeholder="请选择生产厂商" clearable :style="{ width: '100%' }"
          filterable>
          <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label"
            :value="dict.label"></el-option>
        </el-select>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd(1)"
          v-hasPermi="['dec:inWarehouse2:add']">药房入库申请</el-button>
      </el-col>
      <!-- <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['dec:inWarehouse:edit']"
        >修改</el-button>
      </el-col> -->
      <!--      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['dec:inWarehouse:remove']"
        >删除</el-button>
      </el-col>-->
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd(2)"
          v-hasPermi="['dec:inWarehouse2:add']">非正常入库</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport">导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-edit" size="mini" @click="batchShipmentList">批量审核</el-button>
      </el-col>
      <el-col :span="1.5" style="position: absolute;right: 100px;top: 5px;">
        药品总价：{{ Number(ztotalMoney.toFixed(2)) }} 元
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="inWarehouseList" @selection-change="handleSelectionChange"
      :cell-style="{ padding: '5px 0' }" border>
      <el-table-column type="selection" width="55" align="center" />
      <!--      <el-table-column type="selection" width="55" align="center" />-->
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="单据时间" align="center" prop="receiptTime" width="190">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.receiptTime) }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="来源类型" align="center" prop="sourceType" :show-overflow-tooltip="true" /> -->
      <el-table-column label="入库单号" align="center" prop="warehouseReceipt" :show-overflow-tooltip="true" width="150" />
   
      <el-table-column label="药品名称" align="center" prop="drugName" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="药品规格" align="center" prop="drugSpecifications" :show-overflow-tooltip="true"
        width="120" />
      <el-table-column label="药品单位" align="center" prop="drugUnit" :show-overflow-tooltip="true" width="100" />
      <!--      <el-table-column label="药材等级" align="center" prop="yaocaidj" :show-overflow-tooltip="true" width="100" />-->
      <el-table-column label="药品数量" align="center" prop="drugAmount" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <span>{{ Number(scope.row.drugAmount) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="进货单价" align="center" prop="drugPurchasePrice" :show-overflow-tooltip="true" />
      <!--      <el-table-column label="药品总价" align="center" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <span>{{ Number((Number(scope.row.drugAmount) * Number(scope.row.drugPurchasePrice)).toFixed(2)) }}</span>
        </template>
      </el-table-column>-->
      <el-table-column label="药品编码" align="center" prop="drugCode" :show-overflow-tooltip="true" />
      <el-table-column label="货位号" align="center" prop="drugPlace" :show-overflow-tooltip="true" />
      <!-- <el-table-column label="批号" align="center" prop="batchNumber" :show-overflow-tooltip="true" width="100" /> -->
      <!--      <el-table-column label="生产日期" align="center" prop="manufactureDate" :show-overflow-tooltip="true" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.manufactureDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="失效日期" align="center" prop="expiringDate" :show-overflow-tooltip="true" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expiringDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>-->
      <el-table-column label="入库类型" align="center" prop="inType" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.in_warehouse_type" :value="scope.row.inType" />
        </template>
      </el-table-column>
      <el-table-column label="创建人" align="center" prop="createBy" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="供货商" align="center" prop="drugSupplier" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="生产厂商" align="center" prop="drugProducer" :show-overflow-tooltip="true" width="200" />

      <el-table-column label="状态" align="center" prop="inStatus" class-name="small-padding fixed-width" width="150"
        fixed="right">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.in_warehouse_status" :value="scope.row.inStatus" />
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="仓库名称" align="center" prop="warehouseName" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleUpdate(scope.row, true)"
            v-hasPermi="['dec:inWarehouse:view']">查看</el-button>

          <!-- 只有状态为1(待审核)且用户有审核权限时才显示审核按钮 -->
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row, false)"
            v-if="scope.row.inStatus == 1 && hasPermi('dec:inWarehouse:edit')">审核</el-button>

          <!-- 只有状态为2(待确认)且用户有确认权限时才显示确认按钮 -->
          <el-button size="mini" type="text" icon="el-icon-check" @click="handleUpdate(scope.row, false)"
            v-if="scope.row.inStatus == 2 && hasPermi('dec:inWarehouse3:edit')">确认</el-button>

          <!--          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:inWarehouse:remove']"
          >删除</el-button>-->
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="1150px" append-to-body>
      <el-form ref="orderForms" :model="orderForm" :rules="orderrules" size="small" :inline="true" v-show="showSearch"
        label-width="140px">
        <el-form-item label="总金额：" prop="totalMoney" style="position: absolute;top: 15px;right: 5%;">
          <span>{{ Number(totalMoney.toFixed(2)) }} 元</span>
        </el-form-item>
        <el-form-item label="申请仓库:" prop="warehouseName">
          <el-autocomplete style="width: 220px" class="inline-input" v-model="orderForm.warehouseName"
            :fetch-suggestions="querySearchRepository" @select="handleSelectRepository" placeholder="请选择申请仓库" clearable>
          </el-autocomplete>
        </el-form-item>
        <el-form-item label="入库日期:" prop="receiptTime">
          <el-date-picker style="width: 220px" v-model="orderForm.receiptTime" type="date" value-format="yyyy-MM-dd"
            placeholder="请选择入库日期" clearable disabled>
          </el-date-picker>
        </el-form-item>
        <el-form-item label="入库单号:" prop="warehouseReceipt">
          <el-input style="width: 220px" v-model="orderForm.warehouseReceipt" placeholder="请输入入库单号" clearable
            disabled />
        </el-form-item>
      </el-form>
      <el-form ref="itemform" size="small" :model="itemform" :inline="true" :rules="itemrules" label-width="140px">
        <el-form-item label="药材名称:" prop="drugName" class="searchName">
          <el-autocomplete class="inline-input" v-model="itemform.drugName" :fetch-suggestions="querySearchGoods"
            @select="handleSelectGoods" popper-class="hide-popper" placeholder="请输入药材名称" style="width: 220px"
            clearable></el-autocomplete>
        </el-form-item>
        <el-form-item label="入库数量(g):" prop="drugAmount" style="position: relative;">
          <el-input-number style="width: 220px" :min="0" :precision="2" v-model="itemform.drugAmount"
            @change="validationAmount" placeholder="请输入入库数量" />
          <span v-if="itemform.totalDrugAmount !== undefined" style="
            position: absolute;
            left: 220px; 
            top: 0px;   
            white-space: nowrap;
            font-size: 14px;
            color: #666;
          ">
            {{ itemform.totalDrugAmount }} {{ itemform.totalDrugUnit }}
          </span>
        </el-form-item>

        <el-form-item label="进货单价:" prop="drugPurchasePrice">
          <el-input-number style="width: 220px" :precision="4" v-model="itemform.drugPurchasePrice" disabled />
        </el-form-item>
        <!--        <el-form-item label="药材等级:" prop="yaocaidj">
          <el-radio-group v-model="itemform.yaocaidj" style="width: 220px" disabled>
            <el-radio v-for="(item, index) in yaocaidjOptions" :key="index" :label="item.label">{{ item.label }}</el-radio>
          </el-radio-group>
        </el-form-item>-->
        <el-form-item label="药品规格:" prop="drugSpecifications">
          <el-input style="width: 220px" v-model="itemform.drugSpecifications" disabled />
        </el-form-item>
        <el-form-item label="药品库存:" prop="totalDrugAmount">
          <el-input-number style="width: 220px" v-model="this.totalDrugAmount" disabled />
        </el-form-item>
        <el-form-item label="药品单位:" prop="drugUnit">
          <el-input style="width: 220px" v-model="itemform.drugUnit" disabled />
        </el-form-item>
        <el-form-item label="供货商:" prop="drugSupplier">
          <el-select v-model="itemform.drugSupplier" clearable style="width: 220px" filterable disabled>
            <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="生产厂商:" prop="drugProducer">
          <el-select v-model="itemform.drugProducer" clearable style="width: 220px" filterable disabled>
            <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="产地:" prop="drugOrigin">
          <el-input style="width: 220px" v-model="itemform.drugOrigin" disabled />
        </el-form-item>

        <!--        <el-form-item label="生产日期:" prop="manufactureDate">
          <el-date-picker
            style="width: 220px"
            v-model="itemform.manufactureDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择生产日期"
            clearable
            disabled
          >
          </el-date-picker>
        </el-form-item>
        <el-form-item label="失效日期:" prop="expiringDate">
          <el-date-picker
            style="width: 220px"
            v-model="itemform.expiringDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择失效日期"
            clearable
            disabled
          >
          </el-date-picker>
        </el-form-item>-->
        <el-form-item label="备注:" prop="remark">
          <el-input style="width: 220px" type="textarea" :rows="1" v-model="itemform.remark" clearable
            placeholder="请输入备注" />
        </el-form-item>
        <el-form-item label="货位号:" prop="drugPlace">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.drugPlace" clearable
            placeholder="请输入货位号" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" size="mini" @click="addOrder">添加</el-button>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" size="mini" @click="replenishOrder">智能补货</el-button>
        </el-form-item>
      </el-form>
      <!-- <el-table v-loading="loading" :data="goodsList" max-height="500" :cell-style="{padding:'5px 0'}" border class="goodsquerygoodsquery" v-if="itemform.drugName && queryShow"  @row-click="handleSelectGoods">
        <el-table-column label="材料名称" align="center" prop="name" width="200"/>
        <el-table-column label="规格/型号" align="center" prop="sp">
          <template slot-scope="scope">
            <span>{{ scope.row.sp }}/{{ scope.row.model }}</span>
          </template>
        </el-table-column>
        <el-table-column label="当前仓库库存" align="center" prop="curStock" width="100" />
        <el-table-column label="单价" align="center" prop="price" width="60"/>
        <el-table-column label="单位" align="center" prop="unit" width="60"/>
        <el-table-column label="厂商" align="center" prop="manufacturerName" width="220"/>
      </el-table> -->

      <el-table v-loading="loading" :data="orderForm.spdOrderItemList" :cell-style="{ padding: '5px 0' }" border
        class="spdGoodsBatchs">
        <el-table-column label="药品名称" align="center" prop="drugName" width="200" />
        <el-table-column label="药品规格" align="center" prop="drugSpecifications" />
        <el-table-column label="药品类型" align="center" prop="drugType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.dec_medicinal_type" :value="scope.row.drugType" />
          </template>
        </el-table-column>
        <el-table-column label="药品单位" align="center" prop="drugUnit" />
        <el-table-column label="入库数量" align="center" prop="drugAmount" width="160">
          <template slot-scope="scope">
            <span v-if="orderForm.id">{{ Number(scope.row.drugAmount) }}</span>
            <el-input-number style="width: 140px" :min="0" :max="Number(scope.row.primaryInventory)" :precision="2"
              v-model="scope.row.drugAmount" v-else @change="handleChange" />
          </template>
        </el-table-column>
        <el-table-column label="进货单价" align="center" prop="drugPurchasePrice" />
        <el-table-column label="库存上限" align="center" prop="inventoryMaximum" />
        <el-table-column label="库存下限" align="center" prop="inventoryMinimal" />
        <el-table-column label="当前库存" align="center" prop="currentDrugAmount" />
        <el-table-column label="一级库存" align="center" prop="primaryInventory" />

        <!-- <el-table-column label="供货商" align="center" prop="drugSupplier">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.dec_supplier" :value="scope.row.drugSupplier"/>
          </template>
        </el-table-column>
        <el-table-column label="生产厂商" align="center" prop="drugProducer">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.dec_manufacturer" :value="scope.row.drugProducer"/>
          </template>
        </el-table-column> -->
        <el-table-column label="产地" align="center" prop="drugOrigin" width="150" />
        <!-- <el-table-column label="货位号" align="center" prop="drugPlace" /> -->
        <el-table-column label="操作" align="center" width="70" fixed="right">
          <template slot-scope="scope">
            <!-- <el-button type="primary" plain size="mini" @click="getLookFlow(scope.row)" v-if="orderForm.id">查看流程</el-button> -->
            <el-button type="danger" plain size="mini" @click="deleteOrder(scope.$index)"
              v-if="!orderForm.id">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <!-- <el-button type="danger" @click="handleDelete(orderForm)" v-if="orderForm.id" v-hasPermi="['yewuSpd:dingdansq:remove']">删 除</el-button> -->
        <el-button type="primary" :disabled="isClicked" @click="submitOrderForm">提 交</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="入库信息" :visible.sync="opens" width="780px" append-to-body>
      <el-form ref="form" :model="form" size="small" :inline="true" label-width="82px" class="spanwidth">
        <el-form-item label="当前仓库:" prop="warehouseName">
          <span>{{ form.warehouseName }}</span>
        </el-form-item>
        <el-form-item label="入库日期:" prop="receiptTime">
          <span>{{ parseTime(form.receiptTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </el-form-item>
        <el-form-item label="入库单号：" prop="warehouseReceipt">
          <span>{{ form.warehouseReceipt }}</span>
        </el-form-item>
        <el-form-item label="总金额：" prop="totalMoney">
          <span>{{ Number(totalMoney.toFixed(2)) }} 元</span>
        </el-form-item>
        <el-form-item label="药材名称：" prop="drugName">
          <span>{{ form.drugName }} </span>
        </el-form-item>
        <el-form-item label="药品规格：" prop="drugSpecifications">
          <span>{{ form.drugSpecifications }}</span>
        </el-form-item>
        <el-form-item label="药品单位：" prop="drugUnit">
          <span>{{ form.drugUnit }}</span>
        </el-form-item>
        <el-form-item label="入库数量：" prop="drugAmount">
          <span>{{ Number(form.drugAmount) }}</span>
        </el-form-item>
        <el-form-item label="进货单价：" prop="drugPurchasePrice">
          <span>{{ form.drugPurchasePrice }} 元</span>
        </el-form-item>
        <!--        <el-form-item label="药材等级：" prop="supplierName">
          <span>{{ form.yaocaidj }}</span>
        </el-form-item>-->
        <el-form-item label="供货商：" prop="drugSupplier">
          <span>{{ form.drugSupplier }}</span>
        </el-form-item>
        <el-form-item label="生产厂商：" prop="drugProducer">
          <span>{{ form.drugProducer }}</span>
        </el-form-item>
        <el-form-item label="产地：" prop="drugOrigin">
          <span>{{ form.drugOrigin }}</span>
        </el-form-item>
        <el-form-item label="货位号：" prop="drugPlace">
          <span>{{ form.drugPlace }}</span>
        </el-form-item>
        <el-form-item label="备注：" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入反馈内容!" :disabled=flag />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button v-hasPermi="['dec:inWarehouse:edit']" v-if="!flag && form.inStatus == 1" type="primary"
          @click="submitForm('2')">通 过</el-button>
        <el-button v-hasPermi="['dec:inWarehouse:edit']" v-if="!flag && form.inStatus == 1" type="primary"
          @click="submitForm('3')">驳 回</el-button>
        <el-button v-hasPermi="['dec:inWarehouse3:edit']" v-if="!flag && form.inStatus == 2" type="primary"
          @click="submitForm('4')">通 过</el-button>
        <el-button v-hasPermi="['dec:inWarehouse3:edit']" v-if="!flag && form.inStatus == 2" type="primary"
          @click="submitForm('1')">驳 回</el-button>
        <el-button @click="opens = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import moment from "moment"; // 日期选择
import {
  listInWarehouse,
  getInWarehouse,
  delInWarehouse,
  addInWarehouse,
  updateInWarehouse,
  addPharmacyInWarehouse,
  updateInWarehouseStatus,
  updateInWarehouseStatusBatch
} from '@/api/decUser/inWarehouse'
import { listWarehouse } from "@/api/decUser/warehouse"; // 获取仓库列表
import { listDrugInfo } from "@/api/decUser/drugInfo"; // 药品列表
import { listInventory } from "@/api/decUser/inventory";

export default {
  dicts: ['dec_medicinal_type', 'dec_supplier', 'dec_manufacturer', 'in_warehouse_status', 'in_warehouse_type'],
  name: "InWarehouse",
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
      // 入库信息表格数据
      inWarehouseList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      opens: false,
      flag: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        warehouseReceipt: undefined,
        warehouseName: undefined,
        warehouseType: "2",
        inStatus: undefined,
        drugName: undefined
      },
      dateRange: [], // 单据时间
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        /*         sourceType: [
                  { required: true, message: "来源类型不能为空", trigger: "blur" }
                ], */
        warehouseReceipt: [
          { required: true, message: "入库单号不能为空", trigger: "blur" }
        ],
        warehouseName: [
          { required: true, message: "仓库名称不能为空", trigger: "blur" }
        ],
        /*         drugPlace: [
                  { required: true, message: "货位号不能为空", trigger: "blur" }
                ], */
        drugAmount: [
          { required: true, message: "药品数量不能为空", trigger: "blur" }
        ],
        drugPurchasePrice: [
          { required: true, message: "进货单价不能为空", trigger: "blur" }
        ],
        drugCode: [
          { required: true, message: "药品编码不能为空", trigger: "blur" }
        ],
        drugName: [
          { required: true, message: "药品名称不能为空", trigger: "blur" }
        ],
        /*         batchNumber: [
                  { required: true, message: "批号不能为空", trigger: "blur" }
                ],
                drugSupplier: [
                  { required: true, message: "供货商不能为空", trigger: "blur" }
                ],
                drugProducer: [
                  { required: true, message: "生产厂商不能为空", trigger: "blur" }
                ], */
      },
      orderForm: { // 批量添加订单
        warehouseName: null,
        receiptTime: null,
        spdOrderItemList: [],
        warehouseReceipt: null
      },
      orderrules: {
        warehouseName: [
          { required: true, message: "申请仓库不能为空", trigger: "change" }
        ],
        receiptTime: [
          { required: true, message: "入库日期不能为空", trigger: "change" }
        ],
        warehouseReceipt: [
          { required: true, message: "入库单号不能为空", trigger: "blur" }
        ]
      },
      orderrules1: {},
      totalMoney: 0,
      totalDrugAmount: 0,

      itemform: {
        drugName: null
      }, // 子项数据
      itemrules: {
        drugName: [
          { required: true, message: "药材名称不能为空", trigger: "change" }
        ],
        drugAmount: [
          { required: true, message: "入库数量不能为空", trigger: "blur" }
        ],
        /*         drugPurchasePrice: [
                  { required: true, message: "进货价格不能为空", trigger: "blur" }
                ],
                yaocaidj: [
                  { required: true, message: "药材等级不能为空", trigger: "change" }
                ], */
      },
      isClicked: false,
      ztotalMoney: 0, // 总金额
      yaocaidjOptions: [{ // 药材等级
        label: "一级",
        value: 1
      }, {
        label: "二级",
        value: 2
      }, {
        label: "三级",
        value: 3
      }],
      drugCodeList: [], // 入库订单药材code
      drugNameList: [], // 入库订单药材名称
      inType: 1, // 1 正常入库 2 非正常入库
      drugName: null, // 药材名称
      selectionlist: [], // 选中的记录
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容
    };
  },
  created() {
    this.getList();
  },

  methods: {
    hasBatchPermission() {
      return this.hasPermi('dec:inWarehouse:edit') || this.hasPermi('dec:inWarehouse3:edit');
    },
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
    batchShipmentList() {
      if (this.selectionlist.length === 0) {
        this.$modal.msgWarning("请至少选择一条记录");
        return;
      }

      const auditItems = this.selectionlist.filter(item => item.inStatus === '1');
      const confirmItems = this.selectionlist.filter(item => item.inStatus === '2');
      const canAudit = (this.hasPermi('dec:inWarehouse:edit') || this.hasPermi('*:*:*')) && auditItems.length > 0;
      const canConfirm = (this.hasPermi('dec:inWarehouse3:edit') || this.hasPermi('*:*:*')) && confirmItems.length > 0;

      if (!canAudit && !canConfirm) {
        this.$modal.msgError("您没有权限或选中的记录无需处理");
        return;
      }

      const requestData = [];
      if (canAudit) {
        requestData.push(
          ...auditItems.map(({ inStatus, ...rest }) => ({
            ...rest,          // 保留其他字段
            inStatus: '2'     // 强制覆盖为目标状态
          }))
        );
      }

      // 处理待确认记录（2 → 4）
      if (canConfirm) {
        requestData.push(
          ...confirmItems.map(({ inStatus, ...rest }) => ({
            ...rest,          // 保留其他字段
            inStatus: '4'     // 强制覆盖为目标状态
          }))
        );
      }

      const actionMsg = [
        canAudit && `${auditItems.length} 条记录将审核通过`,
        canConfirm && `${confirmItems.length} 条记录将确认通过`
      ].filter(Boolean).join("，");

      this.$modal.confirm(`确认执行以下操作：${actionMsg}？`)
        .then(() => {
          this.loading = true;
          return updateInWarehouseStatusBatch(requestData);
        })
        .then(() => {
          this.$modal.msgSuccess("批量操作成功");
          this.getList();
        })
        .catch(error => {
          if (error !== 'cancel') {
            this.$modal.msgError(`操作失败: ${error.message}`);
          }
        })
        .finally(() => {
          this.loading = false;
        });
    },
    hasPermi(permission) {

      return this.$store.state.user.permissions.includes(permission) || this.$store.state.user.permissions.includes('*:*:*');
    },
    /** 查询入库信息列表 */
    getList() {
      this.loading = true;
      listInWarehouse(this.queryParams).then(response => {
        this.ztotalMoney = 0;
        this.inWarehouseList = response.rows;
        this.total = response.total;
        this.loading = false;
        this.inWarehouseList.forEach(item => {
          this.ztotalMoney += (Number(item.drugAmount) * Number(item.drugPurchasePrice)) * 100 / 100; // 退货总金额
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
        receiptTime: undefined,
        sourceType: undefined,
        warehouseReceipt: undefined,
        warehouseName: undefined,
        drugPlace: undefined,
        drugAmount: undefined,
        drugPurchasePrice: undefined,
        drugCode: undefined,
        drugName: undefined,
        batchNumber: undefined,
        drugSupplier: undefined,
        drugProducer: undefined,
        drugOrigin: undefined,
        delFlag: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        drugInfoId: undefined,
        inventoryId: undefined
      };
      this.orderForm = {
        warehouseName: null,
        receiptTime: null,
        spdOrderItemList: [],
        warehouseReceipt: null
      };
      this.itemform = {
        id: null,
        receiptTime: undefined,
        sourceType: undefined,
        warehouseReceipt: undefined,
        warehouseName: undefined,
        drugPlace: undefined,
        drugAmount: null,
        drugPurchasePrice: undefined,
        drugCode: undefined,
        drugName: undefined,
        batchNumber: undefined,
        drugSupplier: undefined,
        drugProducer: undefined,
        drugOrigin: undefined,
        delFlag: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        drugInfoId: undefined,
        inventoryId: undefined,
        /*         manufactureDate: undefined,
                expiringDate: undefined, */
        remark: undefined,
        warehouseType: undefined,
        inStatus: undefined
      }
      this.resetForm("form");
      this.resetForm("orderForm");
      this.resetForm("orderForms");
      this.resetForm("itemform");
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
      this.ids = selection.map(item => item.id)
      this.drugNames = selection.map(item => item.drugName)
      this.single = selection.length !== 1
      this.multiple = !selection.length
      this.selectionlist = selection;
    },
    /** 新增按钮操作 */
    handleAdd(type) {
      this.reset();
      this.open = true;
      this.title = "添加入库信息";
      this.inType = type;
      this.orderForm.receiptTime = moment().format("YYYY-MM-DD HH:mm:ss");
      // this.itemform.expiringDate = moment().add(1, 'years').format("YYYY-MM-DD");
      this.orderForm.warehouseReceipt = moment().format("YYYYMMDDHHmmss");
      this.totalMoney = 0;
      this.getWarehouse()
      this.resetForm("orderForm");
    },
    getWarehouse() {
      var data = { pageNum: 1, pageSize: 10 }
      listWarehouse(data).then(response => {
        this.orderForm.warehouseName = response.rows[0].warehouseName;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row, b) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      this.totalMoney = 0;
      getInWarehouse(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.totalMoney += (Number(this.form.drugAmount) * Number(this.form.drugPurchasePrice)) * 100 / 100;
        this.opens = true;
        this.flag = b;
      });
    },
    /** 审核提交按钮 */
    submitForm(examine) {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {

            const originalInStatus = this.form.inStatus;


            if (this.form.inType == 2) {
              this.form.inStatus = 4; // 特殊逻辑
            } else {
              this.form.inStatus = examine; // 普通逻辑
            }


            updateInWarehouseStatus(this.form)
              .then(response => {
                this.$modal.msgSuccess("执行成功");
                this.opens = false;
                this.getList(); // 刷新列表
              })
              .catch(error => {

                this.form.inStatus = originalInStatus;

              })
              .finally(() => {
                this.buttonLoading = false;
              });
          } else {
            this.$modal.msgError("操作失败！");
            this.buttonLoading = false;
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
        return delInWarehouse(ids);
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
      this.download('dec/inWarehouse/export', {
        ...this.queryParams
      }, `二级药房入库申请记录_${new Date().getTime()}.xlsx`)
    },
    querySearchRepository(queryString, cb) { // 获取仓库名称
      var data = { pageNum: 1, pageSize: 50, warehouseName: queryString }
      listWarehouse(data).then(response => {
        const newData = response.rows.map((item) => {
          return {
            value: item['warehouseName'],
            id: item['id'],
            warehouseCode: item['warehouseCode'],
            warehouseName: item['warehouseName'],
          }
        })
        cb(newData)
      });
    },
    handleSelectRepository(item) { // 选择仓库名称
      this.orderForm.warehouseName = item.warehouseName;
    },
    querySearchGoods(queryString, cb) {
      var data = { pageNum: 1, pageSize: 50, drugName: queryString, status: "0", warehouseType: "1", warehouseName: this.orderForm.warehouseName }
      listInventory(data).then(response => {
        const newData = response.rows.map((item) => {
          return {
            value: item['drugName'],
            id: item['id'],
            ...item,
          }
        })
        // console.log("chaxun", newData)
        cb(newData)
      });
    },
    handleSelectGoods(item) { // 选择药品
      this.drugName = item.drugName;
      this.itemform.drugName = item.drugName;
      this.itemform.drugCode = item.drugCode;
      this.itemform.drugSpecifications = item.drugSpecifications;
      this.itemform.drugUnit = item.drugUnit;
      this.itemform.drugPurchasePrice = item.drugSechengPrice;
      this.itemform.drugSupplier = item.drugSupplier;
      this.itemform.drugProducer = item.drugProducer;
      this.itemform.drugOrigin = item.drugOrigin;
      this.itemform.drugPlace = item.drugPlace;
      this.itemform.drugType = item.drugType;
      this.itemform.drugInfoId = item.drugInfoId;
      this.totalDrugAmount = item.drugAmount;
      this.itemform.inventoryId = item.id;
      this.itemform.minReplenish = item.minReplenish;
      this.itemform.warehouseType = "2";
      this.itemform.inStatus = this.inType == 2 ? 4 : this.inType;
    },
    validationAmount() {
      if (this.itemform.drugAmount > this.totalDrugAmount && this.inType == 1) {
        this.$modal.msgError("采购数量不能大于库存数量!");
        this.itemform.drugAmount = undefined;
        return
      }
      if (this.itemform.drugUnit == 'g') {
        this.itemform.totalDrugAmount = this.itemform.drugAmount / 1000;
        this.itemform.totalDrugAmount = this.itemform.totalDrugAmount.toFixed(3);
        this.itemform.totalDrugUnit = 'kg'
      } else {
        this.itemform.totalDrugAmount = this.itemform.drugAmount;
        this.itemform.totalDrugUnit = this.itemform.drugUnit
      }
      console.log(this.itemform)
    },
    async addOrder() {
      if (this.inType === 2 && (!this.itemform.remark || this.itemform.remark.trim() === "")) {
        this.$modal.msgError("非正常入库请输入备注!");
        return;
      }

      try {
        // 1. 校验表单
        const valids = await this.$refs["orderForms"].validate();
        const valid = await this.$refs["itemform"].validate();

        if (!valid || !valids) return;

        // 2. 检查药材名称是否匹配
        if (this.itemform.drugName !== this.drugName) {
          this.$modal.msg("药材名称有误，请重新选择!");
          return;
        }

        // 3. 检查入库数量是否合法
        if (this.inType === 1 && (this.itemform.drugAmount > this.totalDrugAmount || this.itemform.drugAmount <= 0)) {
          this.$modal.msg("入库数量输入错误!");
          return;
        }

        // 4. 检查药材是否存在
        if (!this.itemform.drugCode) {
          this.$modal.msg("该药材不存在，请重新选择!");
          return;
        }

        // 5. 检查是否已添加过该药材
        const isDuplicate = this.orderForm.spdOrderItemList.some(
          item => item.drugCode === this.itemform.drugCode || item.drugName === this.itemform.drugName
        );
        if (isDuplicate) {
          this.$modal.msg("该药材已添加，请勿重复添加!");
          return;
        }

        // 6. 查询库存信息（异步）
        const queryData = {
          pageNum: 1,
          pageSize: 50,
          drugCode: this.itemform.drugCode,
          status: "0",
          warehouseType: "2",
          warehouseName: this.orderForm.warehouseName,
          type: "1",
        };

        const response = await listInventory(queryData);

        if (!response.rows || response.rows.length === 0) {
          // console.log(this.orderForm)
          this.itemform.inType = this.inType;
          this.itemform.warehouseName = this.orderForm.warehouseName;
          this.itemform.receiptTime = this.orderForm.receiptTime;
          this.itemform.warehouseReceipt = this.orderForm.warehouseReceipt;
          this.itemform.primaryInventory = this.totalDrugAmount;
          this.itemform.currentDrugAmount = 0;

          if (this.inType === 2) {
            this.itemform.remark = this.itemform.remark == undefined ? '非正常入库' : this.itemform.remark;
          } else {
            this.itemform.remark = this.itemform.remark;
          }
        } else {
          const inventoryData = response.rows[0];
          this.itemform = {
            ...this.itemform,
            // ...inventoryData,
            // id:null,
            inventoryMaximum: inventoryData.inventoryMaximum,
            inventoryMinimal: inventoryData.inventoryMinimal,
            warehouseName: this.orderForm.warehouseName,
            receiptTime: this.orderForm.receiptTime,
            warehouseReceipt: this.orderForm.warehouseReceipt,
            primaryInventory: this.totalDrugAmount,
            drugAmount: this.itemform.drugAmount || 0,
            currentDrugAmount: inventoryData.drugAmount,
            remark: this.inType === 2 ? (this.itemform.remark || "非正常入库") : this.itemform.remark,
          };
        }

        // 7. 更新 itemform 数据

        // this.totalDrugAmount = inventoryData.drugAmount || 0;

        // 8. 添加到订单列表
        this.orderForm.spdOrderItemList.push(this.itemform);

        // 9. 计算总金额
        this.totalMoney = this.orderForm.spdOrderItemList.reduce((sum, item) => {
          return sum + (Number(item.drugAmount) * Number(item.drugPurchasePrice || 0));
        }, 0);
        this.totalMoney = Math.round(this.totalMoney * 100) / 100;

        // 10. 记录药品编码和名称（用于后续校验）
        this.drugCodeList = this.orderForm.spdOrderItemList.map(item => item.drugCode);
        this.drugNameList = this.orderForm.spdOrderItemList.map(item => item.drugName);

        // 11. 重置表单
        this.itemform = {
          id: null,
          receiptTime: undefined,
          sourceType: undefined,
          warehouseReceipt: undefined,
          warehouseName: undefined,
          drugPlace: undefined,
          drugAmount: null,
          drugPurchasePrice: undefined,
          drugCode: undefined,
          drugName: undefined,
          drugType: undefined,
          batchNumber: undefined,
          drugSupplier: undefined,
          drugProducer: undefined,
          drugOrigin: undefined,
          delFlag: undefined,
          createBy: undefined,
          createTime: undefined,
          updateBy: undefined,
          updateTime: undefined,
          drugInfoId: undefined,
          inventoryId: undefined,
          remark: undefined,
          currentDrugAmount: undefined
        };

        this.$nextTick(() => {
          this.resetForm("itemform");
        });
      } catch (error) {
        this.$modal.msgError("操作失败：" + error.message);
      }
    },
    replenishOrder() {
      this.loading = true;
      const queryParams = {
        status: "0",
        warehouseType: "2",
        warehouseName: this.orderForm.warehouseName,
        sxxstatus: "1",
        type: "1",
      };

      listInventory(queryParams)
        .then(response => {
          return this.$refs["orderForms"].validate(valid => {
            if (!valid) return Promise.reject("表单验证失败");

            this.totalMoney = 0;
            this.drugCodeList = [];
            this.drugNameList = [];

            if (response?.rows?.length > 0) {
              const existingDrugs = this.orderForm.spdOrderItemList.map(item =>
                `${item.drugCode}-${item.drugName}`
              );

              response.rows.forEach(inventoryItem => {
                const drugKey = `${inventoryItem.drugCode}-${inventoryItem.drugName}`;
                if (existingDrugs.includes(drugKey)) return;

                // 当前库存
                const currentInventory = parseFloat(inventoryItem.drugAmount || 0);
                // 最小库存
                const inventoryMinimal = parseFloat(inventoryItem.inventoryMinimal || 0);
                // 最低补货单位
                const minReplenish = parseFloat(inventoryItem.minReplenish || 0);
                // 一级库存上限（补货不能超过这个值）
                const primaryInventory = parseFloat(inventoryItem.primaryInventory || 0);

                // 如果当前库存已经 ≥ 最小库存，不补货
                if (currentInventory >= inventoryMinimal) {
                  return;
                }

                // 计算需要补货的量补货到 最小库存
                const neededReplenish = inventoryMinimal - currentInventory;

                //  计算向上取整到 最低补货单位 的倍数
                let replenishAmount;
                if (minReplenish > 0) {
                  // 计算需要补货的量除以最低补货单位的倍数
                  const remainder = neededReplenish % minReplenish;
                  if (remainder === 0) {
                    replenishAmount = neededReplenish; // 刚好是整数倍
                  } else {
                    replenishAmount = neededReplenish + (minReplenish - remainder); // 向上取整
                  }
                } else {
                  // 如果没有设置最低补货单位，则直接补货 要补货的量
                  replenishAmount = neededReplenish;
                }

                //  补货量不能超过一级库存上限
                replenishAmount = Math.min(replenishAmount, primaryInventory);

                //  如果计算出的补货量 ≤ 0，则不补货
                if (replenishAmount <= 0) {
                  return;
                }

                //  创建新订单项
                const newOrderItem = {
                  id: null,
                  receiptTime: this.orderForm.receiptTime,
                  sourceType: undefined,
                  warehouseReceipt: this.orderForm.warehouseReceipt,
                  warehouseName: this.orderForm.warehouseName,
                  drugPlace: inventoryItem.drugPlace || undefined,
                  drugAmount: replenishAmount,
                  drugPurchasePrice: inventoryItem.drugSechengPrice || undefined,
                  drugCode: inventoryItem.drugCode,
                  drugName: inventoryItem.drugName,
                  drugType: inventoryItem.drugType,
                  drugSpecifications: inventoryItem.drugSpecifications,
                  drugUnit: inventoryItem.drugUnit,
                  drugSupplier: inventoryItem.drugSupplier,
                  drugProducer: inventoryItem.drugProducer,
                  drugOrigin: inventoryItem.drugOrigin,
                  delFlag: undefined,
                  createBy: undefined,
                  createTime: undefined,
                  updateBy: undefined,
                  updateTime: undefined,
                  drugInfoId: inventoryItem.drugInfoId,
                  inventoryId: inventoryItem.id,
                  remark: undefined,
                  warehouseType: "2",
                  inStatus: this.inType == 2 ? 4 : this.inType,
                  inType: this.inType,
                  inventoryMaximum: inventoryItem.inventoryMaximum,
                  inventoryMinimal: inventoryItem.inventoryMinimal,
                  currentDrugAmount: inventoryItem.drugAmount,
                  primaryInventory: inventoryItem.primaryInventory,
                };

                this.orderForm.spdOrderItemList.push(newOrderItem);
              });
            }

            // 计算总金额并收集药品信息
            this.totalMoney = this.orderForm.spdOrderItemList.reduce((sum, item) => {
              const itemTotal = Number(item.drugAmount) * Number(item.drugPurchasePrice || 0);
              this.drugCodeList.push(item.drugCode);
              this.drugNameList.push(item.drugName);
              return sum + itemTotal;
            }, 0);

            // 保留两位小数
            this.totalMoney = Math.round(this.totalMoney * 100) / 100;

            setTimeout(() => {
              this.resetForm("itemform");
            }, 100);

            this.loading = false;
            return Promise.resolve();
          });
        })
        .catch(error => {
          console.error("补货操作失败:", error);
          this.loading = false;
          // this.$modal.msgError(error.message || "操作失败");
        });
    },
    handleChange() {
      this.totalMoney = 0;
      this.orderForm.spdOrderItemList.forEach(item => {
        this.totalMoney += (Number(item.drugAmount) * Number(item.drugSellingPrice)) * 100 / 100;
      })
    },
    deleteOrder(index) {
      this.totalMoney = 0;
      this.orderForm.spdOrderItemList.splice(index, 1);
      this.orderForm.spdOrderItemList.forEach(item => {
        this.totalMoney += (Number(item.drugAmount) * Number(item.drugSellingPrice)) * 100 / 100;
      })
    },
    submitOrderForm() { // 提交订单
      let that = this;
      if (this.orderForm.spdOrderItemList.length === 0) {
        this.$modal.msg("请至少添加一条入库信息!");
        return
      }
      this.submits()


      /*       let inventoryList = [];
            listInventory({drugCode: this.drugCodeList.join(',')}).then(response => {
              for (let i = 0; i < response.rows.length; i++) {
                inventoryList.push(response.rows[i].drugName)
              }
              let duplicates = this.drugNameList.filter(value => inventoryList.includes(value));
              let uniqueInArray1 = this.drugNameList.filter(item => !duplicates.includes(item));
              if (uniqueInArray1.length != 0) {
                this.$modal.confirm('药材名称为`' + uniqueInArray1.join(',') + '`未有记录入库，请确认是否继续入库?').then(function() {
                  that.submits()
                }).catch(function() {
                  that.$modal.msg('已取消入库操作!');
                });
              } else {
                this.submits()
              }
            }) */
    },
    submits() {
      this.$refs["orderForms"].validate(valid => {
        if (valid) {
          this.isClicked = true;
          addPharmacyInWarehouse(this.orderForm.spdOrderItemList, this.inType).then(response => {
            this.$modal.msgSuccess("提交成功");
            this.open = false;
            this.getList();
            setTimeout(() => {
              this.isClicked = false;
            }, 3000);
          }).catch(err => {
            setTimeout(() => {
              this.isClicked = false;
            }, 3000);
          });
        }
      })
    },
  }
};
</script>
<style scoped>
.spdGoodsBatchs /deep/ .cell {
  padding: 0 !important;
}

.spanwidth span {
  display: inline-block;
  width: 260px;
}
</style>
