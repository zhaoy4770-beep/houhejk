<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-row class="nowrap">
        <el-form-item label="入库单号" prop="warehouseReceipt">
          <el-input v-model="queryParams.warehouseReceipt" placeholder="请输入入库单号" clearable
            @keyup.enter.native="handleQuery" />
        </el-form-item>
        <el-form-item label="仓库名称" prop="warehouseName">
          <el-input v-model="queryParams.warehouseName" placeholder="请输入仓库名称" clearable
            @keyup.enter.native="handleQuery" />
        </el-form-item>
        <el-form-item label="药材名称" prop="drugName">
          <el-input v-model="queryParams.drugName" placeholder="药材名称" clearable @keyup.enter.native="handleQuery" />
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd"
          v-hasPermi="['dec:inWarehouse:add']">入库添加</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="multiple" @click="handleUpdateList"
          v-hasPermi="['dec:inWarehouse:edit']">批量修改</el-button>
      </el-col>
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
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['dec:inWarehouse:export']">导出</el-button>
      </el-col>
      <el-col :span="1.5" style="position: absolute;right: 100px;top: 5px;">
        药品总价：{{ Number(ztotalMoney.toFixed(2)) }} 元
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="inWarehouseList" @selection-change="handleSelectionChange"
      :cell-style="{ padding: '5px 0' }" border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="单据时间" align="center" prop="receiptTime" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.receiptTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="来源类型" align="center" prop="sourceType" :show-overflow-tooltip="true" /> -->
      <el-table-column label="入库单号" align="center" prop="warehouseReceipt" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="药品名称" align="center" prop="drugName" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="药品规格" align="center" prop="drugSpecifications" :show-overflow-tooltip="true"
        width="120" />
      <el-table-column label="药品单位" align="center" prop="drugUnit" :show-overflow-tooltip="true" width="100" />
      <el-table-column label="药材等级" align="center" prop="yaocaidj" :show-overflow-tooltip="true" width="100" />
      <el-table-column label="药品数量" align="center" prop="drugAmount" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <span>{{ Number(scope.row.drugAmount) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="进货单价" align="center" prop="drugPurchasePrice" :show-overflow-tooltip="true" />
      <el-table-column label="零售单价" align="center" prop="drugSellingPrice" :show-overflow-tooltip="true" />

      <el-table-column label="药品总价" align="center" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <span>{{ Number((Number(scope.row.drugAmount) * Number(scope.row.drugPurchasePrice)).toFixed(2)) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="药品编码" align="center" prop="drugCode" :show-overflow-tooltip="true" />
      <el-table-column label="货位号" align="center" prop="drugPlace" :show-overflow-tooltip="true" />
       <el-table-column label="批号" align="center" prop="batchNumber" :show-overflow-tooltip="true" width="100" />
      <el-table-column label="生产日期" align="center" prop="manufactureDate" :show-overflow-tooltip="true" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.manufactureDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="失效日期" align="center" prop="expiringDate" :show-overflow-tooltip="true" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expiringDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="供货商" align="center" prop="drugSupplier" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="生产厂商" align="center" prop="drugProducer" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="产地" align="center" prop="drugOrigin" :show-overflow-tooltip="true" />
      <el-table-column label="医院" align="center" prop="hospitalCode" :show-overflow-tooltip="true" width="200">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.hospital_dict" :value="scope.row.hospitalCode" />
        </template>
      </el-table-column>
      <el-table-column label="仓库名称" align="center" prop="warehouseName" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="国药准字" align="center" prop="drugStandard" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="随货单号" align="center" prop="followGoodsNo" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="外观" align="center" prop="facade" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="批准文号" align="center" prop="approvalNumber" :show-overflow-tooltip="true" width="150" />
      <!-- <el-table-column label="加成率%" align="center" prop="additionOdds" :show-overflow-tooltip="true"/> -->
      <el-table-column label="验收结论" align="center" prop="acceptanceConclusion" :show-overflow-tooltip="true"
        width="150" />
      <el-table-column label="发票号" align="center" prop="invoiceNumber" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="发票代码" align="center" prop="invoiceCode" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="发票金额" align="center" prop="invoicePrice" :show-overflow-tooltip="true" width="150" />


      <el-table-column label="备注" align="center" prop="remark" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-check" @click="handleUpdate(scope.row, '1')"
            v-hasPermi="['dec:inWarehouse:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleUpdate(scope.row, '2')"
            v-hasPermi="['dec:inWarehouse:edit']">查看</el-button>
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
            placeholder="请选择入库日期" clearable>
          </el-date-picker>
        </el-form-item>
        <el-form-item label="入库单号:" prop="warehouseReceipt">
          <el-input style="width: 220px" v-model="orderForm.warehouseReceipt" placeholder="请输入入库单号" clearable />
        </el-form-item>
      </el-form>
      <el-form ref="itemform" size="small" :model="itemform" :inline="true" :rules="itemrules" label-width="140px">
        <el-form-item label="药材名称:" prop="drugName" class="searchName">
          <el-autocomplete class="inline-input" v-model="itemform.drugName" :fetch-suggestions="querySearchGoods"
            @select="handleSelectGoods" popper-class="hide-popper" placeholder="请输入药材名称" style="width: 220px"
            clearable></el-autocomplete>
        </el-form-item>
        <el-form-item label="生产厂商:" prop="drugProducer">
          <el-select v-model="itemform.drugProducer" placeholder="请选择生产厂商" clearable style="width: 220px" filterable>
            <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="产地:" prop="drugOrigin">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.drugOrigin" clearable
            placeholder="请输入产地" />
        </el-form-item>
        <el-form-item label="入库数量:" prop="drugAmount" style="position: relative;">
          <el-input-number style="width: 220px" :min="0" :precision="2" v-model="itemform.drugAmount"
            @change="validationAmount" placeholder="请输入入库数量" />
          <span v-if="itemform.totalDrugAmount !== undefined" style="
            position: absolute;
            left: 222px; 
            top: 0px;   
            white-space: nowrap;
            font-size: 14px;
            color: #666;
          ">
            {{ itemform.totalDrugAmount }} {{ itemform.totalDrugUnit }}
          </span>
        </el-form-item>
        <el-form-item label="进货单价:" prop="drugPurchasePrice">
          <el-input-number style="width: 220px" :precision="4" v-model="itemform.drugPurchasePrice"
            placeholder="请输入进货价格" />
        </el-form-item>
        <el-form-item label="药材等级:" prop="yaocaidj">
          <el-radio-group v-model="itemform.yaocaidj" style="width: 220px">
            <el-radio v-for="(item, index) in yaocaidjOptions" :key="index" :label="item.label">{{ item.label
              }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="生产日期:" prop="manufactureDate">
          <el-date-picker style="width: 220px" v-model="itemform.manufactureDate" type="date" value-format="yyyy-MM-dd"
            placeholder="请选择生产日期" clearable>
          </el-date-picker>
        </el-form-item>
        <el-form-item label="失效日期:" prop="expiringDate">
          <el-date-picker style="width: 220px" v-model="itemform.expiringDate" type="date" value-format="yyyy-MM-dd"
            placeholder="请选择失效日期" clearable>
          </el-date-picker>
        </el-form-item>

        <el-form-item label="供货商:" prop="drugSupplier">
          <el-select v-model="itemform.drugSupplier" placeholder="请选择供货商" clearable style="width: 220px" filterable>
            <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="所属医院:" prop="hospitalCode">
          <el-select v-model="itemform.hospitalCode" placeholder="请选择所属医院" clearable style="width: 220px" filterable>
            <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>


        <el-form-item label="批    号:" prop="batchNumber">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.batchNumber" clearable
            placeholder="请输入批号" />
        </el-form-item>

        <el-form-item label="备注:" prop="remark">
          <el-input style="width: 220px" type="textarea" :rows="1" v-model="itemform.remark" clearable
            placeholder="请输入备注" />
        </el-form-item>
        <el-form-item label="货位号:" prop="drugPlace">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.drugPlace" clearable
            placeholder="请输入货位号" />
        </el-form-item>

        <el-form-item label="国药准字:" prop="drugStandard">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.drugStandard" clearable
            placeholder="请输入国药准字" />
        </el-form-item>

        <el-form-item label="随货单号:" prop="followGoodsNo">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.followGoodsNo" clearable
            placeholder="请输入随货单号" />
        </el-form-item>
        <el-form-item label="外观:" prop="facade">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.facade" clearable
            placeholder="请输入外观" />
        </el-form-item>
        <el-form-item label="批准文号:" prop="approvalNumber">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.approvalNumber" clearable
            placeholder="请输入批准文号" />
        </el-form-item>
        <!-- <el-form-item label="加成率%:" prop="additionOdds">
          <el-input
            style="width: 220px"
            type="text"
            :rows="1"
            v-model="itemform.additionOdds"
            clearable
            placeholder="请输入加成率/%"
          />
        </el-form-item> -->
        <el-form-item label="验收结论:" prop="acceptanceConclusion">
          <el-input style="width: 220px" type="text" :rows="1" v-model="itemform.acceptanceConclusion" clearable
            placeholder="请输入验收结论" />
        </el-form-item>
        <el-form-item label="发票号:" prop="invoiceNumber">
          <el-input style="width: 180px" type="text" :rows="1" v-model="itemform.invoiceNumber" clearable
            placeholder="请输入发票号" />
        </el-form-item>
        <el-form-item label="发票代码:" prop="invoiceCode">
          <el-input style="width: 180px" type="text" :rows="1" v-model="itemform.invoiceCode" clearable
            placeholder="请输入发票代码" />
        </el-form-item>
        <el-form-item label="发票金额:" prop="invoicePrice">
          <el-input-number style="width: 180px" :min="0" :precision="4" v-model="itemform.invoicePrice"
            placeholder="请输入发票金额" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" size="mini" @click="addOrder">添加</el-button>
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
            <el-input-number style="width: 140px" :min="0" :precision="2" v-model="scope.row.drugAmount" v-else
              @change="handleChange" />
          </template>
        </el-table-column>
        <el-table-column label="进货单价" align="center" prop="drugPurchasePrice" />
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
        <el-form-item label="药材等级：" prop="supplierName">
          <span>{{ form.yaocaidj }}</span>
        </el-form-item>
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
        <el-form-item label="国药准字：" prop="drugStandard">
          <span>{{ form.drugStandard }}</span>
        </el-form-item>
        <el-form-item label="随货单号：" prop="followGoodsNo">
          <span>{{ form.followGoodsNo }}</span>
        </el-form-item>

        <el-form-item label="外观：" prop="facade">
          <span>{{ form.facade }}</span>
        </el-form-item>
        <el-form-item label="批准文号：" prop="approvalNumber">
          <span>{{ form.approvalNumber }}</span>
        </el-form-item>
        <el-form-item label="验收结论：" prop="acceptanceConclusion">
          <span>{{ form.acceptanceConclusion }}</span>
        </el-form-item>
        <el-form-item label="发票号：" prop="invoiceNumber">
          <span>{{ form.invoiceNumber }}</span>
        </el-form-item>
        <el-form-item label="发票代码：" prop="invoiceCode">
          <span>{{ form.invoiceCode }}</span>
        </el-form-item>
        <el-form-item label="发票金额：" prop="invoicePrice">
          <span>{{ form.invoicePrice }} 元</span>
        </el-form-item>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="opens = false">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="入库信息" :visible.sync="opens2" width="750px" append-to-body>
      <el-form ref="form" :model="form" :rules="updateRules" label-width="90px" :inline="true" class="dialogForm">
        <el-form-item label="入库单号" prop="warehouseReceipt">
          <el-input v-model="form.warehouseReceipt" disabled />
        </el-form-item>
        <el-form-item label="药品编码" prop="drugCode">
          <el-input v-model="form.drugCode" disabled />
        </el-form-item>
        <el-form-item label="药品名称" prop="drugName">
          <el-input v-model="form.drugName" disabled />
        </el-form-item>
        <el-form-item label="药品类型" prop="drugType">
          <el-select v-model="form.drugType" clearable :style="{ width: '95%' }" filterable disabled>
            <el-option v-for="dict in dict.type.dec_medicinal_type" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="供货商" prop="drugSupplier">
          <el-select v-model="form.drugSupplier" placeholder="请选择供货商" clearable :style="{ width: '95%' }" filterable
            disabled>
            <el-option v-for="dict in dict.type.dec_supplier" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="生产厂商" prop="drugProducer">
          <el-select v-model="form.drugProducer" placeholder="请选择生产厂商" clearable :style="{ width: '95%' }" filterable
            disabled>
            <el-option v-for="dict in dict.type.dec_manufacturer" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="仓库名称" prop="warehouseName">
          <el-input v-model="form.warehouseName" placeholder="请输入仓库名称" disabled />
        </el-form-item>
        <el-form-item label="所属医院:" prop="hospitalCode">
          <el-select v-model="form.hospitalCode" placeholder="请选择所属医院" clearable style="width: 220px" filterable>
            <el-option v-for="dict in dict.type.hospital_dict" :key="dict.label" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="opens2 = false">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 批量修改所属医院 -->
    <el-dialog title="批量修改入库信息" :visible.sync="inWarehouseOpenList" width="400px" append-to-body>
      <el-form ref="updateForm" :model="updateForm" :rules="updateRules" size="small" :inline="true"
        label-width="120px">

        <el-form-item label="所属医院：" prop="hospitalCode">
          <el-select v-model="updateForm.hospitalCode" placeholder="请选择所属医院" filterable>
            <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>

      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="submitList">确定</el-button>
        <el-button @click="inWarehouseOpenList = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import moment from "moment"; // 日期选择
import { listInWarehouse, getInWarehouse, delInWarehouse, addInWarehouse, updateInWarehouse, updateInWarehouseStatusBatch } from "@/api/decUser/inWarehouse";
import { listWarehouse } from "@/api/decUser/warehouse"; // 获取仓库列表
import { listDrugInfo, getDrugList } from "@/api/decUser/drugInfo"; // 药品列表
import { listInventory } from "@/api/decUser/inventory";

export default {
  dicts: ['dec_medicinal_type', 'dec_supplier', 'dec_manufacturer', 'hospital_dict'],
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
      // 修改医院
      opens2: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        warehouseReceipt: undefined,
        warehouseName: undefined,
        warehouseType: "1",
        inStatus: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        id: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        sourceType: [
          { required: true, message: "来源类型不能为空", trigger: "blur" }
        ],
        warehouseReceipt: [
          { required: true, message: "入库单号不能为空", trigger: "blur" }
        ],
        warehouseName: [
          { required: true, message: "仓库名称不能为空", trigger: "blur" }
        ],
        drugPlace: [
          { required: true, message: "货位号不能为空", trigger: "blur" }
        ],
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
        batchNumber: [
          { required: true, message: "批号不能为空", trigger: "blur" }
        ],
        drugSupplier: [
          { required: true, message: "供货商不能为空", trigger: "blur" }
        ],
        drugProducer: [
          { required: true, message: "生产厂商不能为空", trigger: "blur" }
        ],
        hospitalCode: [
          { required: true, message: "所属医院不能为空", trigger: "blur" }
        ],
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
      updateRules: {
        hospitalCode: [
          { required: true, message: "所属医院不能为空", trigger: "blur" }
        ],
      },
      orderrules1: {},
      totalMoney: 0,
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
        drugPurchasePrice: [
          { required: true, message: "进货价格不能为空", trigger: "blur" }
        ],
        yaocaidj: [
          { required: true, message: "药材等级不能为空", trigger: "change" }
        ],
        hospitalCode: [
          { required: true, message: "所属医院不能为空", trigger: "blur" }
        ],
        // additionOdds: [
        //   { required: true, message: "加成率不能为空", trigger: "blur" }
        // ]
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
      drugName: null, // 药材名称
      dateRange: [], // 单据时间
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容
      selectionlist: [], // 选中的记录
      updateInWarehouseList: [], // 入库列表
      inWarehouseOpenList: false,
      updateForm: {
        hospitalCode: null
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    handleUpdateList() {
      if (this.selectionlist.length === 0) {
        this.$modal.msgWarning("请至少选择一条记录");
        return;
      }
      let ids = '';
      this.selectionlist.forEach(item => {
        ids += item.id + ',';
      });
      this.updateInWarehouseList = [];
      listInWarehouse({ ids: ids }).then(response => {
        this.updateInWarehouseList = response.rows;
      });

      this.inWarehouseOpenList = true;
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
        yaocaidj: '一级',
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
        manufactureDate: undefined,
        expiringDate: undefined,
        remark: undefined,
        warehouseType: undefined,
        inStatus: undefined,
        limitedPrice: undefined,
        hospitalCode: undefined,
        drugStandard: undefined,
        followGoodsNo: undefined,
        facade: undefined,
        approvalNumber: undefined,
        acceptanceConclusion: undefined,
        invoiceNumber: undefined,
        invoiceCode: undefined,
        invoicePrice: undefined,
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
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加入库信息";
      this.orderForm.receiptTime = moment().format("YYYY-MM-DD HH:mm:ss");
      this.itemform.expiringDate = moment().add(1, 'years').format("YYYY-MM-DD");
      // this.orderForm.warehouseReceipt = moment().format("YYYYMMDDHHmmss");
      this.totalMoney = 0;
      this.getWarehouse()
      this.resetForm("orderForm");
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
    getWarehouse() {
      var data = { pageNum: 1, pageSize: 10 }
      listWarehouse(data).then(response => {
        this.orderForm.warehouseName = response.rows[0].warehouseName;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row, type) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      this.totalMoney = 0;
      getInWarehouse(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.totalMoney += (Number(this.form.drugAmount) * Number(this.form.drugPurchasePrice)) * 100 / 100;
        if (type == '2') {
          this.opens = true;
        } else {
          this.opens2 = true;
        }

      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateInWarehouse(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.opens2 = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addInWarehouse(this.form).then(response => {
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
      }, `一级库房入库记录_${new Date().getTime()}.xlsx`)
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
      var data = { pageNum: 1, pageSize: 50, drugName: queryString, status: "0" }
      // listDrugInfo(data).then(response => {
      getDrugList(data).then(response => {
        const newData = response.rows.map((item) => {

          return {
            value: item['drugName'],
            id: item['id'],
            drugName: item['drugName'],
            drugCode: item['drugCode'],
            drugPurchasePrice: item['drugPurchasePrice'],
            drugSupplier: item['drugSupplier'],
            drugProducer: item['drugProducer'],
            drugOrigin: item['drugOrigin'],
            drugUnit: item['drugUnit'],
            drugSpecifications: item['drugSpecifications'],
            drugPlace: item['drugPlace'],
            drugType: item['drugType'],
            limitedPrice: item['limitedPrice'],
            minReplenish: item['minReplenish'],

          }
        })

        cb(newData)
      });
    },
    handleSelectGoods(item) { // 选择药品
      this.drugName = item.drugName;
      this.itemform.drugName = item.drugName;
      this.itemform.drugCode = item.drugCode;
      this.itemform.drugSpecifications = item.drugSpecifications;
      this.itemform.drugUnit = item.drugUnit;
      this.itemform.drugPurchasePrice = item.drugPurchasePrice;
      this.itemform.drugSupplier = item.drugSupplier;
      this.itemform.drugProducer = item.drugProducer;
      this.itemform.drugOrigin = item.drugOrigin;
      this.itemform.drugPlace = item.drugPlace;
      this.itemform.drugType = item.drugType;
      this.itemform.drugInfoId = item.id;
      this.itemform.warehouseType = "1";
      this.itemform.limitedPrice = item.limitedPrice;
      this.itemform.minReplenish = item.minReplenish;

    },
    addOrder() { // 添加列表数据
      this.$refs["orderForms"].validate(valids => {
        this.$refs["itemform"].validate(valid => {
          if (valid && valids) {
            if (this.itemform.drugName != this.drugName) {
              this.$modal.msg("药材名称有误请重新选择!");
              return
            }
            if ((this.itemform.drugAmount <= 0)) {
              this.$modal.msg("入库数量输入错误!");
              return
            }
            if (!this.itemform.drugCode) {
              this.$modal.msg("该药材不存在，请重新选择!");
            } else {
              this.totalMoney = 0;
              this.drugCodeList = [];
              this.drugNameList = [];
              // 将采购数量同步至备用字段
              for (let i = 0; i < this.orderForm.spdOrderItemList.length; i++) {
                if (this.itemform.drugCode == this.orderForm.spdOrderItemList[i].drugCode || this.itemform.drugName == this.orderForm.spdOrderItemList[i].drugName) {
                  this.$modal.msg("该药材已添加，请勿重复添加!");
                  return
                }
              }
              this.itemform.warehouseName = this.orderForm.warehouseName;
              this.itemform.receiptTime = this.orderForm.receiptTime;
              this.itemform.warehouseReceipt = this.orderForm.warehouseReceipt;

              // this.itemform.drugSellingPrice = Math.round(this.itemform.drugPurchasePrice * 125) / 100;

              // if(Number(this.itemform.drugPurchasePrice) > Number(this.itemform.limitedPrice)){
              //   this.$modal.msg("该药材的进货价大于限价，请重新输入!");
              //   return
              // }
              // if(Number(this.itemform.minReplenish) > Number(this.itemform.drugAmount)){
              //   this.$modal.msg("该药材的采购数量小于最小补货数量，请重新输入!");
              //   return
              // }

              this.orderForm.spdOrderItemList.push(this.itemform)
              this.orderForm.spdOrderItemList.forEach(item => {
                this.totalMoney += (Number(item.drugAmount) * Number(item.drugPurchasePrice)) * 100 / 100;
                this.drugCodeList.push(item.drugCode)
                this.drugNameList.push(item.drugName)
              })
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
                yaocaidj: '一级',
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
                manufactureDate: undefined,
                expiringDate: undefined,
                remark: undefined,
                limitedPrice: undefined,
                hospitalCode: undefined,
                drugStandard: undefined,
                followGoodsNo: undefined,
                facade: undefined,
                approvalNumber: undefined,
                acceptanceConclusion: undefined, 
                invoiceNumber: undefined, 
                invoiceCode: undefined, 
                invoicePrice: undefined,
              }
              let that = this;
              setTimeout(function () {
                that.resetForm("itemform");
              }, 100)
            }
          }
        });
      })
    },
    /** 提交批量发货 */
    submitList() {

      let msg = '确认要批量修改选中的记录吗？';
      this.selectionlist.forEach(item => {
        item.hospitalCode = this.updateForm.hospitalCode;
      })


      this.$refs["updateForm"].validate(valid => {
        if (valid) {
          this.$modal.confirm(msg).then(() => {
            this.loading = true;
            return updateInWarehouseStatusBatch(this.selectionlist);
          }).then(response => {
            this.$modal.msgSuccess("批量修改成功");
            this.getList();  // 刷新列表
            this.selectionlist = [];  // 清空选中

          }).catch(error => {
            if (error !== 'cancel') {  // 忽略用户取消的情况

              this.$modal.msgError("批量修改失败: " + (error.message || '未知错误'));
            }
          }).finally(() => {
            this.updateForm.hospitalCode = null;
            this.inWarehouseOpenList = false;
            this.loading = false;
          });
        }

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
      let inventoryList = [];
      listInventory({ drugCode: this.drugCodeList.join(',') }).then(response => {
        for (let i = 0; i < response.rows.length; i++) {
          inventoryList.push(response.rows[i].drugName)
        }
        let duplicates = this.drugNameList.filter(value => inventoryList.includes(value));
        let uniqueInArray1 = this.drugNameList.filter(item => !duplicates.includes(item));
        if (uniqueInArray1.length != 0) {
          this.$modal.confirm('药材名称为`' + uniqueInArray1.join(',') + '`未有记录入库，请确认是否继续入库?').then(function () {
            that.submits()
          }).catch(function () {
            that.$modal.msg('已取消入库操作!');
          });
        } else {
          this.submits()
        }
      })
    },
    submits() {
      console.log(this.orderForm.spdOrderItemList)
      this.$refs["orderForms"].validate(valid => {
        if (valid) {
          this.isClicked = true;
          addInWarehouse(this.orderForm.spdOrderItemList).then(response => {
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
    }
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
