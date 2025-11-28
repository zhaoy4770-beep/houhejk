<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <!-- <el-form-item label="用户id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入用户id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-row class="nowrap">
        <el-form-item label="医院名称" prop="hospitalName">
          <el-input
            v-model="queryParams.hospitalName"
            placeholder="请输入医院名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="患者姓名" prop="patientName">
          <el-input
            v-model="queryParams.patientName"
            placeholder="请输入患者姓名"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input
            v-model="queryParams.prescriptionNo"
            placeholder="请输入处方号"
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
      <el-form-item label="病历号" prop="medicalRecordNo" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.medicalRecordNo"
          placeholder="请输入病历号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="患者年龄	" prop="patientAge" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.patientAge"
          placeholder="请输入患者年龄	"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="患者性别	" prop="patientSex" v-if="gaojiSearch">
        <el-select v-model="queryParams.patientSex" placeholder="请选择患者性别	" clearable>
          <el-option
            v-for="dict in dict.type.sys_user_sex"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="医生名称" prop="doctorName" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.doctorName"
          placeholder="请输入医生名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="科室名称" prop="deptName" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.deptName"
          placeholder="请输入科室名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="副数" prop="pairs" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.pairs"
          placeholder="请输入副数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单编号" prop="orderSn" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.orderSn"
          placeholder="请输入订单编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单总金额" prop="totalAmount" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.totalAmount"
          placeholder="请输入订单总金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="应付金额" prop="payAmount" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.payAmount"
          placeholder="请输入应付金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运费金额" prop="freightAmount" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.freightAmount"
          placeholder="请输入运费金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="物流公司" prop="deliveryCompany" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.deliveryCompany"
          placeholder="请输入物流公司(配送方式)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="物流单号" prop="deliverySn" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.deliverySn"
          placeholder="请输入物流单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="自动确认时间" prop="autoConfirmDay" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.autoConfirmDay"
          placeholder="请输入自动确认时间"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发票抬头" prop="billHeader" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.billHeader"
          placeholder="请输入发票抬头"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收票人电话" prop="billReceiverPhone" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.billReceiverPhone"
          placeholder="请输入收票人电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收票人邮箱" prop="billReceiverEmail" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.billReceiverEmail"
          placeholder="请输入收票人邮箱"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收货人姓名" prop="receiverName" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.receiverName"
          placeholder="请输入收货人姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收货人电话" prop="receiverPhone" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.receiverPhone"
          placeholder="请输入收货人电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收货人邮编" prop="receiverPostCode" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.receiverPostCode"
          placeholder="请输入收货人邮编"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="省份/直辖市" prop="receiverProvince" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.receiverProvince"
          placeholder="请输入省份/直辖市"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="城市" prop="receiverCity" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.receiverCity"
          placeholder="请输入城市"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="区" prop="receiverRegion" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.receiverRegion"
          placeholder="请输入区"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="详细地址" prop="receiverDetailAddress" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.receiverDetailAddress"
          placeholder="请输入详细地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单备注" prop="note" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.note"
          placeholder="请输入订单备注"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否需要真实发货" prop="realDelivery" label-width="128px" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.realDelivery"
          placeholder="请输入是否需要真实发货 1 需要 0不需要"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发货时间" prop="deliveryTime" v-if="gaojiSearch">
        <el-date-picker clearable
          v-model="queryParams.deliveryTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择发货时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="确认收货时间" prop="receiveTime" v-if="gaojiSearch">
        <el-date-picker clearable
          v-model="queryParams.receiveTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择确认收货时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="评价时间 " prop="commentTime" v-if="gaojiSearch">
        <el-date-picker clearable
          v-model="queryParams.commentTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择评价时间 ">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="支付者openid" prop="openid" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.openid"
          placeholder="请输入支付者openid"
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
          v-hasPermi="['dec:decmallorder:add']"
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
          v-hasPermi="['dec:decmallorder:edit']"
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
          v-hasPermi="['dec:decmallorder:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:decmallorder:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="decmallorderList" @selection-change="handleSelectionChange" border :cell-style="{padding:'5px 0'}">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <!-- <el-table-column label="用户id" align="center" prop="userId" /> -->
      <el-table-column label="处方号" align="center" prop="prescriptionNo" width="170" :show-overflow-tooltip="true" />
      <el-table-column label="病历号" align="center" prop="medicalRecordNo" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="医院名称" align="center" prop="hospitalName" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="患者姓名" align="center" prop="patientName" :show-overflow-tooltip="true" />
      <el-table-column label="患者年龄	" align="center" prop="patientAge" :show-overflow-tooltip="true" />
      <el-table-column label="患者性别	" align="center" prop="patientSex">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.patientSex"/>
        </template>
      </el-table-column>
      <el-table-column label="医生名称" align="center" prop="doctorName" :show-overflow-tooltip="true" />
      <el-table-column label="科室名称" align="center" prop="deptName" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="副数" align="center" prop="pairs" :show-overflow-tooltip="true" />
      <el-table-column label="加工类型" align="center" prop="processType" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_process_type" :value="scope.row.processType" />
        </template>
      </el-table-column>
      <el-table-column label="订单编号" align="center" prop="orderSn" width="170" :show-overflow-tooltip="true" />
      <el-table-column label="订单总金额" align="center" prop="totalAmount" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="应付金额" align="center" prop="payAmount" :show-overflow-tooltip="true" />
      <el-table-column label="运费金额" align="center" prop="freightAmount" />
      <el-table-column label="支付方式" align="center" prop="payType" :formatter="payTypeFormat" :show-overflow-tooltip="true"  />
      <el-table-column label="订单来源" align="center" prop="sourceType" :show-overflow-tooltip="true" />
      <el-table-column label="订单状态" align="center" prop="status" :formatter="statusFormat" :show-overflow-tooltip="true" />
      <el-table-column label="订单类型" align="center" prop="orderType" :formatter="orderTypeFormat" :show-overflow-tooltip="true" />
      <el-table-column label="物流公司(配送方式)" align="center" prop="deliveryCompany" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="物流单号" align="center" prop="deliverySn" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="自动确认时间" align="center" prop="autoConfirmDay" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="发票类型" align="center" prop="billType" :formatter="billTypeFormat" :show-overflow-tooltip="true" />
      <el-table-column label="发票抬头" align="center" prop="billHeader" :show-overflow-tooltip="true" />
      <el-table-column label="发票内容" align="center" prop="billContent" :show-overflow-tooltip="true" />
      <el-table-column label="收票人电话" align="center" prop="billReceiverPhone" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="收票人邮箱" align="center" prop="billReceiverEmail" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="收货人姓名" align="center" prop="receiverName" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="收货人电话" align="center" prop="receiverPhone" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="收货人邮编" align="center" prop="receiverPostCode" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="省份/直辖市" align="center" prop="receiverProvince" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="城市" align="center" prop="receiverCity" :show-overflow-tooltip="true" />
      <el-table-column label="区" align="center" prop="receiverRegion" :show-overflow-tooltip="true" />
      <el-table-column label="详细地址" align="center" prop="receiverDetailAddress" width="260" :show-overflow-tooltip="true" />
      <el-table-column label="订单备注" align="center" prop="note" :show-overflow-tooltip="true" width="150">
        <template slot-scope="scope">
          <span v-if="scope.row.note == 'null'"></span>
          <span v-else>{{ scope.row.note }}</span>
        </template>
      </el-table-column>
      <el-table-column label="确认收货状态" align="center" prop="confirmStatus" :formatter="confirmStatusFormat" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="删除状态" align="center" prop="deleteStatus" :formatter="deleteStatusFormat" :show-overflow-tooltip="true" />
      <el-table-column label="是否需要真实发货" align="center" prop="realDelivery" :formatter="realDeliveryFormat" width="160" :show-overflow-tooltip="true" />
      <el-table-column label="发货时间" align="center" prop="deliveryTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="确认收货时间" align="center" prop="receiveTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.receiveTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="评价时间 " align="center" prop="commentTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.commentTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="支付者openid" align="center" prop="openid" width="120" :show-overflow-tooltip="true" />
      <!-- <el-table-column label="预留1" align="center" prop="yuliu1" />
      <el-table-column label="预留2" align="center" prop="yuliu2" />
      <el-table-column label="预留3" align="center" prop="yuliu3" /> -->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:decmallorder:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:decmallorder:remove']"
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

    <!-- 添加或修改配送订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="124px">
        <el-form-item label="用户id" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入用户id" />
        </el-form-item>
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="form.prescriptionNo" placeholder="请输入处方号" />
        </el-form-item>
        <el-form-item label="病历号" prop="medicalRecordNo">
          <el-input v-model="form.medicalRecordNo" placeholder="请输入病历号" />
        </el-form-item>
        <el-form-item label="医院名称" prop="hospitalName">
          <el-input v-model="form.hospitalName" placeholder="请输入医院名称" />
        </el-form-item>
        <el-form-item label="患者姓名" prop="patientName">
          <el-input v-model="form.patientName" placeholder="请输入患者姓名" />
        </el-form-item>
        <el-form-item label="患者年龄	" prop="patientAge">
          <el-input v-model="form.patientAge" placeholder="请输入患者年龄	" />
        </el-form-item>
        <el-form-item label="患者性别	" prop="patientSex">
          <el-select v-model="form.patientSex" placeholder="请选择患者性别	">
            <el-option
              v-for="dict in dict.type.sys_user_sex"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="医生名称" prop="doctorName">
          <el-input v-model="form.doctorName" placeholder="请输入医生名称" />
        </el-form-item>
        <el-form-item label="科室名称" prop="deptName">
          <el-input v-model="form.deptName" placeholder="请输入科室名称" />
        </el-form-item>
        <el-form-item label="副数" prop="pairs">
          <el-input v-model="form.pairs" placeholder="请输入副数" />
        </el-form-item>
        <el-form-item label="订单编号" prop="orderSn">
          <el-input v-model="form.orderSn" placeholder="请输入订单编号" />
        </el-form-item>
        <el-form-item label="订单总金额" prop="totalAmount">
          <el-input-number style="width: 635px" :precision="2" :min="0" v-model="form.totalAmount" placeholder="请输入订单总金额" />
        </el-form-item>
        <el-form-item label="应付金额" prop="payAmount">
          <el-input-number style="width: 635px" :precision="2" :min="0" v-model="form.payAmount" placeholder="请输入应付金额" />
        </el-form-item>
        <el-form-item label="运费金额" prop="freightAmount">
          <el-input-number style="width: 635px" :precision="2" :min="0" v-model="form.freightAmount" placeholder="请输入运费金额" />
        </el-form-item>
        <el-form-item label="物流公司" prop="deliveryCompany">
          <el-input v-model="form.deliveryCompany" placeholder="请输入物流公司(配送方式)" />
        </el-form-item>
        <el-form-item label="物流单号" prop="deliverySn">
          <el-input v-model="form.deliverySn" placeholder="请输入物流单号" />
        </el-form-item>
        <el-form-item label="自动确认时间" prop="autoConfirmDay">
          <el-input v-model="form.autoConfirmDay" placeholder="请输入自动确认时间" />
        </el-form-item>
        <el-form-item label="发票抬头" prop="billHeader">
          <el-input v-model="form.billHeader" placeholder="请输入发票抬头" />
        </el-form-item>
        <el-form-item label="发票内容">
          <editor v-model="form.billContent" :min-height="192"/>
        </el-form-item>
        <el-form-item label="收票人电话" prop="billReceiverPhone">
          <el-input v-model="form.billReceiverPhone" placeholder="请输入收票人电话" />
        </el-form-item>
        <el-form-item label="收票人邮箱" prop="billReceiverEmail">
          <el-input v-model="form.billReceiverEmail" placeholder="请输入收票人邮箱" />
        </el-form-item>
        <el-form-item label="收货人姓名" prop="receiverName">
          <el-input v-model="form.receiverName" placeholder="请输入收货人姓名" />
        </el-form-item>
        <el-form-item label="收货人电话" prop="receiverPhone">
          <el-input v-model="form.receiverPhone" placeholder="请输入收货人电话" />
        </el-form-item>
        <el-form-item label="收货人邮编" prop="receiverPostCode">
          <el-input v-model="form.receiverPostCode" placeholder="请输入收货人邮编" />
        </el-form-item>
        <el-form-item label="省份/直辖市" prop="receiverProvince">
          <el-input v-model="form.receiverProvince" placeholder="请输入省份/直辖市" />
        </el-form-item>
        <el-form-item label="城市" prop="receiverCity">
          <el-input v-model="form.receiverCity" placeholder="请输入城市" />
        </el-form-item>
        <el-form-item label="区" prop="receiverRegion">
          <el-input v-model="form.receiverRegion" placeholder="请输入区" />
        </el-form-item>
        <el-form-item label="详细地址" prop="receiverDetailAddress">
          <el-input v-model="form.receiverDetailAddress" placeholder="请输入详细地址" />
        </el-form-item>
        <el-form-item label="订单备注" prop="note">
          <el-input v-model="form.note" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="是否需要真实发货" prop="realDelivery">
          <el-input v-model="form.realDelivery" placeholder="请输入是否需要真实发货 1 需要 0不需要" />
        </el-form-item>
        <el-form-item label="发货时间" prop="deliveryTime">
          <el-date-picker clearable
            v-model="form.deliveryTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择发货时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="确认收货时间" prop="receiveTime">
          <el-date-picker clearable
            v-model="form.receiveTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择确认收货时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="评价时间 " prop="commentTime">
          <el-date-picker clearable
            v-model="form.commentTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择评价时间 ">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="支付者openid" prop="openid">
          <el-input v-model="form.openid" placeholder="请输入支付者openid" />
        </el-form-item>
        <!-- <el-form-item label="预留1" prop="yuliu1">
          <el-input v-model="form.yuliu1" placeholder="请输入预留1" />
        </el-form-item>
        <el-form-item label="预留2" prop="yuliu2">
          <el-input v-model="form.yuliu2" placeholder="请输入预留2" />
        </el-form-item>
        <el-form-item label="预留3" prop="yuliu3">
          <el-input v-model="form.yuliu3" placeholder="请输入预留3" />
        </el-form-item> -->
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listDecmallorder, getDecmallorder, delDecmallorder, addDecmallorder, updateDecmallorder } from "@/api/dec/decmallorder";

