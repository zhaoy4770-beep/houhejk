<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="医院编号" prop="hospitalId">
        <el-input
          v-model="queryParams.hospitalId"
          placeholder="请输入医院编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医院名称" prop="hospital">
        <el-input
          v-model="queryParams.hospital"
          placeholder="请输入医院名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="组织机构代码" prop="organCode">
        <el-input
          v-model="queryParams.organCode"
          placeholder="请输入组织机构代码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="患者索引号" prop="patIndexNo">
        <el-input
          v-model="queryParams.patIndexNo"
          placeholder="请输入患者索引号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="就诊卡号" prop="visitCardNo">
        <el-input
          v-model="queryParams.visitCardNo"
          placeholder="请输入就诊卡号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="门诊号" prop="outhospNo">
        <el-input
          v-model="queryParams.outhospNo"
          placeholder="请输入门诊号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="门诊流水号" prop="outhospSerialNo">
        <el-input
          v-model="queryParams.outhospSerialNo"
          placeholder="请输入门诊流水号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="就诊日期时间" prop="visitDate">
        <el-date-picker clearable
          v-model="queryParams.visitDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择就诊日期时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="住院号" prop="inhospNo">
        <el-input
          v-model="queryParams.inhospNo"
          placeholder="请输入住院号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="住院次数" prop="inhospNum">
        <el-input
          v-model="queryParams.inhospNum"
          placeholder="请输入住院次数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="住院流水号" prop="inhospSerialNo">
        <el-input
          v-model="queryParams.inhospSerialNo"
          placeholder="请输入住院流水号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="入院日期" prop="admitDate">
        <el-date-picker clearable
          v-model="queryParams.admitDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择入院日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="出院日期" prop="dischargeDate">
        <el-date-picker clearable
          v-model="queryParams.dischargeDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择出院日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="患者姓名" prop="patName">
        <el-input
          v-model="queryParams.patName"
          placeholder="请输入患者姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="身份证号码" prop="idNumber">
        <el-input
          v-model="queryParams.idNumber"
          placeholder="请输入身份证号码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="性别代码" prop="sexCode">
        <el-input
          v-model="queryParams.sexCode"
          placeholder="请输入性别代码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="性别名称" prop="sexName">
        <el-input
          v-model="queryParams.sexName"
          placeholder="请输入性别名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出生日期" prop="birthDate">
        <el-date-picker clearable
          v-model="queryParams.birthDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择出生日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="手机号码" prop="mobileNo">
        <el-input
          v-model="queryParams.mobileNo"
          placeholder="请输入手机号码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收费项目代码" prop="chargeItemCode">
        <el-input
          v-model="queryParams.chargeItemCode"
          placeholder="请输入收费项目代码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收费项目名称" prop="chargeItemName">
        <el-input
          v-model="queryParams.chargeItemName"
          placeholder="请输入收费项目名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="缴费金额" prop="totalMoney">
        <el-input
          v-model="queryParams.totalMoney"
          placeholder="请输入缴费金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="缴费时间" prop="chargeDate">
        <el-date-picker clearable
          v-model="queryParams.chargeDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择缴费时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="医嘱开立科室编码" prop="orderOpenDeptCode">
        <el-input
          v-model="queryParams.orderOpenDeptCode"
          placeholder="请输入医嘱开立科室编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱开立科室名称" prop="orderOpenDeptName">
        <el-input
          v-model="queryParams.orderOpenDeptName"
          placeholder="请输入医嘱开立科室名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱开立医生工号" prop="orderOpenDrCode">
        <el-input
          v-model="queryParams.orderOpenDrCode"
          placeholder="请输入医嘱开立医生工号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱开立医生名称" prop="orderOpenDrName">
        <el-input
          v-model="queryParams.orderOpenDrName"
          placeholder="请输入医嘱开立医生名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱开立日期" prop="orderOrderDate">
        <el-date-picker clearable
          v-model="queryParams.orderOrderDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择医嘱开立日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="医嘱使用频次代码" prop="drugUseFrequencyCode">
        <el-input
          v-model="queryParams.drugUseFrequencyCode"
          placeholder="请输入医嘱使用频次代码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱项目单价" prop="drugUnitPrice">
        <el-input
          v-model="queryParams.drugUnitPrice"
          placeholder="请输入医嘱项目单价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱使用频次名称" prop="drugUseFrequencyName">
        <el-input
          v-model="queryParams.drugUseFrequencyName"
          placeholder="请输入医嘱使用频次名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱项目开立数量" prop="drugAmount">
        <el-input
          v-model="queryParams.drugAmount"
          placeholder="请输入医嘱项目开立数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="患者标记(门诊/在院)" prop="patFlag">
        <el-input
          v-model="queryParams.patFlag"
          placeholder="请输入患者标记(门诊/在院)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="患者地址" prop="patAddress">
        <el-input
          v-model="queryParams.patAddress"
          placeholder="请输入患者地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="诊断代码" prop="diagCode">
        <el-input
          v-model="queryParams.diagCode"
          placeholder="请输入诊断代码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="诊断名称" prop="diagName">
        <el-input
          v-model="queryParams.diagName"
          placeholder="请输入诊断名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱备注" prop="note">
        <el-input
          v-model="queryParams.note"
          placeholder="请输入医嘱备注"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="医嘱号" prop="orderNo">
        <el-input
          v-model="queryParams.orderNo"
          placeholder="请输入医嘱号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="退费标志(0为退费 1:已退费)" prop="isRefund">
        <el-input
          v-model="queryParams.isRefund"
          placeholder="请输入退费标志(0为退费 1:已退费)"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="退费时间" prop="refundTime">
        <el-date-picker clearable
          v-model="queryParams.refundTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择退费时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="病区" prop="wardName">
        <el-input
          v-model="queryParams.wardName"
          placeholder="请输入病区"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="床号" prop="bedNo">
        <el-input
          v-model="queryParams.bedNo"
          placeholder="请输入床号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="添加时间" prop="newtime">
        <el-date-picker clearable
          v-model="queryParams.newtime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择添加时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="年龄" prop="age">
        <el-input
          v-model="queryParams.age"
          placeholder="请输入年龄"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开单id" prop="kaidanid">
        <el-input
          v-model="queryParams.kaidanid"
          placeholder="请输入开单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="复诊标记" prop="fuzhenbj">
        <el-input
          v-model="queryParams.fuzhenbj"
          placeholder="请输入复诊标记"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="退费标记" prop="tuifeibj">
        <el-input
          v-model="queryParams.tuifeibj"
          placeholder="请输入退费标记"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开单标记" prop="kaidanbj">
        <el-input
          v-model="queryParams.kaidanbj"
          placeholder="请输入开单标记"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="宣讲状态" prop="ztbj">
        <el-input
          v-model="queryParams.ztbj"
          placeholder="请输入宣讲状态"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="预留字段1" prop="yuliu1">
        <el-input
          v-model="queryParams.yuliu1"
          placeholder="请输入预留字段1"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户ID" prop="yuliu2">
        <el-input
          v-model="queryParams.yuliu2"
          placeholder="请输入用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否登录APP标识" prop="yuliu3">
        <el-input
          v-model="queryParams.yuliu3"
          placeholder="请输入是否登录APP标识"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="IDID" prop="idid">
        <el-input
          v-model="queryParams.idid"
          placeholder="请输入IDID"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
          v-hasPermi="['people:billadd:add']"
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
          v-hasPermi="['people:billadd:edit']"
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
          v-hasPermi="['people:billadd:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['people:billadd:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="billaddList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="序号" align="center" prop="id" />
      <el-table-column label="更新状态" align="center" prop="status" />
      <el-table-column label="医院编号" align="center" prop="hospitalId" />
      <el-table-column label="医院名称" align="center" prop="hospital" />
      <el-table-column label="组织机构代码" align="center" prop="organCode" />
      <el-table-column label="患者索引号" align="center" prop="patIndexNo" />
      <el-table-column label="就诊卡号" align="center" prop="visitCardNo" />
      <el-table-column label="门诊号" align="center" prop="outhospNo" />
      <el-table-column label="门诊流水号" align="center" prop="outhospSerialNo" />
      <el-table-column label="就诊日期时间" align="center" prop="visitDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.visitDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="住院号" align="center" prop="inhospNo" />
      <el-table-column label="住院次数" align="center" prop="inhospNum" />
      <el-table-column label="住院流水号" align="center" prop="inhospSerialNo" />
      <el-table-column label="入院日期" align="center" prop="admitDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.admitDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="出院日期" align="center" prop="dischargeDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.dischargeDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="患者姓名" align="center" prop="patName" />
      <el-table-column label="身份证号码" align="center" prop="idNumber" />
      <el-table-column label="性别代码" align="center" prop="sexCode" />
      <el-table-column label="性别名称" align="center" prop="sexName" />
      <el-table-column label="出生日期" align="center" prop="birthDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.birthDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="手机号码" align="center" prop="mobileNo" />
      <el-table-column label="收费项目代码" align="center" prop="chargeItemCode" />
      <el-table-column label="收费项目名称" align="center" prop="chargeItemName" />
      <el-table-column label="缴费金额" align="center" prop="totalMoney" />
      <el-table-column label="缴费时间" align="center" prop="chargeDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.chargeDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="医嘱开立科室编码" align="center" prop="orderOpenDeptCode" />
      <el-table-column label="医嘱开立科室名称" align="center" prop="orderOpenDeptName" />
      <el-table-column label="医嘱开立医生工号" align="center" prop="orderOpenDrCode" />
      <el-table-column label="医嘱开立医生名称" align="center" prop="orderOpenDrName" />
      <el-table-column label="医嘱开立日期" align="center" prop="orderOrderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderOrderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="医嘱使用频次代码" align="center" prop="drugUseFrequencyCode" />
      <el-table-column label="医嘱项目单价" align="center" prop="drugUnitPrice" />
      <el-table-column label="医嘱使用频次名称" align="center" prop="drugUseFrequencyName" />
      <el-table-column label="医嘱项目开立数量" align="center" prop="drugAmount" />
      <el-table-column label="患者标记(门诊/在院)" align="center" prop="patFlag" />
      <el-table-column label="患者地址" align="center" prop="patAddress" />
      <el-table-column label="诊断代码" align="center" prop="diagCode" />
      <el-table-column label="诊断名称" align="center" prop="diagName" />
      <el-table-column label="医嘱备注" align="center" prop="note" />
      <el-table-column label="医嘱号" align="center" prop="orderNo" />
      <el-table-column label="退费标志(0为退费 1:已退费)" align="center" prop="isRefund" />
      <el-table-column label="退费时间" align="center" prop="refundTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.refundTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="病区" align="center" prop="wardName" />
      <el-table-column label="床号" align="center" prop="bedNo" />
      <el-table-column label="添加时间" align="center" prop="newtime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.newtime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="年龄" align="center" prop="age" />
      <el-table-column label="开单id" align="center" prop="kaidanid" />
      <el-table-column label="复诊标记" align="center" prop="fuzhenbj" />
      <el-table-column label="退费标记" align="center" prop="tuifeibj" />
      <el-table-column label="开单标记" align="center" prop="kaidanbj" />
      <el-table-column label="宣讲状态" align="center" prop="ztbj" />
      <el-table-column label="预留字段1" align="center" prop="yuliu1" />
      <el-table-column label="用户ID" align="center" prop="yuliu2" />
      <el-table-column label="是否登录APP标识" align="center" prop="yuliu3" />
      <el-table-column label="IDID" align="center" prop="idid" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['people:billadd:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['people:billadd:remove']"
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

    <!-- 添加或修改开单记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="医院编号" prop="hospitalId">
          <el-input v-model="form.hospitalId" placeholder="请输入医院编号" />
        </el-form-item>
        <el-form-item label="医院名称" prop="hospital">
          <el-input v-model="form.hospital" placeholder="请输入医院名称" />
        </el-form-item>
        <el-form-item label="组织机构代码" prop="organCode">
          <el-input v-model="form.organCode" placeholder="请输入组织机构代码" />
        </el-form-item>
        <el-form-item label="患者索引号" prop="patIndexNo">
          <el-input v-model="form.patIndexNo" placeholder="请输入患者索引号" />
        </el-form-item>
        <el-form-item label="就诊卡号" prop="visitCardNo">
          <el-input v-model="form.visitCardNo" placeholder="请输入就诊卡号" />
        </el-form-item>
        <el-form-item label="门诊号" prop="outhospNo">
          <el-input v-model="form.outhospNo" placeholder="请输入门诊号" />
        </el-form-item>
        <el-form-item label="门诊流水号" prop="outhospSerialNo">
          <el-input v-model="form.outhospSerialNo" placeholder="请输入门诊流水号" />
        </el-form-item>
        <el-form-item label="就诊日期时间" prop="visitDate">
          <el-date-picker clearable
            v-model="form.visitDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择就诊日期时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="住院号" prop="inhospNo">
          <el-input v-model="form.inhospNo" placeholder="请输入住院号" />
        </el-form-item>
        <el-form-item label="住院次数" prop="inhospNum">
          <el-input v-model="form.inhospNum" placeholder="请输入住院次数" />
        </el-form-item>
        <el-form-item label="住院流水号" prop="inhospSerialNo">
          <el-input v-model="form.inhospSerialNo" placeholder="请输入住院流水号" />
        </el-form-item>
        <el-form-item label="入院日期" prop="admitDate">
          <el-date-picker clearable
            v-model="form.admitDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择入院日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="出院日期" prop="dischargeDate">
          <el-date-picker clearable
            v-model="form.dischargeDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择出院日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="患者姓名" prop="patName">
          <el-input v-model="form.patName" placeholder="请输入患者姓名" />
        </el-form-item>
        <el-form-item label="身份证号码" prop="idNumber">
          <el-input v-model="form.idNumber" placeholder="请输入身份证号码" />
        </el-form-item>
        <el-form-item label="性别代码" prop="sexCode">
          <el-input v-model="form.sexCode" placeholder="请输入性别代码" />
        </el-form-item>
        <el-form-item label="性别名称" prop="sexName">
          <el-input v-model="form.sexName" placeholder="请输入性别名称" />
        </el-form-item>
        <el-form-item label="出生日期" prop="birthDate">
          <el-date-picker clearable
            v-model="form.birthDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择出生日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="手机号码" prop="mobileNo">
          <el-input v-model="form.mobileNo" placeholder="请输入手机号码" />
        </el-form-item>
        <el-form-item label="收费项目代码" prop="chargeItemCode">
          <el-input v-model="form.chargeItemCode" placeholder="请输入收费项目代码" />
        </el-form-item>
        <el-form-item label="收费项目名称" prop="chargeItemName">
          <el-input v-model="form.chargeItemName" placeholder="请输入收费项目名称" />
        </el-form-item>
        <el-form-item label="缴费金额" prop="totalMoney">
          <el-input v-model="form.totalMoney" placeholder="请输入缴费金额" />
        </el-form-item>
        <el-form-item label="缴费时间" prop="chargeDate">
          <el-date-picker clearable
            v-model="form.chargeDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择缴费时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="医嘱开立科室编码" prop="orderOpenDeptCode">
          <el-input v-model="form.orderOpenDeptCode" placeholder="请输入医嘱开立科室编码" />
        </el-form-item>
        <el-form-item label="医嘱开立科室名称" prop="orderOpenDeptName">
          <el-input v-model="form.orderOpenDeptName" placeholder="请输入医嘱开立科室名称" />
        </el-form-item>
        <el-form-item label="医嘱开立医生工号" prop="orderOpenDrCode">
          <el-input v-model="form.orderOpenDrCode" placeholder="请输入医嘱开立医生工号" />
        </el-form-item>
        <el-form-item label="医嘱开立医生名称" prop="orderOpenDrName">
          <el-input v-model="form.orderOpenDrName" placeholder="请输入医嘱开立医生名称" />
        </el-form-item>
        <el-form-item label="医嘱开立日期" prop="orderOrderDate">
          <el-date-picker clearable
            v-model="form.orderOrderDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择医嘱开立日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="医嘱使用频次代码" prop="drugUseFrequencyCode">
          <el-input v-model="form.drugUseFrequencyCode" placeholder="请输入医嘱使用频次代码" />
        </el-form-item>
        <el-form-item label="医嘱项目单价" prop="drugUnitPrice">
          <el-input v-model="form.drugUnitPrice" placeholder="请输入医嘱项目单价" />
        </el-form-item>
        <el-form-item label="医嘱使用频次名称" prop="drugUseFrequencyName">
          <el-input v-model="form.drugUseFrequencyName" placeholder="请输入医嘱使用频次名称" />
        </el-form-item>
        <el-form-item label="医嘱项目开立数量" prop="drugAmount">
          <el-input v-model="form.drugAmount" placeholder="请输入医嘱项目开立数量" />
        </el-form-item>
        <el-form-item label="患者标记(门诊/在院)" prop="patFlag">
          <el-input v-model="form.patFlag" placeholder="请输入患者标记(门诊/在院)" />
        </el-form-item>
        <el-form-item label="患者地址" prop="patAddress">
          <el-input v-model="form.patAddress" placeholder="请输入患者地址" />
        </el-form-item>
        <el-form-item label="诊断代码" prop="diagCode">
          <el-input v-model="form.diagCode" placeholder="请输入诊断代码" />
        </el-form-item>
        <el-form-item label="诊断名称" prop="diagName">
          <el-input v-model="form.diagName" placeholder="请输入诊断名称" />
        </el-form-item>
        <el-form-item label="医嘱备注" prop="note">
          <el-input v-model="form.note" placeholder="请输入医嘱备注" />
        </el-form-item>
        <el-form-item label="医嘱号" prop="orderNo">
          <el-input v-model="form.orderNo" placeholder="请输入医嘱号" />
        </el-form-item>
        <el-form-item label="退费标志(0为退费 1:已退费)" prop="isRefund">
          <el-input v-model="form.isRefund" placeholder="请输入退费标志(0为退费 1:已退费)" />
        </el-form-item>
        <el-form-item label="退费时间" prop="refundTime">
          <el-date-picker clearable
            v-model="form.refundTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择退费时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="病区" prop="wardName">
          <el-input v-model="form.wardName" placeholder="请输入病区" />
        </el-form-item>
        <el-form-item label="床号" prop="bedNo">
          <el-input v-model="form.bedNo" placeholder="请输入床号" />
        </el-form-item>
        <el-form-item label="添加时间" prop="newtime">
          <el-date-picker clearable
            v-model="form.newtime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择添加时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input v-model="form.age" placeholder="请输入年龄" />
        </el-form-item>
        <el-form-item label="开单id" prop="kaidanid">
          <el-input v-model="form.kaidanid" placeholder="请输入开单id" />
        </el-form-item>
        <el-form-item label="复诊标记" prop="fuzhenbj">
          <el-input v-model="form.fuzhenbj" placeholder="请输入复诊标记" />
        </el-form-item>
        <el-form-item label="退费标记" prop="tuifeibj">
          <el-input v-model="form.tuifeibj" placeholder="请输入退费标记" />
        </el-form-item>
        <el-form-item label="开单标记" prop="kaidanbj">
          <el-input v-model="form.kaidanbj" placeholder="请输入开单标记" />
        </el-form-item>
        <el-form-item label="宣讲状态" prop="ztbj">
          <el-input v-model="form.ztbj" placeholder="请输入宣讲状态" />
        </el-form-item>
        <el-form-item label="预留字段1" prop="yuliu1">
          <el-input v-model="form.yuliu1" placeholder="请输入预留字段1" />
        </el-form-item>
        <el-form-item label="用户ID" prop="yuliu2">
          <el-input v-model="form.yuliu2" placeholder="请输入用户ID" />
        </el-form-item>
        <el-form-item label="是否登录APP标识" prop="yuliu3">
          <el-input v-model="form.yuliu3" placeholder="请输入是否登录APP标识" />
        </el-form-item>
        <el-form-item label="IDID" prop="idid">
          <el-input v-model="form.idid" placeholder="请输入IDID" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listBilladd, getBilladd, delBilladd, addBilladd, updateBilladd } from "@/api/people/billadd";

