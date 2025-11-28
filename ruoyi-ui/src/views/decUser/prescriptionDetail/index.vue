<template>
  <div class="app-container">
    <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
      <el-tab-pane label="待审核" name="first"></el-tab-pane>
      <el-tab-pane label="已审核" name="second"></el-tab-pane>
      <el-tab-pane label="HIS退费" name="third"></el-tab-pane>
      <el-tab-pane label="药房退药" name="fourth"></el-tab-pane>
      <el-tab-pane label="全部处方" name="fifth"></el-tab-pane>
    </el-tabs>

    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-row class="nowrap">
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="queryParams.prescriptionNo" placeholder="请输入处方号" clearable
            @keyup.enter.native="handleQuery" />
        </el-form-item>
        <!-- <el-form-item label="医院名称" prop="hospitalName">
        <el-input
          v-model="queryParams.hospitalName"
          placeholder="请输入医院名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
        <el-form-item label="医院名称" prop="hospitalName">
          <el-select v-model="queryParams.hospitalName" placeholder="请选择医院名称" clearable filterable style="width: 140px;"
            @change="handleQuery">
            <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="患者姓名" prop="patientName">
          <el-input v-model="queryParams.patientName" placeholder="请输入患者姓名" clearable @keyup.enter.native="handleQuery"
            style="width: 140px;" />
        </el-form-item>
        <el-form-item label="处方类型" prop="prescriptionType" v-if="this.activeName != 'fifth'">
          <el-select v-model="queryParams.prescriptionType" placeholder="请选择处方类型" clearable filterable
            style="width: 140px;" @change="handleQuery">
            <el-option v-for="dict in dict.type.dec_prescription_type" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="处方状态" prop="prescriptionStatus" v-if="this.activeName == 'fifth'">
          <el-select v-model="queryParams.prescriptionStatus" placeholder="请选择处方类型" clearable filterable
            style="width: 140px;" @change="handleQuery">
            <el-option key="1" label="正常" value="1"></el-option>
            <el-option key="2" label="作废" value="2"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item v-if="this.activeName == 'second'" label="处理时间">
          <el-date-picker v-model="dateRange2" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss" type="daterange"
            range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
            :default-time="['00:00:00', '23:59:59']"></el-date-picker>
        </el-form-item>

        <el-form-item v-else label="开方时间">
          <el-date-picker v-model="dateRange" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss" type="daterange"
            range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
            :default-time="['00:00:00', '23:59:59']"></el-date-picker>
        </el-form-item>
        <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
        <el-form-item class="flex">
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-row>
      <el-form-item label="医生名称" prop="doctorName" v-if="gaojiSearch">
        <el-input v-model="queryParams.doctorName" placeholder="请输入医生名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="处方类型" prop="prescriptionType" v-if="this.activeName == 'fifth' && gaojiSearch">
        <el-select v-model="queryParams.prescriptionType" placeholder="请选择处方类型" clearable filterable
          style="width: 140px;" @change="handleQuery">
          <el-option v-for="dict in dict.type.dec_prescription_type" :key="dict.value" :label="dict.label"
            :value="dict.value"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="是否代煎" prop="isdaijian" v-if="gaojiSearch">
        <el-select v-model="queryParams.isdaijian" placeholder="请选择是否代煎" clearable filterable style="width: 140px;"
          @change="handleQuery">
          <el-option v-for="dict in dict.type.dec_isdaijian" :key="dict.value" :label="dict.label"
            :value="dict.value"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item v-if="this.activeName == 'fifth' && gaojiSearch" label="处理时间">
        <el-date-picker v-model="dateRange2" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss" type="daterange"
          range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
          :default-time="['00:00:00', '23:59:59']"></el-date-picker>
      </el-form-item>
      <el-form-item v-if="this.activeName == 'second' && gaojiSearch" label="开方时间">
        <el-date-picker v-model="dateRange" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss" type="daterange"
          range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
          :default-time="['00:00:00', '23:59:59']"></el-date-picker>
      </el-form-item>

      <el-form-item label="科室" prop="deptName" v-if="gaojiSearch">
        <el-input v-model="queryParams.deptName" placeholder="请输入科室名称" clearable @keyup.enter.native="handleQuery" />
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
          v-hasPermi="['dec:prescriptionDetail:add']"
        >新增</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-s-check" size="mini" :disabled="single" @click="handleUpdate"
          v-hasPermi="['dec:prescriptionDetail:edit']">审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['dec:prescriptionDetail:export']">导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-s-check" size="mini" @click="openlist = true"
          :disabled="multiple">打印</el-button>
      </el-col>
      <el-col :span="1.5" style="position: absolute;right: 100px;top: 5px;">
        代煎费用：{{ Number(djtotalAmount.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        调剂费用：{{ Number(tjtotalAmount.toFixed(2)) }} 元
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        处方付数：{{ Number(totalSum) }}
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        代煎付数：{{ Number(djtotalSum) }}
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        不代煎付数：{{ Number(bdjtotalSum) }}
        <strong style="margin: 0 10px;color: #1890ff;font-weight: 10000;">|</strong>
        处方总金额：{{ Number(totalAmount.toFixed(2)) }} 元
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="prescriptionDetailList" @selection-change="handleSelectionChange"
      :cell-style="cellStayleBody" border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <!--      <el-table-column label="病历号" align="center" prop="medicalRecordNo" :show-overflow-tooltip="true" />-->

      <el-table-column v-if="activeName == 'second'" label="处理时间" align="center" prop="updateTime"
        :show-overflow-tooltip="true" width="180" />
      <el-table-column v-else label="开方时间" align="center" prop="prescriptionTime" width="155"
        :show-overflow-tooltip="true" />
      <el-table-column label="医院名称" align="center" prop="hospitalName" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="科室名称" align="center" prop="deptName" :show-overflow-tooltip="true" width="120" />
      <el-table-column label="患者姓名" align="center" prop="patientName" :show-overflow-tooltip="true" />
      <el-table-column label="患者性别" align="center" prop="patientSex" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.patientSex" />
        </template>
      </el-table-column>
      <el-table-column label="患者年龄" align="center" prop="patientAge" :show-overflow-tooltip="true" />
      <el-table-column label="手机号码" align="center" prop="patientPhone" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" width="180" :show-overflow-tooltip="true" />
      <!--      <el-table-column label="手机号码" align="center" prop="patientPhone" :show-overflow-tooltip="true" width="110"/>-->
      <!--      <el-table-column label="身份证号" align="center" prop="patientCardId" :show-overflow-tooltip="true" width="150" />-->
      <el-table-column label="医生名称" align="center" prop="doctorName" :show-overflow-tooltip="true" />
      <el-table-column label="是否代煎" align="center" prop="isdaijian" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_isdaijian" :value="scope.row.isdaijian" />
        </template>
      </el-table-column>
      <el-table-column label="中医诊断" align="center" prop="diagName" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="处方金额" align="center" prop="totalAmount" width="120" :show-overflow-tooltip="true" />
      <!--      <el-table-column label="用法说明" align="center" prop="usemethod" :show-overflow-tooltip="true" width="150" />-->
      <!--      <el-table-column label="副数" align="center" prop="pairs" :show-overflow-tooltip="true" />-->
      <!--      <el-table-column label="次数" align="center" prop="frequency" :show-overflow-tooltip="true" />-->
      <!--      <el-table-column label="加工类型" align="center" prop="processType" :show-overflow-tooltip="true" />-->
      <!--      <el-table-column label="煎药方案" align="center" prop="decoctionPlan" :show-overflow-tooltip="true" />-->
      <!--      <el-table-column label="服用方式" align="center" prop="takeMode" :show-overflow-tooltip="true" />-->
      <!--      <el-table-column label="每次用量" align="center" prop="usequantity" :show-overflow-tooltip="true" />-->
      <!--      <el-table-column label="浸泡加水(ml)" align="center" prop="soakWater" width="100" :show-overflow-tooltip="true" />-->
      <!--      <el-table-column label="浸泡时间(分)" align="center" prop="soakTime" width="100" :show-overflow-tooltip="true" />-->

      <el-table-column label="配送方式" align="center" prop="deliveryMode" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_delivery_mode" :value="scope.row.deliveryMode" />
        </template>
      </el-table-column>
      <el-table-column label="处方状态" align="center" prop="currentStatusName" :show-overflow-tooltip="true" />
      <el-table-column label="实时状态" align="center" prop="realtimeStatus" :show-overflow-tooltip="true" />
      <el-table-column label="处理账号" align="center" prop="updateBy" :show-overflow-tooltip="true" />
      <el-table-column v-if="activeName == 'second'" label="开方时间" align="center" prop="prescriptionTime" width="155"
        :show-overflow-tooltip="true" />
      <el-table-column v-else label="处理时间" align="center" prop="updateTime" :show-overflow-tooltip="true" width="180" />
      <el-table-column :label="activeName == 'fourth' ? '退药原因' : '反馈记录'" align="center" prop="examineFeedback"
        :show-overflow-tooltip="true" />
      <el-table-column v-if="activeName == 'second'" label="抓药单" align="center" prop="captured"
        :show-overflow-tooltip="true" />
      <el-table-column v-if="activeName == 'second'" label="处方笺" align="center" prop="prescription"
        :show-overflow-tooltip="true" />
      <el-table-column v-if="activeName == 'second'" label="服药单" align="center" prop="medication"
        :show-overflow-tooltip="true" />
      <el-table-column v-if="activeName == 'second'" label="内服药单" align="center" prop="internal"
        :show-overflow-tooltip="true" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-s-check" @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:prescriptionDetail:edit']" v-if="activeName == 'first'">审核</el-button>

          <el-button size="mini" type="text" icon="el-icon-view" @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:prescriptionDetail:edit']" v-else>查看</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <!-- 添加或修改处方详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body :before-close="beforeClose">
      <!--           :plain="!showMore" -->
      <div class="dialog-header-actions">
        <el-button :loading="buttonLoading" type="primary" @click="handlePrescriptionNote('抓药单', '1')" plain
          v-if="activeName == 'second'">抓药单</el-button>
        <el-button :loading="buttonLoading" type="primary" @click="handlePrescriptionNote('处方笺', '1')" plain
          v-if="activeName == 'second'">处方笺</el-button>
        <el-button :loading="buttonLoading" type="primary" @click="handlePrescriptionNote('服药单', '1')" plain
          v-if="activeName == 'second'">服药单</el-button>
        <el-button :loading="buttonLoading" type="primary" @click="handlePrescriptionNote('服药单内包装', '1')" plain
          v-if="(activeName == 'second')">内服药单</el-button>
        <el-button icon="el-icon-view" type="primary" @click="onShowMore">
          更多信息
        </el-button>
      </div>
      <el-form ref="form" :model="form" :rules="rules" label-width="106px" :inline="true">
        <el-form v-if="showMore" label-width="106px" :inline="true">
          <el-form-item label="处方号" prop="prescriptionNo">
            <el-input v-model="form.prescriptionNo" placeholder="请输入处方号" disabled />
          </el-form-item>
          <el-form-item label="医院名称" prop="hospitalName">
            <el-input v-model="form.hospitalName" placeholder="请输入医院名称" disabled />
          </el-form-item>
          <el-form-item label="患者姓名" prop="patientName">
            <el-input v-model="form.patientName" placeholder="请输入患者姓名" disabled />
          </el-form-item>
          <el-form-item label="患者性别" prop="patientSex">
            <el-select v-model="form.patientSex" placeholder="请选择患者性别" clearable filterable style="width: 202px"
              disabled>
              <el-option v-for="dict in dict.type.sys_user_sex" :key="dict.value" :label="dict.label"
                :value="dict.value"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="患者手机号" prop="patientPhone">
            <el-input v-model="form.patientPhone" placeholder="请输入患者手机号" disabled />
          </el-form-item>
          <!--        <el-form-item label="患者身份证号" prop="patientCardId">
                  <el-input v-model="form.patientCardId" placeholder="请输入患者身份证号" disabled />
                </el-form-item>-->
          <el-form-item label="患者年龄" prop="patientAge">
            <el-input v-model="form.patientAge" placeholder="请输入患者年龄" disabled />
          </el-form-item>
          <el-form-item label="医生名称" prop="doctorName">
            <el-input v-model="form.doctorName" placeholder="请输入医生名称" disabled />
          </el-form-item>
          <el-form-item label="中医诊断" prop="diagName">
            <el-input v-model="form.diagName" placeholder="请输入中医诊断名称" disabled />
          </el-form-item>
          <el-form-item label="西医诊断" prop="wesDiagName">
            <el-input v-model="form.wesDiagName" placeholder="请输入西医诊断名称" disabled style="width: 202px" />
          </el-form-item>
          <el-form-item label="科室名称" prop="deptName">
            <el-input v-model="form.deptName" placeholder="请输入科室名称" disabled style="width: 202px" />
          </el-form-item>
          <el-form-item v-if="form.prescriptionType == 0" label="病区" prop="wardName">
            <el-input v-model="form.wardName" placeholder="请输入病区" disabled />
          </el-form-item>
          <template v-else>
            <div style="width: 40px;"></div> <!-- 占位元素，高度与表单项相同 -->
          </template>
          <el-form-item label="用法说明" prop="usemethod">
            <el-input v-model="form.usemethod" placeholder="请输入用法说明" disabled style="width: 202px" />
          </el-form-item>
          <el-form-item label="病历号" prop="medicalRecordNo">
            <el-input v-model="form.medicalRecordNo" placeholder="请输入病历号" disabled style="width: 202px" />
          </el-form-item>
          <el-form-item v-if="form.prescriptionType == 0" label="床号" prop="bedNo">
            <el-input v-model="form.bedNo" placeholder="请输入床号" disabled />
          </el-form-item>
          <template v-else>
            <div style="width: 40px;"></div> <!-- 占位元素，高度与表单项相同 -->
          </template>
          <el-form-item label="处方类型" prop="prescriptionType">
            <el-select v-model="form.prescriptionType" placeholder="请选择处方类型" clearable filterable style="width: 202px"
              disabled>
              <el-option v-for="dict in dict.type.dec_prescription_type" :key="dict.value" :label="dict.label"
                :value="dict.value"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="煎药方案" prop="decoctionPlan">
            <el-select v-model="form.decoctionPlan" placeholder="请选择煎药方案" clearable filterable style="width: 202px"
              disabled>
              <el-option v-for="dict in dict.type.dec_decoction_plan" :key="dict.value" :label="dict.label"
                :value="dict.value"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="服用方式" prop="takeMode">
            <el-input v-model="form.takeMode" placeholder="请输入服用方式" disabled />
          </el-form-item>
          <el-form-item label="每次用量(ml)" prop="usequantity">
            <el-input v-model="form.usequantity" placeholder="请输入每次用量" disabled />
          </el-form-item>
          <el-form-item label="加工类型" prop="processType">
            <el-select v-model="form.processType" placeholder="请选择加工类型" clearable filterable style="width: 205px"
              disabled>
              <el-option v-for="dict in dict.type.dec_process_type" :key="dict.value" :label="dict.label"
                :value="dict.value"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="浸泡加水(ml)" prop="soakWater">
            <el-input v-model="form.soakWater" placeholder="请输入浸泡加水(ml)" disabled />
          </el-form-item>
          <el-form-item label="用药频率" prop="frequency">
            <el-input v-model="form.frequency" placeholder="请输入用药频率" disabled />
          </el-form-item>
          <el-form-item label="副数" prop="pairs">
            <el-input v-model="form.pairs" placeholder="请输入副数" disabled />
          </el-form-item>
          <!--        <el-form-item label="浸泡时间(分)" prop="soakTime">
                  <el-input v-model="form.soakTime" placeholder="请输入浸泡时间(分)" disabled/>
                </el-form-item>-->
          <el-form-item label="是否代煎" prop="isdaijian">
            <el-radio-group v-model="form.isdaijian" style="width: 202px" disabled>
              <el-radio v-for="dict in dict.type.dec_isdaijian" :key="dict.value" :label="dict.value">{{ dict.label
              }}</el-radio>
            </el-radio-group>
            <!-- <el-input v-model="form.isdaijian" placeholder="请输入是否代煎" /> -->
          </el-form-item>
          <el-form-item label="配送方式" prop="deliveryMode">
            <el-select v-model="form.deliveryMode" placeholder="请选择配送方式" clearable filterable style="width: 202px"
              disabled>
              <el-option v-for="dict in dict.type.dec_delivery_mode" :key="dict.value" :label="dict.label"
                :value="dict.value"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="开方时间" prop="prescriptionTime">
            <el-input v-model="form.prescriptionTime" placeholder="开方时间" disabled />
          </el-form-item>
          <el-row>
            <el-form-item label="处方备注" prop="prescriptionRemark">
              <el-input type="textarea" :autosize="{ minRows: 2, maxRows: 4 }" v-model="form.prescriptionRemark"
                disabled />
            </el-form-item>
            <!-- <el-form-item v-if="activeName != 'fourth' && activeName != 'first'" label="反馈记录" prop="examineFeedback">
            <el-input type="textarea" :autosize="{ minRows: 2, maxRows: 4 }" v-model="form.examineFeedback"
              placeholder="请输入反馈记录" style="width: 202px;" :rows="1" />
          </el-form-item> -->
            <el-form-item :label="activeName == 'fourth' ? '退药原因' : '反馈记录'" prop="examineFeedback">
              <el-input type="textarea" :autosize="{ minRows: 2, maxRows: 4 }" v-model="form.examineFeedback"
                placeholder="请输入反馈记录" style="width: 202px;" :rows="1"
                :disabled="activeName == 'fourth' || activeName == 'third'" />
            </el-form-item>
          </el-row>
        </el-form>

        <el-form v-else>
          <el-row style="padding-left: 20px;height: 30px;" :gutter="6">
            <el-form-item label="姓名:" prop="patientName">
              <span>{{ form.patientName }}</span>
            </el-form-item>
            <el-form-item label="性别:" prop="patientSex">
              <dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex" style="margin-left: 2px;" />
            </el-form-item>
            <el-form-item label="年龄:" prop="patientAge">
              <span>{{ form.patientAge }}</span>
            </el-form-item>
            <el-form-item label="手机:" prop="patientPhone">
              <span>{{ form.patientPhone }}</span>
            </el-form-item>
            <el-form-item label="处方号:" prop="prescriptionNo">
              <span>{{ form.prescriptionNo }}</span>
            </el-form-item>
            <el-form-item v-if="form.prescriptionType == 0" label="床号:" prop="bedNo">
              <span>{{ form.bedNo }}</span>
            </el-form-item>
            <el-form-item label="开方时间:" prop="prescriptionTime">
              <span>{{ form.prescriptionTime }}</span>
            </el-form-item>
          </el-row>
          <el-row style="padding-left: 20px;height: 35px;" :gutter="6">
            <el-form-item label="开方医生:" prop="doctorName">
              <span>{{ form.doctorName }}</span>
            </el-form-item>
            <el-form-item label="付数:" prop="pairs">
              <span>{{ form.pairs }}</span>
            </el-form-item>
            <el-form-item label="处方类型:" prop="prescriptionType">
              <dict-tag :options="dict.type.dec_prescription_type" :value="form.prescriptionType"
                style="margin-left: 2px;" />
            </el-form-item>
            <el-form-item label="科室:" prop="deptName">
              <span>{{ form.deptName }}</span>
            </el-form-item>
            <el-form-item label="频次:" prop="frequency">
              <span>{{ form.frequency }}</span>
            </el-form-item>
            <el-form-item label="用法:" prop="usemethod">
              <span>{{ form.usemethod }}</span>
            </el-form-item>
            <el-form-item label="是否代煎:" prop="isdaijian">
              <template slot-scope="scope">
                <dict-tag :options="dict.type.dec_isdaijian" :value="form.isdaijian" />
              </template>
            </el-form-item>
            <!-- <el-col :span="4">手机：{{ form.patientPhone }}</el-col> -->
            <!-- <el-col :span="3">付数：{{ form.pairs }}剂</el-col> -->

            <!-- <el-col :span="3">
            <span style="display: flex; align-items: center;">
              性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex" style="margin-left: 2px;" />
            </span>
          </el-col> -->
            <!-- <el-col :span="3">年龄：{{ form.patientAge }}</el-col> -->
            <!-- <el-col :span="8">科室：{{ form.deptName }}</el-col> -->

          </el-row>
          <el-row v-if="(activeName == 'fourth') && !showMore" style="padding-left: 20px;height: 40px;" :gutter="6">
            <el-form-item :label="activeName == 'fourth' ? '退药原因' : '反馈记录'" prop="examineFeedback">
              <el-input type="text" :autosize="{ minRows: 2, maxRows: 4 }" v-model="form.examineFeedback"
                placeholder="请输入反馈记录" style="width: 300px;" :rows="1" :disabled="activeName == 'fourth'" />
            </el-form-item>
          </el-row>

        </el-form>
        <el-row>
          <el-form-item label="代煎费单价:" prop="decoctMoney">
            <!--          <span>{{ Number(decoctMoney.toFixed(2)) }} 元</span>-->
            <span>{{ Number(form.decoctMoney) }} 元</span>
          </el-form-item>
          <el-form-item label="调配费单价:" prop="adjustMoney">
            <span>{{ Number(form.adjustMoney) }} 元</span>
          </el-form-item>
          <el-form-item label="处方药品总价:" prop="ztotalMoney">
            <span>{{ Number(ztotalMoney.toFixed(2)) }} 元</span>
          </el-form-item>
          <el-form-item label="处方总价:" prop="totalAmount">
            <span>{{ Number(form.totalAmount) }} 元</span>
          </el-form-item>

        </el-row>
      </el-form>
      <el-table v-loading="PrescriptionDrugLoading" :data="PrescriptionDrugList" border class="spdGoodsBatchs"
        :cell-style="cellStayle">
        <el-table-column label="药品名称" align="center" prop="drug_name" width="150" />
        <el-table-column label="药品数量" align="center" prop="drug_amount">
          <template slot-scope="scope">
            <span>{{ Number(scope.row.drug_amount) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="所需总数量" align="center">
          <template slot-scope="scope">
            <span>{{ Number((Number(scope.row.drug_amount) * Number(form.pairs)).toFixed(2)) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="药品规格" align="center" prop="drug_specifications" />
        <el-table-column label="药品单位" align="center" prop="drug_unit" />
        <el-table-column label="零售价(处方)" align="center" prop="drug_selling_price" />
        <el-table-column label="零售价(药房)" align="center" prop="kufanglsj" v-if="form.currentStatusName == '待审核'" />
        <el-table-column label="总价(处方)" align="center" prop="drug_money" />
        <!--        <el-table-column label="总价(药房)" align="center" v-if="form.currentStatusName == '待审核'">
          <template slot-scope="scope">
            <span>{{ Number((Number(scope.row.kufanglsj) * Number(scope.row.drug_amount)).toFixed(2)) }}</span>
          </template>
        </el-table-column>-->
        <el-table-column label="药房数量" align="center" prop="kufangsl">
          <template slot-scope="scope">
            <span>{{ Number(scope.row.kufangsl) }}</span>
          </template>
        </el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="getInfo" plain>中药煎配查询</el-button>
        <el-button ref="button" :loading="buttonLoading" :disabled="buttonLoading" type="primary"
          @click="submitForm(1, '已审核')" v-if="activeName == 'first'">通
          过</el-button>
        <el-button :loading="buttonLoading" :disabled="buttonLoading" type="primary" @click="openCancel('反馈记录',null,null)"
          v-if="activeName == 'first'">记
          录</el-button>
        <!-- <el-button :loading="buttonLoading" :disabled="buttonLoading" type="warning" plain @click="openCancel('退药原因','正常退药',0)"
          v-if="activeName == 'first' || activeName == 'second'">药房退药</el-button> -->
          <el-button :loading="buttonLoading" :disabled="buttonLoading" type="warning" plain @click="openCancel('退药原因','退药补库存',1)"
          v-if="activeName == 'second'">退药补库存</el-button>
        <el-button @click="cancel(1)">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog :visible.sync="cancelOpen" :title="cancelTitle" width="400px" append-to-body>
      <el-form label-width="106px" :inline="true">
        <el-form-item>
          <el-input type="textarea" :autosize="{ minRows: 3, maxRows: 4 }" v-model="examineFeedback"
            :placeholder="cancelTitlePlaceholder" style="width: 320px;" :rows="1"
            :disabled="activeName == 'fourth' || activeName == 'third'" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" :disabled="buttonLoading" type="primary" plain
          @click="submitForm(2, '药房作废')"
          v-if="(activeName == 'first' || activeName == 'second') && cancelTitle == '退药原因'">确 定</el-button>
        <el-button :loading="buttonLoading" :disabled="buttonLoading" type="primary" @click="submitForm(0, '待审核')"
          v-else-if="activeName == 'first' && cancelTitle != '退药原因'">确 定</el-button>
        <el-button @click="cancel(2)">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 内包装服药单 -->
    <el-dialog title="内包装服药单" :visible.sync="cfOpen4" width="420px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="el-icon-printer" size="mini"
            @click="handlePrint('medicationList', '服药单')">打印</el-button>
        </el-col>
      </el-row>
      <div ref="cfPrint4" class="print-content" id="medicationList">
        <!-- <div id="medication" class="inner-package">
          <div style="width: 100%;" v-if="form.prescriptionType == 1">
            <el-row>
              <h2 class="marginbor medicationh">
                {{ form.hospitalName }}服药单
              </h2>
              <el-row>
                <el-col :span="18">
                  <span class="cspan">处方号：{{ form.prescriptionNo }}</span><br>
                  <span class="cspan">日 期：{{ form.prescriptionTime }}</span><br>
                  <span class="cspan">科 室：{{ form.deptName }}</span>
                </el-col>
                <el-col :span="4" style="text-align: right;">
                  <qrcode-vue :text="form.prescriptionNo" :size="90" style="display: inline-block;"></qrcode-vue>
                </el-col>
              </el-row>
              <el-row class="el-row">
                <el-col :span="12">
                  <span class="cspan"><b>姓名：{{ form.patientName }}</b> </span>
                </el-col>
                <el-col :span="12">
                  <span class="cspan rcspan" style="display: flex; align-items: center;">
                    性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex" style="margin-left: 2px;" />
                  </span>
                </el-col>
              </el-row>
              <el-row class="el-row">
                <el-col :span="12">
                  <span class="cspan"><b>用法：{{ form.usemethod }}</b></span>
                </el-col>
                <el-col :span="12">
                  <span class="cspan rcspan">年龄：{{ form.patientAge }}</span>
                </el-col>
              </el-row>
              <el-row class="el-row">
                <el-col class="el-col" :span="24"><span class="cspan"><b>付数：{{ form.pairs }}剂</b></span>
                  <span class="isdaijian"><dict-tag :options="dict.type.dec_isdaijian"
                    :value="form.isdaijian" /></span></el-col>
              </el-row>
              <el-row>
                <el-col :span="12"><span class="cspan">频率：{{ form.frequency }}</span></el-col>
              </el-row>
              <el-row>
                <el-col :span="12"><span class="cspan">医生嘱托：{{ form.remark }}</span></el-col>
              </el-row>
            </el-row>
          </div>
          <div style="width: 100%;" v-else>
            <el-row>
              <h2 class="marginbor medicationh">
                {{ form.hospitalName }}服药单
              </h2>
              <el-row>
                <el-col :span="18">
                  <span class="cspan"><b>姓名：{{ form.patientName }}</b> </span><br>
                  <span class="cspan">科 室：{{ form.deptName }}</span><br>
                  <span class="cspan rcspan"><b>用法：{{ form.usemethod }}</b></span>
                </el-col>
                <el-col :span="4" style="text-align: right;">
                  <qrcode-vue :text="form.prescriptionNo" :size="90" style="display: inline-block;"></qrcode-vue>
                </el-col>
              </el-row>
              <el-row class="el-row">
                <el-col :span="12">
                  <span class="cspan" style="display: flex; align-items: center;">
                    性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex" style="margin-left: 2px;" />
                  </span>
                </el-col>
                <el-col :span="12">
                  <span class="cspan rcspan">年龄：{{ form.patientAge }}</span>
                </el-col>
              </el-row>
              <el-row class="el-row">
                <el-col class="el-col" :span="12"><span class="cspan"><b>付数：{{ form.pairs }}剂</b></span></el-col>
                <el-col class="el-col" :span="12"><span class="cspan">床号：{{ form.bedNo }}</span></el-col>
              </el-row>
              <el-row>
                <el-col :span="24"><span class="cspan">频率：{{ form.frequency }}</span>
                  <span class="isdaijian"><dict-tag :options="dict.type.dec_isdaijian"
                    :value="form.isdaijian" /></span></el-col>
              </el-row>
              <el-row>
                <el-col :span="12"><span class="cspan">医生嘱托：{{ form.remark }}</span></el-col>
              </el-row>
              <div class="footer prescription-info">
                <el-row>
                  <el-col :span="12">
                    <span class="cspan">处方号：{{ form.prescriptionNo }}</span>
                  </el-col>
                  <el-col :span="12">
                    <span class="cspan">日 期：{{ new Date(form.prescriptionTime).toLocaleDateString('zh-CN') }}</span>
                  </el-col>
                </el-row>
              </div>
            </el-row>
          </div>
        </div> -->
        <div v-for="(item, index) in innerPackageList" :key="index" class="inner-package">
          <div id="medicationList">
            <div style="width: 100%;" v-if="form.prescriptionType == 1">
              <el-row>
                <h2 class="marginbor medicationh">
                  {{ form.hospitalName }}服药单
                </h2>
                <el-row>
                  <el-col :span="18">
                    <span class="cspan">处方号：{{ form.prescriptionNo }}</span><br>
                    <span class="cspan">日 期：{{ form.prescriptionTime }}</span><br>
                    <span class="cspan">科 室：{{ form.deptName }}</span>
                  </el-col>
                  <el-col :span="4" style="text-align: right;">
                    <qrcode-vue :text="form.prescriptionNo" :size="90" style="display: inline-block;"></qrcode-vue>
                  </el-col>
                </el-row>
                <el-row class="el-row">
                  <el-col :span="12">
                    <span class="cspan"><b>姓名：{{ form.patientName }}</b> </span>
                  </el-col>
                  <el-col :span="12">
                    <span class="cspan  rcspan" style="display: flex; align-items: center;">
                      性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex"
                        style="margin-left: 2px;" />
                    </span>
                  </el-col>
                </el-row>
                <el-row class="el-row">
                  <el-col :span="12">
                    <span class="cspan"><b>用法：{{ form.usemethod }}</b></span>
                  </el-col>
                  <el-col :span="12">
                    <span class="cspan rcspan">年龄：{{ form.patientAge }}</span>
                  </el-col>
                </el-row>
                <el-row class="el-row">
                  <el-col class="el-col" :span="24"><span class="cspan"><b>付数：{{ form.pairs
                        }}</b></span><span class="isdaijian"><dict-tag :options="dict.type.dec_isdaijian"
                        :value="form.isdaijian" /></span></el-col>
                </el-row>
                <el-row>
                  <el-col :span="12"><span class="cspan">频率：{{ form.frequency }}</span></el-col>
                </el-row>
                <el-row>
                  <el-col :span="24"><span class="cspan">医生嘱托：{{ form.prescriptionRemark }}</span></el-col>
                </el-row>
              </el-row>
              <div class="footer">
                <el-row>
                  <el-col :span="24">
                    <span class="cspan"><b>第{{ item.bagNumber }}袋,共{{ totalBags }}袋</b></span>
                  </el-col>
                </el-row>
              </div>
            </div>
            <div style="width: 100%;" v-else>
              <el-row>
                <h2 class="marginbor medicationh">
                  {{ form.hospitalName }}服药单
                </h2>
                <el-row>
                  <el-col :span="18">
                    <span class=" tspan"><b>姓名：{{ form.patientName }}</b> </span><br>
                    <el-row class="el-row">
                      <el-col :span="12">
                        <span class=" tspan" style="display: flex; align-items: center;">
                          性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex"
                            style="margin-left: 2px;" />
                        </span>
                      </el-col>
                      <el-col :span="12">
                        <span class="tspan ">年龄：{{ form.patientAge }}</span>
                      </el-col>
                    </el-row>
                    <el-row class="el-row">
                      <el-col class="el-col" :span="12"><span class=" tspan"><b>付数：{{ form.pairs }}</b></span></el-col>
                      <el-col class="el-col" :span="12"><span class=" tspan">床号：{{ form.bedNo }}</span></el-col>
                    </el-row>
                    <el-row>

                      <el-col :span="24"><span class="tspan">住院号：{{ form.medicalRecordNo }}</span></el-col>
                    </el-row>
                  </el-col>

                  <el-col :span="4" style="text-align: right;">
                    <qrcode-vue :text="form.prescriptionNo" :size="90" style="display: inline-block;"></qrcode-vue>
                  </el-col>
                </el-row>

                <el-row>
                  <el-col :span="24"><span class="cspan">科 室：{{ form.deptName }}</span></el-col>
                </el-row>
                <el-row>
                  <el-col :span="24"><span class="cspan"><b>用法：{{ form.usemethod }}</b></span></el-col>
                </el-row>

                <el-row>
                  <el-col :span="24"><span class="cspan">频率：{{ form.frequency }}</span>
                    <span class="isdaijian"><dict-tag :options="dict.type.dec_isdaijian"
                        :value="form.isdaijian" /></span></el-col>
                </el-row>
                <el-row>
                  <el-col :span="24"><span class="cspan">医生嘱托：{{ form.prescriptionRemark }}</span></el-col>
                </el-row>
              </el-row>
              <div class="footer">
                <el-row>
                  <el-col :span="12">
                    <span class="cspan"><b>第{{ item.bagNumber }}袋,共{{ totalBags }}袋</b></span>
                  </el-col>
                  <el-col :span="12">
                    <span class="cspan">日 期：{{ new Date(form.prescriptionTime).toLocaleDateString('zh-CN') }}</span>
                  </el-col>
                </el-row>
                <el-row>
                  <el-col :span="24">
                    <span class="cspan">处方号：{{ form.prescriptionNo }}</span>
                  </el-col>

                </el-row>
              </div>
            </div>

          </div>
        </div>
      </div>
    </el-dialog>

    <!-- 服药单 -->
    <el-dialog title="服药单" :visible.sync="cfOpen1" width="420px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="el-icon-printer" size="mini"
            @click="handlePrint('medication', '服药单')">打印</el-button>
          <el-button type="warning" plain icon="el-icon-download" size="mini"
            @click="testScreen('medication', '服药单')">保存</el-button>
        </el-col>
      </el-row>
      <div id="medication">
        <div style="width: 100%;" v-if="form.prescriptionType == 1">
          <el-row>
            <div style="display: flex; justify-content: center; width: 100%;">
              <h2 class="marginbor medicationh" style="display: flex; justify-content: center; width: 100%;">
                <span>{{ form.hospitalName }}</span>
                <span style="display: flex; align-items: center; ">
                  <dict-tag :options="dict.type.dec_prescription_type" :value="form.prescriptionType" />
                  <span>{{ this.title1 }}</span>
                </span>
              </h2>
            </div>
            <el-row>
              <el-col :span="18">
                <span class="cspan">处方号：{{ form.prescriptionNo }}</span><br>
                <span class="cspan">日 期：{{ form.prescriptionTime }}</span><br>
                <span class="cspan">科 室：{{ form.deptName }}</span>
              </el-col>
              <el-col :span="4" style="text-align: right;">
                <qrcode-vue :text="form.prescriptionNo" :size="80" style="display: inline-block;"></qrcode-vue>
              </el-col>
            </el-row>
            <el-row class="el-row">
              <el-col :span="12">
                <!-- <span class="cspan">医生：{{ form.doctorName }}</span> -->
                <span class="cspan">医生：<img :src="`data:image/png;base64,${form.visDocsign}`" class="visDoc2" /></span>

              </el-col>
            </el-row>
            <el-row class="el-row">
              <el-col :span="12">
                <span class="cspan">姓名：<b class="spanFont">{{ form.patientName }}</b> </span>
              </el-col>
              <el-col :span="12">
                <span class="cspan rcspan">用法：<b class="spanFont">{{ form.usemethod }}</b></span>
              </el-col>
            </el-row>
            <el-row class="el-row">
              <el-col :span="12">
                <span class="cspan" style="display: flex; align-items: center;">
                  性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex" style="margin-left: 2px;" />
                </span>
              </el-col>
              <el-col :span="12">
                <span class="cspan rcspan">年龄：{{ form.patientAge }}</span>
              </el-col>
            </el-row>
            <el-row class="el-row">
              <el-col class="el-col" :span="24"><span class="cspan">付数：<b class="spanFont">{{ form.pairs }}</b></span>
                <span class="isdaijian"><dict-tag :options="dict.type.dec_isdaijian"
                    :value="form.isdaijian" /></span></el-col>
            </el-row>
            <el-row>
              <el-col :span="12"><span class="tspan">频率：{{ form.frequency }}</span></el-col>
            </el-row>
            <el-row>
              <el-col :span="24"><span class="tspan">医生嘱托：{{ form.prescriptionRemark }}</span></el-col>
            </el-row>
          </el-row>
        </div>
        <div style="width: 100%;" v-else>
          <el-row>
            <div style="display: flex; justify-content: center; width: 100%;">
              <h2 class="marginbor medicationh" style="display: flex; justify-content: center; width: 100%;">
                <span>{{ form.hospitalName }}</span>
                <span style="display: flex; align-items: center; ">
                  <dict-tag :options="dict.type.dec_prescription_type" :value="form.prescriptionType" />
                  <span>{{ this.title1 }}</span>
                </span>
              </h2>
            </div>
            <el-row>
              <el-col :span="18">
                <span class="cspan">姓名：<b class="spanFont">{{ form.patientName }}</b></span><br>
                <el-row class="el-row">
                  <el-col :span="12">
                    <span class="cspan" style="display: flex; align-items: center;">
                      性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex"
                        style="margin-left: 2px;" />
                    </span>
                  </el-col>
                  <el-col :span="12">
                    <span class="cspan rcspan">年龄：{{ form.patientAge }}</span>
                  </el-col>
                  <el-row class="el-row">
                    <el-col class="el-col" :span="12"><span class="cspan"><b>付数：{{ form.pairs }}</b></span></el-col>
                    <el-col class="el-col" :span="12"><span class="cspan">床号：{{ form.bedNo }}</span></el-col>
                  </el-row>
                </el-row>
              </el-col>
              <el-col :span="4" style="text-align: right;">
                <qrcode-vue :text="form.prescriptionNo" :size="80" style="display: inline-block;"></qrcode-vue>
              </el-col>
            </el-row>

            <el-row>
              <el-col :span="24"><span class="cspan">科 室：{{ form.deptName }}</span></el-col>
            </el-row>
            <el-row>
              <el-col :span="24"><span class="cspan"><b>用法：{{ form.usemethod }}</b></span></el-col>
            </el-row>
            <el-row>
              <el-col :span="24"><span class="cspan">频率：{{ form.frequency }}</span>
                <span class="isdaijian"><dict-tag :options="dict.type.dec_isdaijian"
                    :value="form.isdaijian" /></span></el-col>
            </el-row>
            <el-row>
              <el-col :span="24"><span class="cspan">医生嘱托：{{ form.prescriptionRemark }}</span></el-col>
            </el-row>
          </el-row>
          <div class="footer">
            <el-row>
              <el-col :span="15">
                <span class="cspan">处方号：{{ form.prescriptionNo }}</span>
              </el-col>
              <el-col :span="9">
                <span class="cspan">日 期：{{ new Date(form.prescriptionTime).toLocaleDateString('zh-CN') }}</span>
              </el-col>
            </el-row>
          </div>
        </div>
      </div>
    </el-dialog>

    <!-- 处方笺 -->
    <el-dialog :title="title1" :visible.sync="cfOpen" width="800px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="el-icon-printer" size="mini"
            @click="handlePrint('container', '处方笺')">打印</el-button>
          <el-button type="warning" plain icon="el-icon-download" size="mini"
            @click="testScreen('container', '处方笺')">保存</el-button>
        </el-col>
      </el-row>
      <div id="container" ref="printContent">
        <div style="width: 100%;">
          <el-row class="fuwudb">
            <div style="display: flex; 
                justify-content: space-between; 
                align-items: center; 
                width: 100%; 
                padding-bottom: 30px;">
              <el-row style="width: 100%;">
                <el-col :span="8" style="text-align: left;">
                  <qrcode-vue :text="form.prescriptionNo" :size="60" style="display: inline-block;"></qrcode-vue>
                </el-col>
                <el-col :span="16" style="text-align: left;">
                  <h2 style="margin: 10px; display: inline-block; text-align: center;">
                    {{ form.hospitalName }}
                    <span style="margin: 10px;display: flex; text-align: center; width: 100%;">
                      <dict-tag :options="dict.type.dec_prescription_type" :value="form.prescriptionType" />{{
                        this.title1
                      }}
                    </span>
                  </h2>
                </el-col>
                <!-- <el-col :span="1" style="text-align: right;"> <canvas ref="barcodeCanvas"
                    style="display: inline-block; width: 200px;"></canvas></el-col> -->
              </el-row>
            </div>
            <el-row class="colors marginbor" :gutter="6">
              <el-col :span="3.5">姓名：{{ form.patientName }}</el-col>
              <el-col :span="2.5">
                <span style="display: flex; align-items: center;">
                  性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex" style="margin-left: 2px;" />
                </span>
              </el-col>
              <el-col :span="2.5">年龄：{{ form.patientAge }}</el-col>
              <el-col :span="2.5" v-if="form.prescriptionType == 0">床号：{{ form.bedNo }}</el-col>
              <el-col :span="8.5">处方号：{{ form.prescriptionNo }}</el-col>
            </el-row>
            <el-row class="colors" style="padding-top: 2px;">
              <el-col :span="10">科室：{{ form.deptName }}</el-col>
              <el-col :span="6">付数：{{ form.pairs }}</el-col>
              <!-- <el-col :span="8">代煎：{{ form.daijianPairs }}付</el-col> -->

            </el-row>
            <el-row class="colors">
              <el-col :span="10">中医诊断：{{ form.diagName }}</el-col>
              <el-col :span="14">西医诊断：{{ form.wesDiagName }}</el-col>
            </el-row>
            <el-row class="colors" style="padding-bottom: 2px;">
              <el-col :span="24">地址：{{ form.addressId }}</el-col>
            </el-row>
            <el-row class="colors marginbor" style="padding-bottom: 2px;">
              <el-col :span="12">手机：{{ form.patientPhone }}</el-col>
              <el-col :span="12">日期：{{ form.prescriptionTime }}</el-col>
            </el-row>
          </el-row>
          <el-row>
            <el-row>
              <div class="rp">Rp</div>
              <div class="row wrap">
                <div class="row drug" v-for="(item, index) in PrescriptionDrugList" :key="index">
                  <div class="column center end left">
                    <div class="xj">{{ item.usage }}</div>
                    <div class="drug-container">
                      <span class="rowSpan">{{ item.drug_name }}</span>
                      <div style="position: relative; margin: 0 1px;">
                        <div style="position: absolute; top: -10px; font-size: 12px;">
                          <div v-if="item.remarks" style="display: inline-block;width: 200px;">{{ item.remarks }}</div>
                          <div :style="{ 'margin-top': item.remarks ? '13px' : '28px' }"
                            v-if="item.vis_docsign_flag == 0">
                            <img :src="`data:image/png;base64,${form.visDocsign}`" class="visDoc" />
                          </div>
                        </div>
                      </div>
                      <span class="rowSpan" style="margin-top: 2px;"
                        :style="{ 'margin-left': (item.remarks || item.vis_docsign_flag == 0) ? '25px' : '5px' }">
                        {{ Number(item.drug_amount) }}{{ item.drug_unit }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </el-row>
          </el-row>
        </div>
        <div class="footer">
          <el-row class="colors">
            <!-- <el-col :span="14">付数：{{ form.pairs }}</el-col> -->
            <el-col :span="10">频次：{{ form.frequency }}</el-col>
          </el-row>
          <el-row class="colors marginbor">
            <el-col :span="24">用法：{{ form.usemethod }}</el-col>
          </el-row>
          <el-row class="colors" style="padding-top: 2px;">
            <el-col :span="8">医师：<span class="underline"><img :src="`data:image/png;base64,${form.visDocsign}`"
                  class="visDoc1" /></span></el-col>
            <el-col :span="8">审核：<span class="underline"></span></el-col>
            <el-col :span="8">金额：{{ Number(ztotalMoney.toFixed(2)) }}</el-col>
          </el-row>
          <el-row class="colors" style="padding-top: 2px;">
            <el-col :span="8">调配：<span class="underline"></span></el-col>
            <el-col :span="8">核对：<span class="underline"></span></el-col>
            <el-col :span="8">发药：<span class="underline"></span></el-col>
        
          </el-row>
          <p>除主诊医师特别注明外，处方仅当日有效。按卫生部规定，药房药品一经发出，不得退换</p>
        </div>
      </div>
    </el-dialog>

    <!-- 抓药单 -->
    <el-dialog :title="title1" :visible.sync="grab" width="450px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="el-icon-printer" size="mini"
            @click="handlePrint('containerGrab', '抓药单')">打印</el-button>
          <el-button type="warning" plain icon="el-icon-download" size="mini"
            @click="testScreen('containerGrab', '抓药单')">保存</el-button>
        </el-col>
      </el-row>
      <div id="containerGrab">
        <div style="width: 100%;">
          <el-row class="fuwudb">
            <div style="display: flex; 
                justify-content: space-between; 
                align-items: center; 
                width: 100%; 
                padding-bottom: 30px;">
              <el-row style="width: 100%;">
                <el-col :span="4" style="text-align: left; padding-top: 10px;">
                  <qrcode-vue :text="form.prescriptionNo" :size="60" style="display: inline-block;"></qrcode-vue>
                </el-col>
                <el-col :span="20" style="text-align: left;">
                  <h2 style="margin: 10px; display: inline-block; text-align: center;">
                    {{ form.hospitalName }}
                    <span style="margin: 10px;display: flex; text-align: center; width: 100%;">
                      <dict-tag :options="dict.type.dec_prescription_type" :value="form.prescriptionType" />{{
                        this.title1
                      }}
                    </span>
                  </h2>
                </el-col>
                <!-- <el-col :span="1" style="text-align: right;"> <canvas ref="barcodeCanvas"
                    style="display: inline-block; width: 200px;"></canvas></el-col> -->
              </el-row>
            </div>

            <el-row class="colors " style="padding-bottom: 2px;" :gutter="6">
              <el-col :span="5.5">姓名：{{ form.patientName }}</el-col>
              <el-col :span="4.5">
                <span style="display: flex; align-items: center;">
                  性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex" style="margin-left: 2px;" />
                </span>
              </el-col>
              <el-col :span="4.5">年龄：{{ form.patientAge }}</el-col>
            </el-row>
            <el-row class="colors" style="padding-bottom: 2px;" :gutter="6">
              <el-col :span="8.5">处方号：{{ form.prescriptionNo }}</el-col>
            </el-row>
            <el-row v-if="form.prescriptionType == 0" class="colors" style="padding-bottom: 2px;" :gutter="6">
              <el-col :span="2.5">床号：{{ form.bedNo }}</el-col>
            </el-row>
            <el-row class="colors marginbor" style="padding-bottom: 2px;" :gutter="6">
              <el-col :span="8.5">日期：{{ form.prescriptionTime }}</el-col>
            </el-row>
            <el-row class="colors" style="padding-top: 2px;">
              <el-col :span="24">科室：{{ form.deptName }}</el-col>
            </el-row>
            <el-row class="colors" style="padding-top: 2px;">
              <el-col :span="24">手机：{{ form.patientPhone }}</el-col>
            </el-row>
            <!-- <el-row class="colors">
              <el-col :span="10">中医诊断：{{ form.diagName }}</el-col>
              <el-col :span="14">西医诊断：{{ form.wesDiagName }}</el-col>
            </el-row> -->
            <el-row class="colors" style="padding-bottom: 2px;">
              <el-col :span="24">地址：{{ form.addressId }}</el-col>
            </el-row>
            <el-row class="colors marginbor" style="padding-bottom: 2px;">
              <el-col :span="6">付数：<b style="font-size: 30px;">{{ form.pairs }}</b></el-col>
              <!-- <el-col :span="18">药材总重量：{{ this.ztotalAmount }} g</el-col> -->

            </el-row>
          </el-row>
          <el-row>
            <el-row>
              <div class="rp">Rp</div>
              <div class="row wrap">
                <div class="row drugGrab" v-for="(item, index) in originalPrescriptionDrugList" :key="index">
                  <div class="column center end left">
                    <div class="xj">{{ item.usage }}</div>
                    <div class="drug-container">

                      <span class="rowSpan">{{ index + 1 }}. {{ item.drug_name }}</span>
                      <div style="position: relative; margin: 0 1px;">
                        <div style="position: absolute; top: -15px; font-size: 17px;">
                          <div v-if="item.remarks" style="display: inline-block;width: 200px;">{{ item.remarks }}</div>
                          <div :style="{ 'margin-top': item.remarks ? '15px' : '35px' }"
                            v-if="item.vis_docsign_flag == 0">
                            <img :src="`data:image/png;base64,${form.visDocsign}`" class="visDoc" />
                          </div>
                        </div>
                      </div>
                      <span class="rowSpan" style="margin-top: 2px;"
                        :style="{ 'margin-left': (item.remarks || item.vis_docsign_flag == 0) ? '32px' : '5px' }">{{
                          Number(item.drug_amount)
                        }}{{ item.drug_unit }}</span>
                      <span v-if="item.drug_place && title1 == '抓药单'" style="margin: 3px 0 0 10px ;">/&nbsp;{{
                        item.drug_place }}</span>
                      <!-- <span v-if="item.drug_place && title1 == '抓药单'" style="margin: 0px 0 0 5px ;">共&nbsp;{{
                        item.drug_amount * form.pairs }} {{ item.drug_unit }}</span> -->
                    </div>
                  </div>
                </div>
              </div>
            </el-row>
          </el-row>
        </div>
        <div class="footer">
          <el-row class="colors marginbor" style="padding-bottom: 2px;">
            <el-col :span="10">付数：<b style="font-size: 30px;">{{ form.pairs }}</b></el-col>
            <!-- <el-col :span="14"><b style="font-size: 30px;">代煎{{ form.daijianPairs }}付</b></el-col> -->
          </el-row>
          <el-row class="colors">
            <el-col :span="10">频次：{{ form.frequency }}</el-col>
          </el-row>
          <el-row class="colors marginbor">
            <el-col :span="24">用法：{{ form.usemethod }}</el-col>
          </el-row>
          <el-row class="colors" style="padding-top: 2px;">
            <el-col :span="10">医师：<span class="underline"><img :src="`data:image/png;base64,${form.visDocsign}`"
                  class="visDoc1" /></span></el-col>
            <el-col :span="8">金额：{{ Number(ztotalMoney.toFixed(2)) }}</el-col>
          </el-row>
          <el-row class="colors" style="padding-top: 2px;">
            <el-col :span="10">审核：<span class="underline"></span></el-col>
            <el-col :span="10">调配：<span class="underline"></span></el-col>
          </el-row>
          <el-row class="colors" style="padding-top: 2px;">
            <el-col :span="10">核对：<span class="underline"></span></el-col>
            <el-col :span="10">发药：<span class="underline"></span></el-col>
          </el-row>
          <el-row class="colors" style="padding-top: 2px;">
            <el-col :span="10">封装：<span class="underline"></span></el-col>
          </el-row>
     
        </div>
      </div>
    </el-dialog>

    <el-dialog title="打印列表" :visible.sync="openlist" width="950px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="warning" plain icon="el-icon-s-check" size="mini" @click="getPrint">打印</el-button>
        </el-col>
      </el-row>
      <div id="detailPrint">
        <table border="1" cellspacing="0">
          <tr>
            <th style="width: 40px;text-align: center;">序号</th>
            <th style="width: 200px;text-align: center;">处方号</th>
            <th style="width: 150px;text-align: center;">医院名称</th>
            <th style="width: 80px;text-align: center;">患者姓名</th>
            <th style="width: 120px;text-align: center;">手机号码</th>
            <th style="width: 160px;text-align: center;">科室名称</th>
            <th style="width: 160px;text-align: center;">中医诊断</th>
            <th style="width: 160px;text-align: center;">西医诊断</th>
          </tr>
          <tr v-for="(items, indexs) in selectionlist" :key="indexs">
            <td style="width: 40px;text-align: center;">{{ indexs + 1 }}</td>
            <td style="width: 200px;text-align: center;">{{ items.prescriptionNo }}</td>
            <td style="width: 150px;text-align: center;">{{ items.hospitalName }}</td>
            <td style="width: 80px;text-align: center;">{{ items.patientName }}</td>
            <td style="width: 120px;text-align: center;">{{ items.patientPhone }}</td>
            <td style="width: 160px;text-align: center;">{{ items.deptName }}</td>
            <td style="width: 160px;text-align: center;">{{ items.diagName }}</td>
            <td style="width: 160px;text-align: center;">{{ items.wesDiagName }}</td>
          </tr>
        </table>
      </div>
    </el-dialog>


    <el-dialog title="中药煎配查询" :visible.sync="zycxOpen" width="700px" append-to-body>
      <div>
        <div class="fixedTop">
          <div class="rowjaic bottom" style="height: 40px;">
            <div v-for="(item, index) in watertatusList" :key='index' class="contenttab">
              <div @click="changeStatus(item.id)" :class="statusCursor == item.id ? 'statusActive' : 'statusNoActive'">
                {{ item.name }}
              </div>
            </div>
          </div>
        </div>
        <div class="paddrl" v-if="statusCursor == 0">
          <div class="deliverySn">
            <div style="display: flex;">
              <img src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2024/11/07/wj_20241107110834A015.png"
                mode="" style="width: 35px;height: 35px;border-radius: 8px;margin-right: 10px;"></img>
              <div>
                <p style="font-size: 13px;margin: 0 0 3px;color: #848285;">煎药单号: {{ form.prescriptionNo }}</p>
                <p style="font-size: 15px;color: #4e4c4c;margin: 0;">患者姓名: {{ form.patientName }}</p>
              </div>
            </div>
          </div>

          <div class="box2">
            <div class="flow flex-y-center" v-if="statusList.length != 0">
              <div class="line"></div>
              <div>
                <div class="item flex-y-center" v-for="(item, index) in statusList" :key="index">
                  <div class="dot flex-grow-0"></div>
                  <div class="flex-grow-1">
                    <div class="name" style="color: #848285;">{{ item.createTime }}</div>
                    <div class="title titles" v-if="item.currentStatusName == '待审核'">
                      <span class="examinePass">待审核</span>
                      <!-- <span class="renyuan">申请人员: {{ item.createBy }}</span> -->
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '已审核'">
                      <span class="examinePass">审核通过</span>
                      <span class="renyuan">审核人员: {{ item.createBy }}</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '待配药'">
                      <span class="examinePass">待配药</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '已配药'">
                      <span class="examinePass">已配药</span>
                      <span class="renyuan">配药人员: {{ item.createBy }}</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '待泡药'">
                      <span class="examinePass">待泡药</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '泡药中'">
                      <span class="examinePass">泡药中</span>
                      <span class="renyuan">泡药人员: {{ item.createBy }}</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '泡药完成'">
                      <span class="examinePass">泡药完成</span>
                      <span class="renyuan">泡药人员: {{ item.createBy }}</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '煎药开始'">
                      <span class="examinePass">煎药开始</span>
                      <span class="renyuan">煎药人员: {{ item.createBy }}</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '煎药完成'">
                      <span class="examinePass">煎药完成</span>
                      <span class="renyuan">煎药人员: {{ item.createBy }}</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '包装完成'">
                      <span class="examinePass">包装完成</span>
                      <span class="renyuan">包装人员: {{ item.createBy }}</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '待发货'">
                      <span class="examinePass">待发货</span>
                      <span class="renyuan">发货人员: {{ item.createBy }}</span>
                    </div>
                    <div class="title titles" v-else-if="item.currentStatusName == '已发货'">
                      <span class="examinePass">已发货</span>
                      <span class="renyuan">发货人员: {{ item.createBy }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
            <div v-else style="text-align: center;color: #A5A5A5;margin: 30px 0;">
              暂无煎配信息~~
            </div>
          </div>
        </div>
        <!-- 物流信息 -->
        <div class="paddrl" v-else>
          <div class="deliverySn" v-if="deliverySn">
            <div style="display: flex;">
              <img
                src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2023/07/29/logo_sf_20230729104817A001.png"
                mode="" style="width: 35px;height: 35px;border-radius: 50%;margin-right: 10px;"></img>
              <div>
                <p style="font-size: 13px;margin: 0 0 3px;color: #848285;">物流单号: <span>{{ deliverySn }}</span></p>
                <p style="font-size: 15px;color: #4e4c4c;margin: 0;">物流公司: 顺丰快递</p>
              </div>
            </div>
          </div>
          <div class="box2">
            <div class="flow flex-y-center" v-if="deliverySn">
              <div class="line"></div>
              <div>
                <div class="item flex-y-center" v-for="(item, index) in apiResultData.msgData.routeResps[0].routes">
                  <div class="dot flex-grow-0"></div>
                  <div class="flex-grow-1">
                    <div class="title">{{ item.remark }}</div>
                    <div class="name">快件已到达{{ item.acceptAddress }}</div>
                    <div class="time">{{ item.acceptTime }}</div>
                  </div>
                </div>
              </div>
            </div>
            <div v-else style="text-align: center;color: #A5A5A5;margin: 30px 0;">
              暂无物流信息~~
            </div>
          </div>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="zycxOpen = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>


</template>

<script>
import html2canvas from 'html2canvas'
import printJS from 'print-js'
import { listPrescriptionDetail, getPrescriptionDetail, delPrescriptionDetail, addPrescriptionDetail, updatePrescriptionDetail, kflistNewPrescriptionDrug, listLuyouCX, drugRepercussion } from "@/api/decUser/prescriptionDetail";
import { listNewPrescriptionStatus } from "@/api/decUser/prescriptionStatus";
import { listPrintRecord, getPrintRecord, delPrintRecord, addPrintRecord, updatePrintRecord } from "@/api/dec/printRecord";
// 引入 qrcode.js 库
import QRCode from 'qrcode.js'
import QrcodeVue from 'vue-qrcode-component'
import JsBarcode from 'jsbarcode'
import { loadLodop, printContent } from '@/utils/LodopPrint'
import Sortable from 'sortablejs'
import { getToken } from '@/utils/auth'
import { formatDate } from '@/utils/index'
import { color } from 'echarts';
export default {
  name: "PrescriptionDetail",
  dicts: ['dec_isdaijian', 'dec_delivery_mode', 'sys_user_sex', 'dec_prescription_type', 'dec_decoction_plan', 'dec_process_type', 'default_printer', 'hospital_dict'],
  components: {
    QrcodeVue
  },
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
      // 处方详情表格数据
      prescriptionDetailList: [],
      // 弹出层标题
      title: "",
      title1: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        prescriptionNo: undefined,
        currentStatusName: '待审核',
        hospitalName: undefined,
        patientName: undefined,
        doctorName: undefined
      },
      // 表单参数
      form: {
        prescriptionNo: '',
      },
      // 键盘事件监听器引用
      keyboardEventListener: null,
      // 表单校验
      rules: {
        id: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        prescriptionNo: [
          { required: true, message: "处方号不能为空", trigger: "blur" }
        ],
        hospitalName: [
          { required: true, message: "医院名称不能为空", trigger: "blur" }
        ],
        patientName: [
          { required: true, message: "患者姓名不能为空", trigger: "blur" }
        ],
        doctorName: [
          { required: true, message: "医生名称不能为空", trigger: "blur" }
        ],
        /*         diagName: [
                  { required: true, message: "诊断名称不能为空", trigger: "blur" }
                ], */
        deptName: [
          { required: true, message: "科室名称不能为空", trigger: "blur" }
        ],
        pairs: [
          { required: true, message: "副数不能为空", trigger: "blur" }
        ],
        frequency: [
          { required: true, message: "用药频率不能为空", trigger: "blur" }
        ],
        // usequantity: [
        //   { required: true, message: "每次用量不能为空", trigger: "blur" }
        // ],
        // soakWater: [
        //   { required: true, message: "浸泡加水(ml)	不能为空", trigger: "blur" }
        // ],
        // soakTime: [
        //   { required: true, message: "浸泡时间(分)不能为空", trigger: "blur" }
        // ],
        isdaijian: [
          { required: true, message: "是否代煎	不能为空", trigger: "blur" }
        ],
        // deliveryMode: [
        //   { required: true, message: "配送方式	快递、自取不能为空", trigger: "change" }
        // ],
      },
      PrescriptionDrugLoading: true,
      PrescriptionDrugList: [], // 处方列表
      cfOpen: false, // 是否显示处方笺
      cfOpen1: false, // 是否显示处方笺
      cfOpen4: false, // 是否显示服药单
      grab: false, // 是否显示抓药单
      ztotalMoney: 0, // 商品总价
      ztotalAmount: 0, // 所需总数量

      // 打印列表
      selectionlist: [], // 选中的列表
      openlist: false, // 是否显示打印列表
      activeName: 'first', // tab切换
      zycxOpen: false,
      // 中药代煎查询
      statusList: [], // 状态列表
      activeName: 'first', // tab切换
      wuliuList: {}, // 物流单号
      apiResultData: {
        msgData: {
          routeResps: [
            {
              routes: []
            }
          ]
        }
      }, // 物流查询
      deliverySn: '',
      watertatusList: [{
        id: 0,
        name: '煎配信息'
      }, {
        id: 1,
        name: '物流信息'
      }
      ],
      statusCursor: 0, //状态下标
      prescriptionStatusList: [],
      prescriptionNo: '', // 煎药单号
      patientName: '', // 患者姓名
      originalPrescriptionDrugList: [],
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容  
      // 日期范围
      dateRange: [],
      dateRange2: [],
      totalAmount: 0, // 处方总价
      djtotalAmount: 0, // 代煎付数
      tjtotalAmount: 0, // 调剂费
      totalSum: 0, // 处方总数
      djtotalSum: 0, // 代煎付数
      bdjtotalSum: 0, // 不代煎付数
      openlist: false,
      printType: '服药单-外包装',
      innerPackageList: [],
      totalBags: 0,
      showMore: false,
      cancelOpen: false, //退药原因弹窗
      cancelTitle: '',
      cancelTitlePlaceholder: '',
      examineFeedback: '',
      printRecordList: [],
      decoctMoney: 0,
      adjustMoney: 0,
      backType: 0, // 退药状态 0，正常  1,补库存
    };
  },
  created() {

    if (this.$route.quer?.activeName) {
      this.activeName = this.$route.query.activeName
      this.queryParams.currentStatusName = this.$route.query.currentStatusName;
    }
    this.queryParams.hospitalName = this.$route.query.hospitalName;
    this.queryParams.doctorName = this.$route.query.doctorName;

    
    this.queryParams.prescriptionStatus = this.$route.query.prescriptionStatus;
    this.queryParams.prescriptionType = this.$route.query.prescriptionType;

    if (this.$route.query?.beginTime) {
      this.queryParams.beginTime = this.$route.query?.beginTime;
      this.queryParams.endTime = this.$route.query?.endTime;

      this.dateRange = [this.queryParams.beginTime, this.queryParams.endTime];

    }


    this.getList();
  },
  mounted() {
    // 添加打印预处理事件监听器
    window.addEventListener('beforePrintDocument', this.handleBeforePrint);
    // this.getList();
    // this.connectToSSE();
  },
  beforeDestroy() {
    // 组件销毁前移除事件监听器，避免内存泄漏
    if (this.keyboardEventListener) {
      document.removeEventListener('keydown', this.keyboardEventListener);
      this.keyboardEventListener = null;
    }
    window.removeEventListener('beforePrintDocument', this.handleBeforePrint);
    this.eventSource.close();
  },
  methods: {
    openCancel(title, msg, backType) {
      this.cancelTitle = title;
      this.cancelTitlePlaceholder = title === '退药原因' ? '请输入退药原因' : '请输入反馈记录';
      this.examineFeedback = '';
      const message = msg == null ? '' : this.$store.state.user.name+msg;
      const formFeedback = this.form?.examineFeedback || '';

      this.examineFeedback = formFeedback + message;
      this.backType = backType;
      this.cancelOpen = true;
    },
    connectToSSE() {

      this.eventSource = new EventSource(process.env.VUE_APP_BASE_API + '/sse/subscribe');
      this.eventSource.addEventListener('prescriptionReceived', (event) => {
        const data = JSON.parse(event.data);
        this.$notify({
          title: '提示',
          message: '处方：' + data.prescriptionNo + '待审核,请刷新查看!',
          type: 'success',
          position: 'top-right',
          duration: 0.4 * 60 * 1000
        });
      });

      this.eventSource.addEventListener('error', (error) => {
        // console.error('SSE connection error:', error);
        this.eventSource.close(); // 关闭当前连接
        setTimeout(() => this.connectToSSE(), 5000); // 5秒后重连
      });
    },
    beforeClose() {
      // console.log('beforeClose')
      this.open = false;
      this.title = "";
      this.reset();
      // 移除键盘事件监听器
      if (this.keyboardEventListener) {
        document.removeEventListener('keydown', this.keyboardEventListener);
        this.keyboardEventListener = null;
      }
    },
    // 处理键盘快捷键
    async handleKeyDown(event) {
      if (this.activeName != 'second' || this.title != "处方详情") {
        return;
      }

      if (event.altKey && event.key === '1') {
        event.preventDefault();
        this.title1 = '抓药单';
        this.handlePrescriptionNote('抓药单', '2');
        await new Promise(resolve => setTimeout(resolve, 200));
        this.getPrintRecord('containerGrab', true, this.title1, '2')

        // this.handlePrintLodop('containerGrab', true, this.title1);
      }
      else if (event.altKey && event.key === '2') {
        event.preventDefault();
        this.title1 = '处方笺';
        this.handlePrescriptionNote('处方笺', '2');
        await new Promise(resolve => setTimeout(resolve, 200));
        this.getPrintRecord('container', true, this.title1, '2')

        // this.handlePrintLodop('container', true, this.title1);
      }
      else if (event.altKey && event.key === '3') {
        event.preventDefault();
        this.title1 = '服药单';
        this.handlePrescriptionNote('服药单', '2');
        await new Promise(resolve => setTimeout(resolve, 200));
        this.getPrintRecord('medication', true, this.title1, '2')

        // this.handlePrintLodop('medication', true, this.title1);
      }
      else if (event.altKey && event.key === '4') {
        event.preventDefault();
        this.handlePrescriptionNote('服药单内包装', '2');
        this.title1 = '服药单内包装';
        await new Promise(resolve => setTimeout(resolve, 200));
        this.getPrintRecord('medicationList', true, this.title1, '2')
        // this.handlePrintLodop('medicationList', true, this.title1);
      }

    },
    // 点击处方笺按钮的处理函数
    handlePrescriptionNote(title, type) {
      this.title1 = title;

      this.originalPrescriptionDrugList = JSON.parse(JSON.stringify(this.PrescriptionDrugList));
      if (title === '抓药单') {
        if (type === '1') this.getPrintRecord('containerGrab', true, title, type)
        this.originalPrescriptionDrugList = [...this.originalPrescriptionDrugList].sort((a, b) => {
          // 如果drug_place不存在，则放到最后
          if (!a.drug_place) return 1;
          if (!b.drug_place) return -1;
          const aPlace = a.drug_place;
          const bPlace = b.drug_place;
          return aPlace > bPlace ? 1 : -1;
        });
        this.grab = true;
        this.cfOpen = false;
        this.cfOpen1 = false;
        this.cfOpen4 = false;
      } else if (title === '处方笺') {
        if (type === '1') this.getPrintRecord('container', true, title, type)
        this.cfOpen = true;
        this.cfOpen1 = false;
        this.grab = false;
        this.cfOpen4 = false;
      }
      else if (title === '服药单') {
        if (type === '1') this.getPrintRecord('medication', true, title, type)
        this.cfOpen1 = true;
        this.cfOpen = false;
        this.grab = false;
        this.cfOpen4 = false;
      }
      else if (title === '服药单内包装') {
        if (type === '1') this.getPrintRecord('medicationList', true, title, type)
        const totalBags = this.form.pairs * 2;
        const innerPackageList = [];
        for (let i = 1; i <= totalBags; i++) {
          innerPackageList.push({
            bagNumber: i
          });
        }
        this.innerPackageList = innerPackageList;
        this.totalBags = totalBags;
        this.cfOpen4 = true;
        this.cfOpen1 = false;
        this.cfOpen = false;
        this.grab = false;
      }

      // 使用 $nextTick 确保弹窗渲染完成后再生成二维码
      this.$nextTick(() => {
        this.generateBarcode();
      });
    },
    // 点击服药单按钮的处理函数
    handleProcessingMedication() {
      this.title = "服药单";
      this.cfOpen1 = true;
      this.$nextTick(() => {
        this.generateBarcode();
      });
    },
    generateBarcode() {
      const barcodeCanvas = this.$refs.barcodeCanvas;
      const prescriptionNo = this.form.prescriptionNo;
      // 为空不进行后续操作
      if (!barcodeCanvas || !prescriptionNo) {
        // console.log('一维码 canvas 引用为空或处方号为空');
        return;
      }

      // 清空 canvas
      const ctx = barcodeCanvas.getContext('2d');
      ctx.clearRect(0, 0, barcodeCanvas.width, barcodeCanvas.height);

      // 生成一维码
      JsBarcode(barcodeCanvas, prescriptionNo, {
        format: "CODE128", // 一维码格式
        width: 1, // 条码宽度
        height: 20, // 条码高度
        displayValue: false // 是否显示条码下方的文本
      });
    },
    handleClick(tab) {
      this.queryParams.beginUpdateTime = undefined;
      this.queryParams.endUpdateTime = undefined;
      this.queryParams.beginTime = undefined;
      this.queryParams.endTime = undefined;
      this.dateRange = [];
      this.dateRange2 = [];
      if (tab.index == 0) {
        this.queryParams.currentStatusName = '待审核';
      } else if (tab.index == 1) {

        const today = new Date();
        const startOfDay = new Date(today.setHours(0, 0, 0, 0)); 
        const endOfDay = new Date(today.setHours(23, 59, 59, 999)); 


        this.queryParams.beginUpdateTime = formatDate(startOfDay);
        this.queryParams.endUpdateTime = formatDate(endOfDay);
        this.dateRange2 = [formatDate(startOfDay), formatDate(endOfDay)]; 
        this.queryParams.currentStatusName = '已审核';
      } else if (tab.index == 2) {
        this.queryParams.currentStatusName = '作废';
      } else if (tab.index == 3) {
        this.queryParams.currentStatusName = '药房作废';
      } else {
        this.queryParams.currentStatusName = '';
      }

      this.getList()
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
    onShowMore() {
      if (this.showMore) {
        this.showMore = false
      } else {
        this.showMore = true
      }
    },
    /** 查询处方详情列表 */
    getList() {
      this.loading = true;
      listPrescriptionDetail(this.queryParams).then(response => {
        this.prescriptionDetailList = response.rows;
        this.total = response.total;

        // 使用reduce一次性计算所有总和，减少遍历次数
        const {
          totalAmount,
          totalSum,
          djtotalAmount,
          tjtotalAmount,
          djtotalSum,
          bdjtotalSum
        } = response.rows.reduce((acc, item) => {
          const pairs = parseFloat(item.pairs || 0);
          const daijianPairs = parseFloat(item.daijianPairs || 0);

          const totalAmountItem = parseFloat(item.totalAmount || 0);
          const decoctMoney = parseFloat(item.decoctMoney || 0);
          const adjustMoney = parseFloat(item.adjustMoney || 0);

          return {
            totalAmount: acc.totalAmount + totalAmountItem,
            totalSum: acc.totalSum + pairs,
            djtotalAmount: acc.djtotalAmount + decoctMoney,
            tjtotalAmount: acc.tjtotalAmount + adjustMoney,
            djtotalSum: item.isdaijian === '1' ? acc.djtotalSum + daijianPairs : acc.djtotalSum,
            // bdjtotalSum: item.isdaijian !== '1' ? acc.bdjtotalSum + pairs : acc.bdjtotalSum
          };
        }, {
          totalAmount: 0,
          totalSum: 0,
          djtotalAmount: 0,
          tjtotalAmount: 0,
          djtotalSum: 0,
          bdjtotalSum: 0
        });

        // 一次性更新所有状态
        this.totalAmount = totalAmount;
        this.totalSum = totalSum;
        this.djtotalAmount = djtotalAmount;
        this.tjtotalAmount = tjtotalAmount;
        this.djtotalSum = djtotalSum;
        this.bdjtotalSum = totalSum - djtotalSum;

      }).finally(() => {
        this.loading = false;
      });
    },
    // 取消按钮
    cancel(type) {
      if (type == 1) {
        this.open = false;
        this.reset();
      } else {
        this.cancelOpen = false;
        this.examineFeedback = '';
        // this.form.examineFeedback = '';
      }
      // 移除键盘事件监听器
      if (this.keyboardEventListener) {
        document.removeEventListener('keydown', this.keyboardEventListener);
        this.keyboardEventListener = null;
      }
    },
    // 表单重置
    reset() {
      this.examineFeedback = '';
      this.form = {
        id: undefined,
        prescriptionNo: undefined,
        medicalRecordNo: undefined,
        hospitalName: undefined,
        patientName: undefined,
        patientAge: undefined,
        patientSex: undefined,
        doctorName: undefined,
        diagName: undefined,
        usemethod: undefined,
        deptName: undefined,
        pairs: undefined,
        frequency: undefined,
        processType: undefined,
        decoctionPlan: undefined,
        takeMode: undefined,
        usequantity: undefined,
        soakWater: undefined,
        soakTime: undefined,
        isdaijian: undefined,
        deliveryMode: undefined,
        drugsDataId: undefined,
        processStatusId: undefined,
        addressId: undefined,
        createBy: undefined,
        createTime: undefined,
        updateBy: undefined,
        updateTime: undefined,
        currentStatusName: undefined,
        prescriptionTime: undefined,
        prescriptionType: undefined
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
        this.queryParams.beginUpdateTime = this.dateRange2[0];
        this.queryParams.endUpdateTime = this.dateRange2[1];
      } else {
        this.queryParams.beginUpdateTime = undefined;
        this.queryParams.endUpdateTime = undefined;
      }
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {


      this.dateRange = [];
      this.dateRange2 = [];
      this.resetForm("queryForm");
      this.queryParams = {
        ...this.queryParams, // 保留其他可能存在的参数
        prescriptionNo:null,
        hospitalName: null,
        prescriptionStatus: null,
        prescriptionType: null,
        beginTime: null,
        endTime: null
      };
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
      this.selectionlist = selection;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加处方详情";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.PrescriptionDrugLoading = true;
      this.reset();

      const id = row.id || this.ids.join(',');

      // 并行请求处方详情和药品列表
      Promise.all([
        getPrescriptionDetail(id),
        kflistNewPrescriptionDrug({ pageNum: 1, pageSize: 50, prescriptionDetailId: id })
      ])
        .then(([detailResponse, drugResponse]) => {
          this.loading = false;
          this.form = detailResponse.data;
          this.open = true;
          this.title = "处方详情";
          // this.decoctMoney = 0;
          // this.adjustMoney = 0;
          this.ztotalMoney = 0;
          this.ztotalAmount = 0;
          this.PrescriptionDrugLoading = false;
          this.PrescriptionDrugList = drugResponse;

          if (this.PrescriptionDrugList.length > 0) {
            if (this.form && this.form.hospitalCode) {
              // this.decoctMoney = this.form.decoctMoney;
              // this.adjustMoney = this.form.adjustMoney;
              // this.form.decoctMoney = this.form.hospitalCode !== 'jxrmyy' 
              //     ? Number(this.form.decoctMoney * this.form.pairs).toFixed(2)
              //     : Number(this.form.decoctMoney);
              //     this.form.adjustMoney = this.form.hospitalCode !== 'jxrmyy' 
              //     ? Number(this.form.adjustMoney * this.form.pairs).toFixed(2) 
              //     : Number(this.form.adjustMoney);
              this.PrescriptionDrugList.forEach(item => {
                // item.drug_money = this.form.hospitalCode !== 'jxrmyy'
                //   ? Number(item.drug_money * this.form.pairs).toFixed(2)
                //   : Number(item.drug_money);
                this.ztotalAmount += Number(item.drug_amount * this.form.pairs); // 总数量
                this.ztotalMoney += Number(item.drug_money) * 100 / 100; // 总金额
              });
            }
          } else {
            this.$modal.msgError("请先完善二级药房药品入库！");
          }
        })
      // 在弹窗打开后添加键盘事件监听
      this.$nextTick(() => {
        if (!this.keyboardEventListener) {
          this.keyboardEventListener = this.handleKeyDown.bind(this);
          document.addEventListener('keydown', this.keyboardEventListener);
        }
      });
    },
    /** 提交按钮 */
    // submitForm1(num, text) {

    //   this.$refs["form"].validate(valid => {
    //     if (valid) {
    //       if (num == 0 && !this.examineFeedback) {
    //         this.$modal.msg("记录   请填写反馈记录!");
    //         return
    //       }
    //       if (num == 1) {
    //         let prescriptionDrugName = [];
    //         let noPassprescriptionDrugName = [];
    //         let noPassMoneyPrescriptionDrugName = [];
    //         for (let i = 0; i < this.PrescriptionDrugList.length; i++) {
    //           if ((Number(this.PrescriptionDrugList[i].drug_amount) * Number(this.form.pairs)) > Number(this.PrescriptionDrugList[i].kufangsl)) {
    //             prescriptionDrugName.push(this.PrescriptionDrugList[i].drug_name)
    //           }
    //           if (Number(this.PrescriptionDrugList[i].drug_selling_price) !== Number(this.PrescriptionDrugList[i].kufanglsj)) {
    //             noPassprescriptionDrugName.push(this.PrescriptionDrugList[i].drug_name)
    //           }
    //           /*               if(Number(this.PrescriptionDrugList[i].drug_money).toFixed(2) !== Number((Number(this.PrescriptionDrugList[i].drug_amount)) * Number(this.PrescriptionDrugList[i].kufanglsj)).toFixed(2)){
    //                           noPassMoneyPrescriptionDrugName.push(this.PrescriptionDrugList[i].drug_name)
    //                         } */
    //         }
    //         if (prescriptionDrugName.length != 0) {
    //           this.$modal.msgError("'" + prescriptionDrugName.join(',') + "' 的库存数量不足, 无法通过!");
    //           this.buttonLoading = false; // 重置按钮状态
    //           return
    //         }

    //         if (noPassprescriptionDrugName.length != 0) {
    //           this.$modal.msgError("'" + noPassprescriptionDrugName.join(',') + "' 的处方零售价与药房零售价不一致, 无法通过!");
    //           this.buttonLoading = false; // 重置按钮状态
    //           return
    //         }
    //         /*             if (noPassMoneyPrescriptionDrugName.length != 0) {
    //                       this.$modal.msgError("'" + noPassMoneyPrescriptionDrugName.join(',') + "' 的处方药品计算总价与药房计算总价不一致, 无法通过!");
    //                       return
    //                     } */
    //       }
    //       if (num == 2 && !this.examineFeedback) {
    //         this.$modal.msg("药房退药   反馈记录请填写退药原因!");
    //         this.form.realtimeStatus = text;
    //         this.buttonLoading = false; // 重置按钮状态
    //         return
    //       }
    //       this.form.examineFeedback = this.examineFeedback
    //       this.$modal.loading("正在审核，请稍等!")
    //       this.buttonLoading = true;
    //       this.form.currentStatusName = text;
    //       // this.form.decoctMoney=this.decoctMoney
    //       // this.form.adjustMoney=this.adjustMoney
    //       const { visDocsign, ...requestData } = this.form;

    //       if (this.form.id != null) {
    //         updatePrescriptionDetail(requestData).then(response => {
    //           this.$modal.msgSuccess("修改成功");
    //           this.open = false;
    //           this.cancelOpen = false;
    //           this.getList();
    //           this.$modal.closeLoading();
    //           if (num == 1) {
    //             // 延迟一点时间确保数据已更新
    //             // setTimeout(() => {
    //             //   // 打印抓药单
    //             //   this.handlePrescriptionNote('抓药单', '2');
    //             //   // this.testScreen('containerGrab','抓药单');
    //             //   this.getPrintRecord('containerGrab', true, '抓药单', '2');
    //             //     setTimeout(() => {
    //             //     // 打印处方笺
    //             //     this.handlePrescriptionNote('处方笺', '2');
    //             //     // this.testScreen('container','处方笺');
    //             //     this.getPrintRecord('container', true, '处方笺', '2');
    //             //       setTimeout(() => {
    //             //       // 打印服药单
    //             //       this.handlePrescriptionNote('服药单', '2');
    //             //       // this.testScreen('medication','服药单');
    //             //       this.getPrintRecord('medication', true, '服药单', '2');
    //             //       this.grab = false;
    //             //       this.cfOpen = false;
    //             //       this.cfOpen1 = false;
    //             //       this.cfOpen4 = false;
    //             //     }, 1000);
    //             //   }, 1000);
    //             // }, 1000);


    //             // 如果需要，也可以打印服药单内包装
    //             // this.handlePrescriptionNote('服药单内包装', '2');
    //             // this.getPrintRecord('medicationList', true, '服药单内包装', '2');

    //           }
    //           // if(num == 2){
    //           //   drugRepercussion(this.form).then(response => {
    //           //   })
    //           // }
    //         }).finally(() => {
    //           this.buttonLoading = false;
    //           this.$modal.closeLoading();
    //         });
    //       } else {
    //         addPrescriptionDetail(requestData).then(response => {
    //           this.$modal.msgSuccess("新增成功");
    //           this.open = false;
    //           this.cancelOpen = false;
    //           this.getList();
    //           this.$modal.closeLoading();
    //         }).finally(() => {
    //           this.buttonLoading = false;
    //           this.$modal.closeLoading();
    //         });
    //       }
    //     } else {
    //       // 表单验证失败时也需要重置按钮状态
    //       this.buttonLoading = false;
    //       return false;
    //     }
    //   });
    // },


    /** 提交按钮 */
    submitForm(num, text) {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (num == 0 && !this.examineFeedback) {
            this.$modal.msg("记录   请填写反馈记录!");
            return;
          }

          if (num == 1) {
            let prescriptionDrugName = [];
            let noPassprescriptionDrugName = [];
            let noPassMoneyPrescriptionDrugName = [];
            // 检查库存不足的药品
            for (let i = 0; i < this.PrescriptionDrugList.length; i++) {
              if ((Number(this.PrescriptionDrugList[i].drug_amount) * Number(this.form.pairs)) > Number(this.PrescriptionDrugList[i].kufangsl)) {
                prescriptionDrugName.push(this.PrescriptionDrugList[i].drug_name);
              }
              if (Number(this.PrescriptionDrugList[i].drug_selling_price) !== Number(this.PrescriptionDrugList[i].kufanglsj)) {
                noPassprescriptionDrugName.push(this.PrescriptionDrugList[i].drug_name);
              }
              // 集采药材判断集采库存
              if (['5', '6'].includes(this.PrescriptionDrugList[i].drug_type) && (Number(this.PrescriptionDrugList[i].drug_amount) * Number(this.form.pairs)) > Number(this.PrescriptionDrugList[i].purchaseAmount)) {
                noPassMoneyPrescriptionDrugName.push(this.PrescriptionDrugList[i].drug_name);
              }
            }
            if (noPassMoneyPrescriptionDrugName.length != 0) {
              this.$modal.msgError(this.form.hospitalName + "'" + noPassMoneyPrescriptionDrugName.join(',') + "' 的集采库存不足, 无法通过!");
              this.buttonLoading = false;
              return;
            }
            // 如果有库存不足的药品，显示确认对话框
            if (prescriptionDrugName.length != 0) {
              this.$modal.msgError("【库存预警】" + prescriptionDrugName.join(',') + "库存不足！, 请及时联系一级仓库负责人申领，避免影响业务!");
              this.buttonLoading = false;
              return;
              // this.$modal.confirm(`以下药品库存不足: '${prescriptionDrugName.join(',')}'，是否继续审核？`, "警告", {
              //   confirmButtonText: "继续",
              //   cancelButtonText: "取消",
              //   type: "warning"
              // }).then(() => {
              //   // 用户选择继续，检查其他条件
              //   if (noPassprescriptionDrugName.length != 0) {
              //     this.$modal.msgError("'" + noPassprescriptionDrugName.join(',') + "' 的处方零售价与药房零售价不一致, 无法通过!");
              //     this.buttonLoading = false;
              //     return;
              //   }
              //   // 继续执行提交逻辑
              //   this.proceedWithSubmission(num, text);
              // }).catch(() => {
              //   // 用户选择取消
              //   this.buttonLoading = false;
              // });
              // return; // 返回，等待用户确认
            }

            // 检查价格不一致的药品
            if (noPassprescriptionDrugName.length != 0) {
              this.$modal.msgError("'" + noPassprescriptionDrugName.join(',') + "' 的处方零售价与药房零售价不一致, 无法通过!");
              this.buttonLoading = false;
              return;
            }
          }

          if (num == 2 && !this.examineFeedback) {
            this.$modal.msg("药房退药   反馈记录请填写退药原因!");
            this.form.realtimeStatus = text;

            this.buttonLoading = false;
            return;
          }

          // 如果没有库存不足的问题，直接继续
          this.proceedWithSubmission(num, text);

        } else {
          this.buttonLoading = false;
          return false;
        }
      });
    },

    // 提交逻辑的公共部分
    proceedWithSubmission(num, text) {
      this.form.examineFeedback = this.examineFeedback;
      this.form.backType = this.backType;
      this.$modal.loading("正在审核，请稍等!");
      this.buttonLoading = true;
      this.form.currentStatusName = text;

      const { visDocsign, ...requestData } = this.form;

      if (this.form.id != null) {
        updatePrescriptionDetail(requestData).then(response => {
          this.$modal.msgSuccess("修改成功");
          this.open = false;
          this.cancelOpen = false;
          this.getList();
          this.$modal.closeLoading();
          // 打印逻辑可以放在这里或根据需要调用
        }).finally(() => {
          this.buttonLoading = false;
          this.$modal.closeLoading();
        });
      } else {
        addPrescriptionDetail(requestData).then(response => {
          this.$modal.msgSuccess("新增成功");
          this.open = false;
          this.cancelOpen = false;
          this.getList();
          this.$modal.closeLoading();
        }).finally(() => {
          this.buttonLoading = false;
          this.$modal.closeLoading();
        });
      }
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dec/prescriptionDetail/export', {
        ...this.queryParams
      }, `prescriptionDetail_${new Date().getTime()}.xlsx`)
    },
    testScreen(id, text) { // 保存
      html2canvas(document.getElementById(id), {
        useCORS: true
      }).then((canvas) => {
        // this.downLoadFile(`${this.form.patName}服务报告`, canvasImg);
        let a = document.createElement('a')
        a.href = canvas.toDataURL("image/png");
        a.download = `${this.form.patientName}` + text;
        let event = document.createEvent("MouseEvents")
        event.initMouseEvent("click", true, false, window, 0, 0, 0, 0, 0, false, false, false, false, 0, null)
        a.dispatchEvent(event)
      })
    },
    handlePrint(id, name) { // 打印
      this.handlePrintLodop(id, false, name)
    },
    getPrintRecord(id, type, name, status) { // 打印
      // 查询参数
      const PrintQueryParams = {
        pageNum: 1,
        pageSize: 10,
        code: name,
        prescriptionNo: this.form.prescriptionNo,
        printUser: undefined,
        printUserId: undefined,
      }
      this.printRecordLis = [];
      listPrintRecord(PrintQueryParams).then(response => {
        this.printRecordList = response.rows;
        if (response.total != 0) {
          this.$confirm('处方' + this.form.prescriptionNo + '的`' + name + '`已打印是否需要再次打印?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
            // 用户点击了确定
            if (status === '2') this.handlePrintLodop(id, type, name)
          }).catch(() => {
            this.grab = false;
            this.cfOpen = false;
            this.cfOpen1 = false;
            this.cfOpen4 = false;
            // 用户点击了取消
            this.$message({
              type: 'info',
              message: '已取消打印操作'
            });
          });
        } else {
          if (status === '2') this.handlePrintLodop(id, type, name)
        }
      });


    },
    // 打印
    handlePrintLodop(id, type, name) {

      const printElement = document.getElementById(id);
      // const printerName = id == 'medication' ?  'ZDesigner ZD888-203dpi ZPL' : 'HP Laser 101-105';
      this.dict.type.default_printer.forEach(item => {
        if (item.label == name) {
          this.printerName = item.value
        }
      });
      let contentId = ''
      let title = ''
      // 获取所有样式表
      let styles = '';
      for (let i = 0; i < document.styleSheets.length; i++) {
        try {
          const cssRules = document.styleSheets[i].cssRules || document.styleSheets[i].rules;
          for (let j = 0; j < cssRules.length; j++) {
            styles += cssRules[j].cssText;
          }
        } catch (e) {
          console.log('无法读取样式表', e);
        }
      }
      // 创建包含样式的内容
      const content = `
        <style>
          ${styles}
        </style>
        ${printElement.innerHTML}
      `;
      if (id === 'medication') {
        contentId = 'medication'
        title = '服药单'
      } else if (id === 'container') {
        contentId = 'container'
        title = '处方笺'
      } else if (id === 'containerGrab') {
        contentId = 'containerGrab'
        title = '抓药单'
      } else if (id === 'medicationList') {
        contentId = 'medicationList'
        title = '服药单内包装'
      }
      const printHeight = printElement.offsetHeight * 2.1 + (this.originalPrescriptionDrugList.length * 30); // 打印内容的高度
      // 加载LODOP
      loadLodop((LODOP) => {
        // 执行打印
        const result = printContent(printHeight, title, id === 'medication' || id === 'medicationList' ? printElement.innerHTML : content, this.printerName, type) // true表示静默打印
        if (result) {
          const form = {
            id: undefined,
            code: name,
            prescriptionNo: this.form.prescriptionNo,
            printUser: this.$store.state.user.name,
            printUserId: this.$store.state.user.id,
            peisongd: undefined,
            status: undefined,
            shangchuanBy: this.$store.state.user.name,
            shangchuanTime: this.formatDateToCustomString(new Date()),
            createTime: this.formatDateToCustomString(new Date()),
            createBy: this.$store.state.user.name,
          };
          addPrintRecord(form).then(response => {
            // 打印记录添加成功后的操作
          }).finally(() => {
            this.prescriptionDetailList.forEach(item => {
              if (item.prescriptionNo === this.form.prescriptionNo) {
                if (title === '抓药单') {
                  item.captured = String(Number(item.captured) + 1);
                } else if (title === '处方笺') {
                  item.prescription = String(Number(item.prescription) + 1);
                } else if (title === '服药单') {
                  item.medication = String(Number(item.medication) + 1);
                } else if (title === '服药单内包装') {
                  item.medicationList = String(Number(item.medicationList) + 1);
                }
              }
            });
          });

          this.$message.success('打印成功')
        } else {
          this.$message.error('打印失败')
        }
      })
      // printJS({
      //   printable: printElement,
      //   type: 'html',
      //   targetStyles: ["*"], // 使用dom的所有样式，很重要
      //   documentTitle:documentTitle,
      //   style: `        @page {
      //     size: portrait; /* 强制横向打印 */
      //     silent: true;
      //   }`,
      //   //解决字体样式失效的问题
      //   font_size: '',
      //   showModal: false, // 不显示打印对话框
      //   silent: true      // 静默打印
      // })
    },
    formatDateToCustomString(date) {
      const pad = (num) => num.toString().padStart(2, '0'); // 补零函数
      const year = date.getFullYear();
      const month = pad(date.getMonth() + 1); // 月份从 0 开始
      const day = pad(date.getDate());
      const hours = pad(date.getHours());
      const minutes = pad(date.getMinutes());
      const seconds = pad(date.getSeconds());

      return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
    },
    // 打印预处理函数
    handleBeforePrint(event) {
      const { type, printerName } = event.detail;

      // 这里可以添加打印预处理逻辑
      // console.log(`准备打印${type}，使用打印机：${printerName}`);

      // 如果您有浏览器扩展或本地服务，可以在这里发送消息
      if (window.chrome && window.chrome.runtime) {
        try {
          window.chrome.runtime.sendMessage({
            action: 'setPrinter',
            printer: printerName,
            documentType: type
          });
        } catch (error) {
          // console.error('无法与浏览器扩展通信:', error);
        }
      }

      // 如果您使用本地WebSocket服务，可以在这里发送消息
      if (this.printSocket && this.printSocket.readyState === WebSocket.OPEN) {
        this.printSocket.send(JSON.stringify({
          action: 'setPrinter',
          printer: printerName,
          documentType: type
        }));
      }
    },

    cellStayle(row) {
      if ((Number(row.row.drug_amount) * Number(this.form.pairs)) > Number(row.row.kufangsl)) {
        return "background-color : #f3cdcd";
      }
    },
    cellStayleBody(row) {
      if (this.activeName === 'second') {
        if (row.row.captured === '0' &&
          row.row.prescription === '0' &&
          row.row.medication === '0' &&
          row.row.internal === '0') {
          return 'background-color: #f3cdcd; padding: 5px 0px;';
        } else if (row.row.captured === '0') {
          return 'background-color: #f1e79e; padding: 5px 0px;';
        }
      }
      return 'padding: 5px 0px;';
    },
    getPrint() {
      const printElement = document.getElementById("detailPrint");
      printJS({
        printable: printElement,
        type: 'html',
        targetStyles: ["*"], // 使用dom的所有样式，很重要
        font_size: '',
        //解决字体样式失效的问题
        style: '@media print{@page { resolution: 203dpi; } #detailPrint{width: 850px;} table, th, td {border: 1px solid #606266;} th {padding: 10px 0;}td {padding: 8px 0;}}',
        // style: '@media print{@page { resolution: 203dpi; } table, th, td {border: 1px solid #dfe6ec;} th {padding: 10px 0;}td {padding: 3px 0;}}',
        //解决字体样式失效的问题
        scanStyles: false
      })
    },
    changeStatus(id) { //改变订单状态
      this.statusCursor = id;
    },
    getInfo() {
      listNewPrescriptionStatus({ pageNum: 1, pageSize: 200, prescriptionNo: this.form.prescriptionNo }).then(res => {
        this.statusCursor = 0;
        this.zycxOpen = true;
        this.statusList = res.rows.reverse();
      });
      listLuyouCX({ order_sn: this.form.prescriptionNo }).then(res => {
        this.wuliuList = res;
        this.apiResultData = JSON.parse(this.wuliuList.apiResultData);
        this.deliverySn = this.apiResultData.msgData.routeResps[0].mailNo;
        this.apiResultData.msgData.routeResps[0].routes.reverse()
      });
    },
  }
};
</script>
<style scoped>
.spdGoodsBatchs /deep/ .cell {
  padding: 0 !important;
  height: 100% !important;
  margin-top: 0 !important;
}

.spdGoodsBatchs /deep/ td,
th {
  padding: 0;
  height: 18px;
}

.rp {
  color: #606266;
  text-align: left;
  font-style: normal;
  font-size: 18px;
  margin: 10px 0 15px;
}

.center {
  align-items: center;
}

.row {
  display: flex;
  flex-direction: row;
  min-height: 25px;
}

.wrap {
  flex-wrap: wrap;
}

.marginbor {
  border-bottom: 1px solid #606266;
}

.medicationh {
  text-align: center;
  font-size: 23px;

}

.colors {
  line-height: 30px;
}

.isdaijian {
  font-size: 30px;
  margin-bottom: 10px;
  display: inline-block;
  margin-left: 100px;
}

.cspan {
  font-size: 16px;
  line-height: 30px;
}

.tspan {
  font-size: 16px;
  line-height: 24px;
}

#container {
  color: #000000;
  height: 1080px;
  padding: 20px;
  display: flex;
  flex-direction: column;
}

#medication {
  color: #000000;
  display: flex;
  flex-direction: column;
  font-size: medium;
  height: 400px;
  padding: 20px;
}