export default {
  name: "Decmallorder",
  dicts: ['sys_user_sex', 'dec_process_type'],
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
      // 配送订单表格数据
      decmallorderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: undefined,
        prescriptionNo: undefined,
        medicalRecordNo: undefined,
        hospitalName: undefined,
        patientName: undefined,
        patientAge: undefined,
        patientSex: undefined,
        doctorName: undefined,
        deptName: undefined,
        pairs: undefined,
        processType: undefined,
        orderSn: undefined,
        totalAmount: undefined,
        payAmount: undefined,
        freightAmount: undefined,
        payType: undefined,
        sourceType: undefined,
        status: undefined,
        orderType: undefined,
        deliveryCompany: undefined,
        deliverySn: undefined,
        autoConfirmDay: undefined,
        billType: undefined,
        billHeader: undefined,
        billContent: undefined,
        billReceiverPhone: undefined,
        billReceiverEmail: undefined,
        receiverName: undefined,
        receiverPhone: undefined,
        receiverPostCode: undefined,
        receiverProvince: undefined,
        receiverCity: undefined,
        receiverRegion: undefined,
        receiverDetailAddress: undefined,
        note: undefined,
        confirmStatus: undefined,
        deleteStatus: undefined,
        realDelivery: undefined,
        deliveryTime: undefined,
        receiveTime: undefined,
        commentTime: undefined,
        openid: undefined,
        yuliu1: undefined,
        yuliu2: undefined,
        yuliu3: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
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
    // 根据数字获取支付方式
    payTypeFormat(row, column) {
      if (row.payType == 0) {
        return '未支付'
      } else if (row.payType == 1) {
        return '支付宝'
      } else if (row.payType == 2) {
        return '微信App支付'
      } else if (row.payType == 3) {
        return '微信小程序支付'
      } else if (row.payType == 4) {
        return '医院支付'
      } else {
        return row.payType
      }
    },
    // 根据数字获取订单状态
    statusFormat(row, column) {
      if (row.status == 0) {
        return '待付款'
      } else if (row.status == 1) {
        return '待发货'
      } else if (row.status == 2) {
        return '已发货'
      } else if (row.status == 3) {
        return '已完成'
      } else if (row.status == 4) {
        return '已关闭/取消'
      } else if (row.status == 5) {
        return '无效订单'
      } else {
        return row.status
      }
    },
    // 根据数字获取订单状态
    orderTypeFormat(row, column) {
      if (row.orderType == 0) {
        return '正常订单'
      } else {
        return row.orderType
      }
    },
    // 根据数字获取发票类型
    billTypeFormat(row, column) {
      if (row.billType == 0) {
        return '不开发票'
      } else if (row.billType == 1) {
        return '电子发票'
      } else if (row.billType == 2) {
        return '纸质发票'
      } else {
        return row.billType
      }
    },
    // 根据数字获取确认收货状态
    confirmStatusFormat(row, column) {
      if (row.confirmStatus == 0) {
        return '未确认'
      } else if (row.confirmStatus == 1) {
        return '已确认'
      } else {
        return row.confirmStatus
      }
    },
    // 根据数字获取删除状态
    deleteStatusFormat(row, column) {
      if (row.deleteStatus == 0) {
        return '未删除'
      } else if (row.deleteStatus == 1) {
        return '已删除'
      } else {
        return row.deleteStatus
      }
    },
    // 根据数字获取是否需要真实发货
    realDeliveryFormat(row, column) {
      if (row.realDelivery == 0) {
        return '不需要'
      } else if (row.realDelivery == 1) {
        return '需要'
      } else {
        return row.realDelivery
      }
    },
    /** 查询配送订单列表 */
    getList() {
      this.loading = true;
      listDecmallorder(this.queryParams).then(response => {
        this.decmallorderList = response.rows;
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
        userId: undefined,
        prescriptionNo: undefined,
        medicalRecordNo: undefined,
        hospitalName: undefined,
        patientName: undefined,
        patientAge: undefined,
        patientSex: undefined,
        doctorName: undefined,
        deptName: undefined,
        pairs: undefined,
        processType: undefined,
        orderSn: undefined,
        createTime: undefined,
        totalAmount: undefined,
        payAmount: undefined,
        freightAmount: undefined,
        payType: undefined,
        sourceType: undefined,
        status: undefined,
        orderType: undefined,
        deliveryCompany: undefined,
        deliverySn: undefined,
        autoConfirmDay: undefined,
        billType: undefined,
        billHeader: undefined,
        billContent: undefined,
        billReceiverPhone: undefined,
        billReceiverEmail: undefined,
        receiverName: undefined,
        receiverPhone: undefined,
        receiverPostCode: undefined,
        receiverProvince: undefined,
        receiverCity: undefined,
        receiverRegion: undefined,
        receiverDetailAddress: undefined,
        note: undefined,
        confirmStatus: undefined,
        deleteStatus: undefined,
        realDelivery: undefined,
        deliveryTime: undefined,
        receiveTime: undefined,
        commentTime: undefined,
        openid: undefined,
        yuliu1: undefined,
        yuliu2: undefined,
        yuliu3: undefined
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
      this.title = "添加配送订单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const id = row.id || this.ids
      getDecmallorder(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "修改配送订单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.id != null) {
            updateDecmallorder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addDecmallorder(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除配送订单编号为"' + ids + '"的数据项？').then(() => {
        this.loading = true;
        return delDecmallorder(ids);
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
      this.download('dec/decmallorder/export', {
        ...this.queryParams
      }, `decmallorder_${new Date().getTime()}.xlsx`)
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