export default {
  name: "Billadd",
  data() {
    return {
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
      // 开单记录表格数据
      billaddList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        status: null,
        hospitalId: null,
        hospital: null,
        organCode: null,
        patIndexNo: null,
        visitCardNo: null,
        outhospNo: null,
        outhospSerialNo: null,
        visitDate: null,
        inhospNo: null,
        inhospNum: null,
        inhospSerialNo: null,
        admitDate: null,
        dischargeDate: null,
        patName: null,
        idNumber: null,
        sexCode: null,
        sexName: null,
        birthDate: null,
        mobileNo: null,
        chargeItemCode: null,
        chargeItemName: null,
        totalMoney: null,
        chargeDate: null,
        orderOpenDeptCode: null,
        orderOpenDeptName: null,
        orderOpenDrCode: null,
        orderOpenDrName: null,
        orderOrderDate: null,
        drugUseFrequencyCode: null,
        drugUnitPrice: null,
        drugUseFrequencyName: null,
        drugAmount: null,
        patFlag: null,
        patAddress: null,
        diagCode: null,
        diagName: null,
        note: null,
        orderNo: null,
        isRefund: null,
        refundTime: null,
        wardName: null,
        bedNo: null,
        newtime: null,
        age: null,
        kaidanid: null,
        fuzhenbj: null,
        tuifeibj: null,
        kaidanbj: null,
        ztbj: null,
        yuliu1: null,
        yuliu2: null,
        yuliu3: null,
        idid: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        hospitalId: [
          { required: true, message: "医院编号不能为空", trigger: "blur" }
        ],
        hospital: [
          { required: true, message: "医院名称不能为空", trigger: "blur" }
        ],
        visitDate: [
          { required: true, message: "就诊日期时间不能为空", trigger: "blur" }
        ],
        inhospNo: [
          { required: true, message: "住院号不能为空", trigger: "blur" }
        ],
        admitDate: [
          { required: true, message: "入院日期不能为空", trigger: "blur" }
        ],
        dischargeDate: [
          { required: true, message: "出院日期不能为空", trigger: "blur" }
        ],
        patName: [
          { required: true, message: "患者姓名不能为空", trigger: "blur" }
        ],
        idNumber: [
          { required: true, message: "身份证号码不能为空", trigger: "blur" }
        ],
        sexName: [
          { required: true, message: "性别名称不能为空", trigger: "blur" }
        ],
        mobileNo: [
          { required: true, message: "手机号码不能为空", trigger: "blur" }
        ],
        chargeItemName: [
          { required: true, message: "收费项目名称不能为空", trigger: "blur" }
        ],
        totalMoney: [
          { required: true, message: "缴费金额不能为空", trigger: "blur" }
        ],
        chargeDate: [
          { required: true, message: "缴费时间不能为空", trigger: "blur" }
        ],
        orderOpenDeptName: [
          { required: true, message: "医嘱开立科室名称不能为空", trigger: "blur" }
        ],
        orderOpenDrName: [
          { required: true, message: "医嘱开立医生名称不能为空", trigger: "blur" }
        ],
        orderOrderDate: [
          { required: true, message: "医嘱开立日期不能为空", trigger: "blur" }
        ],
        diagName: [
          { required: true, message: "诊断名称不能为空", trigger: "blur" }
        ],
        age: [
          { required: true, message: "年龄不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询开单记录列表 */
    getList() {
      this.loading = true;
      listBilladd(this.queryParams).then(response => {
        this.billaddList = response.rows;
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
        status: "0",
        hospitalId: null,
        hospital: null,
        organCode: null,
        patIndexNo: null,
        visitCardNo: null,
        outhospNo: null,
        outhospSerialNo: null,
        visitDate: null,
        inhospNo: null,
        inhospNum: null,
        inhospSerialNo: null,
        admitDate: null,
        dischargeDate: null,
        patName: null,
        idNumber: null,
        sexCode: null,
        sexName: null,
        birthDate: null,
        mobileNo: null,
        chargeItemCode: null,
        chargeItemName: null,
        totalMoney: null,
        chargeDate: null,
        orderOpenDeptCode: null,
        orderOpenDeptName: null,
        orderOpenDrCode: null,
        orderOpenDrName: null,
        orderOrderDate: null,
        drugUseFrequencyCode: null,
        drugUnitPrice: null,
        drugUseFrequencyName: null,
        drugAmount: null,
        patFlag: null,
        patAddress: null,
        diagCode: null,
        diagName: null,
        note: null,
        orderNo: null,
        isRefund: null,
        refundTime: null,
        wardName: null,
        bedNo: null,
        newtime: null,
        age: null,
        kaidanid: null,
        fuzhenbj: null,
        tuifeibj: null,
        kaidanbj: null,
        ztbj: null,
        yuliu1: null,
        yuliu2: null,
        yuliu3: null,
        idid: null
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
      this.title = "添加开单记录";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getBilladd(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改开单记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateBilladd(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addBilladd(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除开单记录编号为"' + ids + '"的数据项？').then(function() {
        return delBilladd(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('people/billadd/export', {
        ...this.queryParams
      }, `billadd_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