#containerGrab {
  color: #000000;
  height: auto;
  padding: 20px;
  display: flex;
  flex-direction: column;
}

.drugGrab {
  margin-bottom: 20px;
  position: relative;
  width: 100%;
  display: flex;
  flex-direction: row;
  justify-content: flex-start;
}

.drug {
  margin-bottom: 20px;
  position: relative;
  width: 31%;
  display: flex;
  flex-direction: row;
  justify-content: flex-start;
}

.column {
  display: flex;
  flex-direction: column;
}

.footer {
  /* border-top: 1px solid #606266; */
  margin-top: auto;
  /* 推动子元素到底部 */
  width: 100%;
  padding-bottom: 10px;
  font-size: 16px;
  /* position: absolute;
  bottom: 0;
  width: 100%; */
}

table,
th,
td {
  border: 1px solid #606266;
}

th {
  padding: 10px 0;
}

td {
  padding: 5px 0;
}

/* 中药代煎查询 */
.rowjaic {
  display: flex;
  align-items: center;
  background: #FFFFFF;
}

.contenttab {
  width: 50%;
  text-align: center;
}

.orderActive {
  font-size: 16px;
  font-weight: bold;
  color: #010101;
  border-bottom: 3px solid #010101;
  margin-bottom: -3px;
  line-height: 44px;
}

.paddrl {
  padding: 10px;
}

.orderNoActive {
  color: #BBBBBB;
  font-size: 16px;
}

.statusActive {
  color: #1890ff;
  font-size: 15px;
  border-bottom: 2px solid #1890ff;
  line-height: 40px;
  margin-bottom: -3px;
}

.statusNoActive {
  font-size: 15px;
  color: #BBBBBB;
}

.deliverySn {
  display: flex;
  justify-content: space-between;
  border-bottom: 1px solid #F1F1F1;
  padding: 20px;
  background: #FFFFFF;
  border-radius: 10px;
  margin-bottom: 10px;
}

.box2 {
  background: #fff;
  border-radius: 7px;
  padding: 3px 12px;
}

.box2 .flow {
  position: relative;
  overflow: hidden;
  margin: 15px 0;
}

.box2 .flow .item {
  margin-bottom: 20px;
  display: flex;
}

.box2 .flow .item .dot {
  width: 10px;
  height: 10px;
  background: #eff0f2;
  border-radius: 50%;
  position: relative;
  margin-right: 16px;
  margin-top: 4px;

}

.box2 .flow .item .title {
  color: #a5a5a5;
}

.box2 .flow .item .name {
  font-size: 0.75rem;
  margin-top: 3px;
  color: #707070;
}

.box2 .flow .item .time {
  font-size: 0.75rem;
  margin-top: 3px;
  color: #707070;
}

.box2 .flow .item:first-child {
  color: #1890ff;
}

.box2 .flow .item:first-child .title {
  color: #1890ff;
}

.box2 .flow .item:first-child .name {
  color: #1890ff;
}

.box2 .flow .item:first-child .time {
  color: #1890ff;
}

.box2 .flow .item:first-child .dot {
  background: #1890ff;
}

.box2 .flow .line {
  height: 100%;
  width: 1px;
  background: #eff0f2;
  position: absolute;
  left: 5px;
  z-index: 0;
}

.titles {
  color: #1890ff;
  margin-top: 3px;
}

.examinePass {
  font-weight: 600;
  font-size: 15px;
}

.renyuan {
  font-size: 13px;
  margin-left: 15px;
}

.title-container {
  display: flex;
  align-items: center;
  position: relative;
}

.code-container {
  position: absolute;
  left: 0;
  display: flex;
  align-items: center;
}

.title-container h2 {
  margin: 0 auto;
}

.underline {
  display: inline-block;
  width: 100px;
  /* 下划线长度 */
  border-bottom: 1px solid #000;
  /* 下划线样式 */
  margin-left: 5px;
  /* 与前面文本的间距 */
  margin-bottom: -5px;
}

.visDoc {
  width: 40px;
  height: 16px;
  border-width: 1px 0 1px 1px;
  border-style: solid;
  border-color: #e0e0e0;
  /* box-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1); */
}

.visDoc1 {
  width: 80px;
  height: 32px;
  border-width: 1px 0 1px 1px;
  border-style: solid;
  border-color: #e0e0e0;
  /* box-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1); */
}

.visDoc2 {
  width: 55px;
  height: 25px;
  border-width: 1px 0 1px 1px;
  border-style: solid;
  border-color: #e0e0e0;
  /* box-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1); */
}

.fuwudb {
  font-size: 16px;
  /* 增加基础字体大小 */
  padding-top: 30px;
}

.fuwudbRow {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  padding-bottom: 30px;
}

.fuwudb h2 {
  font-size: 25px;
  /* 增加标题字体大小 */
}

.fuwudb .cspan {
  font-size: 16px;
  /* 增加普通文本字体大小 */
}

.fuwudb b {
  font-size: 16px;
  /* 增加粗体文本字体大小 */
}

.qrcode {
  display: inline-block;
  width: 10px;
  height: 10px;
  margin-left: 10px;
}

.rowSpan {
  font-size: 16px;
}

.drug-container {
  display: flex;
  align-items: flex-start;
  width: 100%;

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

.spanFont {
  font-size: 25px;
}

.medicationList {
  text-align: center;
  font-size: 23px;

}

.dialog-header-actions {
  position: absolute;
  top: 40px;
  right: 50px;
  z-index: 2000;
}

:deep(.el-dialog__header) {
  padding-right: 100px;
}
</style>
