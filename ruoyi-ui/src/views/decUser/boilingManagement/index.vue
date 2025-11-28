<template>
  <div class="app-container">
    <el-tabs v-model="activeName" type="card" @tab-click="handleClick" :label="true">
      <el-tab-pane label="待煎煮" name="first"></el-tab-pane>
      <el-tab-pane label="待包装" name="second"></el-tab-pane>
    </el-tabs>
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="处方号" prop="prescriptionNo">
        <el-input v-model="queryParams.prescriptionNo" placeholder="请输入处方号" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <!-- <el-form-item label="医院名称" prop="hospitalName">
        <el-input v-model="queryParams.hospitalName" placeholder="请输入医院名称" clearable
          @keyup.enter.native="handleQuery" style="width: 150px;" />
      </el-form-item> -->
      <el-form-item label="医院名称" prop="hospitalName">
          <el-select v-model="queryParams.hospitalName" placeholder="请选择医院名称" clearable filterable style="width: 140px;" @change="handleQuery">
            <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
              :value="dict.label"></el-option>
          </el-select>
        </el-form-item>
      <el-form-item label="患者姓名" prop="patientName">
        <el-input v-model="queryParams.patientName" placeholder="请输入患者姓名" clearable @keyup.enter.native="handleQuery" style="width: 140px;" />
      </el-form-item>
      <el-form-item label="医生名称" prop="doctorName">
        <el-input v-model="queryParams.doctorName" placeholder="请输入医生名称" clearable @keyup.enter.native="handleQuery" style="width: 140px;" />
      </el-form-item>
      <el-form-item label="开方时间">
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
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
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
      <!-- <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-s-check"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['dec:prescriptionDetail:edit']"
        >审核</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['dec:prescriptionDetail:export']">导出</el-button>
      </el-col>
      <el-col :span="1.5" style="position: absolute;right: 100px;top: 5px;">
        处方总金额：{{ Number(totalAmount.toFixed(2)) }} 元
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="prescriptionDetailList" @selection-change="handleSelectionChange"
      :cell-style="{ padding: '5px 0' }" border>
      <!-- <el-table-column type="selection" width="55" align="center" /> -->
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="开方时间" align="center" prop="prescriptionTime" width="155" :show-overflow-tooltip="true" />
      <el-table-column label="医院名称" align="center" prop="hospitalName" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="患者姓名" align="center" prop="patientName" :show-overflow-tooltip="true" />
      <el-table-column label="患者年龄" align="center" prop="patientAge" :show-overflow-tooltip="true" />
      <el-table-column label="患者性别" align="center" prop="patientSex" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.patientSex" />
        </template>
      </el-table-column>
      <el-table-column label="处方号" align="center" prop="prescriptionNo" width="180" :show-overflow-tooltip="true" />
      <el-table-column label="处方状态" align="center" prop="realtimeStatus" :show-overflow-tooltip="true" width="110">
        <template slot-scope="scope">
          <!-- <span v-if="!scope.row.currentStatusName">否</span>
          <span v-else>{{ scope.row.currentStatusName }}</span> -->
          <span>{{ scope.row.realtimeStatus }}</span>
        </template>
      </el-table-column>
      <el-table-column label="设备名称" align="center" :show-overflow-tooltip="true">
        <template slot-scope="scope" v-if="scope.row.deviceDynamicData">
          <dict-tag :options="dict.type.device_commands" :value="scope.row.deviceDynamicData.device" />
        </template>
      </el-table-column>
      <el-table-column label="设备状态" align="center" :show-overflow-tooltip="true" width="110">
        <template slot-scope="scope" v-if="scope.row.deviceDynamicData">
          <dict-tag :options="dict.type.dec_status" :value="scope.row.deviceDynamicData.status" />
        </template>
      </el-table-column>
      <el-table-column label="当前温度(℃)" align="center" :show-overflow-tooltip="true" width="100">
        <template slot-scope="scope" v-if="scope.row.deviceDynamicData">
          <span>{{ scope.row.deviceDynamicData.temp }}</span>
        </template>
      </el-table-column>
      <el-table-column label="医生名称" align="center" prop="doctorName" :show-overflow-tooltip="true" />
      <el-table-column label="诊断名称" align="center" prop="diagName" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="用法说明" align="center" prop="usemethod" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="科室名称" align="center" prop="deptName" :show-overflow-tooltip="true" width="120" />
      <el-table-column label="加工类型" align="center" prop="processType" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_process_type" :value="scope.row.processType" />
        </template>
      </el-table-column>
      <el-table-column label="煎药方案" align="center" prop="decoctionPlan" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_decoction_plan" :value="scope.row.decoctionPlan" />
        </template>
      </el-table-column>
      <el-table-column label="服用方式" align="center" prop="takeMode" :show-overflow-tooltip="true" />
      <el-table-column label="每次用量" align="center" prop="usequantity" :show-overflow-tooltip="true" />
      <el-table-column label="用量单位" align="center" prop="useunit" :show-overflow-tooltip="true" />
      <el-table-column label="浸泡加水(ml)" align="center" prop="soakWater" width="100" :show-overflow-tooltip="true" />
      <el-table-column label="浸泡时间(分)" align="center" prop="soakTime" width="100" :show-overflow-tooltip="true" />
      <el-table-column label="是否代煎" align="center" prop="isdaijian" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_isdaijian" :value="scope.row.isdaijian" />
        </template>
      </el-table-column>
      <el-table-column label="配送方式" align="center" prop="deliveryMode" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dec_delivery_mode" :value="scope.row.deliveryMode" />
        </template>
      </el-table-column>
      <el-table-column label="副数" align="center" prop="pairs" :show-overflow-tooltip="true" />
      <el-table-column label="次数" align="center" prop="frequency" :show-overflow-tooltip="true" />
      <el-table-column label="手机号码" align="center" prop="patientPhone" width="120" :show-overflow-tooltip="true" />
      <el-table-column label="病历号" align="center" prop="medicalRecordNo" :show-overflow-tooltip="true" />
      <el-table-column label="反馈意见" align="center" prop="examineFeedback" :show-overflow-tooltip="true" width="220" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" @click="handleUpdate(scope.row, 1)" v-if="scope.row.deviceDynamicData">
            <span v-if="scope.row.deviceDynamicData.status == 'free' && scope.row.realtimeStatus == '煎煮中'">
              开始包装
            </span>
          </el-button>
          <el-button size="mini" type="text" @click="handleUpdate(scope.row, 1)"
            v-if="scope.row.isdaijian == 1 && scope.row.realtimeStatus == '泡药中'">开始煎煮</el-button>
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:prescriptionDetail:edit']">查看</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList"/>

    <!-- 添加或修改处方详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="101px" :inline="true" class="spanwidth">
        <el-form-item label="处方号:" prop="prescriptionNo">
          <span>{{ form.prescriptionNo }}</span>
        </el-form-item>
        <el-form-item label="病历号:" prop="medicalRecordNo">
          <span>{{ form.medicalRecordNo }}</span>
        </el-form-item>
        <el-form-item label="医院名称:" prop="hospitalName">
          <span>{{ form.hospitalName }}</span>
        </el-form-item>
        <el-form-item label="患者姓名:" prop="patientName">
          <span>{{ form.patientName }}</span>
        </el-form-item>
        <el-form-item label="患者年龄:" prop="patientAge">
          <span>{{ form.patientAge }}</span>
        </el-form-item>
        <el-form-item label="医生名称:" prop="doctorName">
          <span>{{ form.doctorName }}</span>
        </el-form-item>
        <el-form-item label="诊断名称:" prop="diagName">
          <span>{{ form.diagName }}</span>
        </el-form-item>
        <el-form-item label="用法说明:" prop="usemethod">
          <span>{{ form.usemethod }}</span>
        </el-form-item>
        <el-form-item label="科室名称:" prop="deptName">
          <span>{{ form.deptName }}</span>
        </el-form-item>
        <el-form-item label="副数:" prop="pairs">
          <span>{{ form.pairs }}</span>
        </el-form-item>
        <el-form-item label="次数:" prop="frequency">
          <span>{{ form.frequency }}</span>
        </el-form-item>
        <el-form-item label="煎药方案:" prop="decoctionPlan">
          <span><dict-tag :options="dict.type.dec_decoction_plan" :value="form.decoctionPlan" /></span>
        </el-form-item>
        <el-form-item label="服用方式:" prop="takeMode">
          <span>{{ form.takeMode }}</span>
        </el-form-item>
        <el-form-item label="每次用量:" prop="usequantity">
          <span>{{ form.usequantity }}</span>
        </el-form-item>
        <el-form-item label="每次用量单位:" prop="useunit">
          <span>{{ form.useunit }}</span>
        </el-form-item>
        <el-form-item label="浸泡加水(ml):" prop="soakWater">
          <span>{{ form.soakWater }}</span>
        </el-form-item>
        <el-form-item label="浸泡时间(分):" prop="soakTime">
          <span>{{ form.soakTime }}</span>
        </el-form-item>
        <el-form-item label="是否代煎:" prop="isdaijian">
          <span><dict-tag :options="dict.type.dec_isdaijian" :value="form.isdaijian" /></span>
        </el-form-item>
        <el-form-item label="配送方式:" prop="deliveryMode">
          <span><dict-tag :options="dict.type.dec_delivery_mode" :value="form.deliveryMode" /></span>
        </el-form-item>
        <el-form-item label="反馈意见:" prop="examineFeedback">
          <span>{{ form.examineFeedback }}</span>
        </el-form-item>
      </el-form>
      <el-table v-loading="PrescriptionDrugLoading" :data="PrescriptionDrugList" :cell-style="{ padding: '5px 0' }" border
        class="spdGoodsBatchs">
        <!-- <el-table-column label="药品名称" align="center" prop="drugName" width="200" />
        <el-table-column label="药品规格" align="center" prop="drugSpecifications" />
        <el-table-column label="药品单位" align="center" prop="drugUnit" />
        <el-table-column label="成本单价" align="center" prop="drugSechengPrice" />
        <el-table-column label="零售单价" align="center" prop="drugSellingPrice" />
        <el-table-column label="药品数量" align="center" prop="drugAmount" :show-overflow-tooltip="true">
          <template slot-scope="scope">
            <span>{{ Number(scope.row.drugAmount) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="总价" align="center" prop="drugMoney" /> -->
        <el-table-column label="药品名称" align="center" prop="drug_name" width="220" />
        <el-table-column label="药品规格" align="center" prop="drug_specifications" />
        <el-table-column label="药品单位" align="center" prop="drug_unit" />
        <el-table-column label="成本单价" align="center" prop="drug_secheng_price" />
        <el-table-column label="零售单价" align="center" prop="drug_selling_price" />
        <el-table-column label="药品数量" align="center" prop="drug_amount">
          <template slot-scope="scope">
            <span>{{ Number(scope.row.drug_amount) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="总价" align="center" prop="drug_money" />
      </el-table>
      <div slot="footer" class="dialog-footer">
        <span v-if="form.deviceDynamicData" style="display: inline-block;margin-right: 10px;">
          <el-button :loading="buttonLoading" type="primary" @click="handStatus(form, 1)"
            v-if="form.deviceDynamicData.status == 'free' && form.realtimeStatus == '煎煮中'">
            开始包装
          </el-button>
        </span>
        <el-button :loading="buttonLoading" type="primary" @click="handStatus(form, 0)"
          v-if="form.isdaijian == 1 && form.realtimeStatus == '泡药中'">开始煎煮</el-button>
        <!-- <el-button :loading="buttonLoading" type="primary" @click="submitForm(1)">通 过</el-button>
        <el-button :loading="buttonLoading" type="danger" @click="submitForm(0)">驳 回</el-button> -->
        <el-button :loading="buttonLoading" type="primary" @click="handlePrescriptionNote" plain>处方笺</el-button>
        <el-button :loading="buttonLoading" type="primary" @click="handleProcessingMedication" plain>服药单</el-button>
        <el-button @click="cancel">关 闭</el-button>
      </div>
    </el-dialog>
    <el-dialog :title="jianzhuTitle" :visible.sync="shebeiOpen" width="850px" append-to-body>
      <el-form ref="shebeiForm" :model="shebeiForm" :rules="shebeiRules" label-width="116px" size="small" :inline="true"
        class="shebei">
        <el-form-item label="设备ID" prop="device">
          <el-input v-model="shebeiForm.device" placeholder="请输入设备ID" disabled />
        </el-form-item>
        <el-form-item label="设备名称" prop="name">
          <el-select v-model="shebeiForm.name" placeholder="请选择设备名称" style="width: 270px">
            <!--            <el-option
              v-for="dict in dict.type.device_commands"
              :key="dict.value"
              :label="dict.label"
              :value="dict.label"
              @click.native="commandsSelectChange(dict)"
            ></el-option>-->
            <el-option v-for="list in freeDeviceListData" :key="list.id" :label="list.name" :value="list.name"
              @click.native="commandsSelectChange(list)">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="设备IP地址" prop="ip">
          <el-input v-model="shebeiForm.ip" placeholder="请输入设备ID" disabled />
        </el-form-item>
        <el-form-item label="待发送指令" prop="command">
          <el-select v-model="shebeiForm.command" placeholder="请选择待发送指令" style="width: 270px" disabled>
            <el-option v-for="dict in dict.type.dec_command" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="一段温度(℃)" prop="p1Temp" v-if="statusNum == 0">
          <el-input-number style="width: 270px" :min="0" :precision="0" v-model="shebeiForm.p1Temp"
            placeholder="请输入一段温度，单位为摄氏度" />
        </el-form-item>
        <el-form-item label="一段时间(分)" prop="p1Time" v-if="statusNum == 0">
          <el-input-number style="width: 270px" :min="0" :precision="0" v-model="shebeiForm.p1Time"
            placeholder="请输入一段时间，单位为分钟，允许为空" />
        </el-form-item>
        <el-form-item label="二段温度(℃)" prop="p2Temp" v-if="statusNum == 0">
          <el-input-number style="width: 270px" :min="0" :precision="0" v-model="shebeiForm.p2Temp"
            placeholder="请输入二段温度，单位为摄氏度" />
        </el-form-item>
        <el-form-item label="二段时间(分)" prop="p2Time" v-if="statusNum == 0">
          <el-input-number style="width: 270px" :min="0" :precision="0" v-model="shebeiForm.p2Time"
            placeholder="请输入二段时间，单位为分钟，允许为空" />
        </el-form-item>
        <el-form-item label="三段温度(℃)" prop="p3Temp" v-if="statusNum == 0">
          <el-input-number style="width: 270px" :min="0" :precision="0" v-model="shebeiForm.p3Temp"
            placeholder="请输入三段温度，单位为摄氏度" />
        </el-form-item>
        <el-form-item label="三段时间(分)" prop="p3Time" v-if="statusNum == 0">
          <el-input-number style="width: 270px" :min="0" :precision="0" v-model="shebeiForm.p3Time"
            placeholder="请输入三段时间，单位为分钟" />
        </el-form-item>
        <el-form-item label="包装袋数(个)" prop="packPacket" v-if="statusNum == 1">
          <el-input-number style="width: 270px" :min="0" :precision="0" v-model="shebeiForm.packPacket"
            placeholder="请输入包装袋数，单位为个" />
        </el-form-item>
        <el-form-item label="包装容量(ml/g)" prop="packVolume" v-if="statusNum == 1">
          <el-input-number style="width: 270px" :min="0" :precision="0" v-model="shebeiForm.packVolume"
            placeholder="请输入包装容量，单位为毫升或克" />
        </el-form-item>
        <el-form-item label="备注说明" prop="remark">
          <el-input v-model="shebeiForm.remark" placeholder="请输入备注说明" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="shebeiLoading" type="primary" @click="submitshebeiForm">确 定</el-button>
        <el-button @click="shebeiCancel(1)">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- 处方笺 -->
    <el-dialog :title="title" :visible.sync="cfOpen" width="800px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="el-icon-download" size="mini"
            @click="handlePrint('container')">打印</el-button>
          <el-button type="warning" plain icon="el-icon-download" size="mini"
            @click="testScreen('container', '处方笺')">保存</el-button>
        </el-col>
      </el-row>
      <div id="container">
        <div style="width: 100%;">
          <el-row class="fuwudb">
            <div
              style="display: flex; justify-content: space-between; align-items: center; width: 100%; padding-bottom: 30px;">
              <el-row>
                <el-col :span="6"><qrcode-vue :text="form.prescriptionNo" :size="60"
                    style="display: inline-block;"></qrcode-vue></el-col>
                <el-col :span="14">
                  <h2 style="margin: 10px; display: flex; align-items: center;">
                    {{ form.hospitalName }}
                    <dict-tag :options="dict.type.dec_prescription_type" :value="form.prescriptionType" />处方笺
                  </h2>
                </el-col>
                <el-col :span="4"> <canvas ref="barcodeCanvas"
                    style="display: inline-block; width: 200px;"></canvas></el-col>
              </el-row>
            </div>
            <el-row class="colors marginbor" style="padding-bottom: 2px;" :gutter="6">
              <el-col :span="4">姓名：{{ form.patientName }}</el-col>
              <el-col :span="3">
                <span style="display: flex; align-items: center;">
                  性别：<dict-tag :options="dict.type.sys_user_sex" :value="form.patientSex"
                    style="margin-left: 2px;" />
                </span>
              </el-col>
              <el-col :span="3">年龄：{{ form.patientAge }}</el-col>
              <el-col :span="7">处方号：{{ form.prescriptionNo }}</el-col>
              <el-col :span="7">日期：{{ form.prescriptionTime }}</el-col>
            </el-row>
            <el-row class="colors" style="padding-top: 2px;">
              <el-col :span="10">科室：{{ form.deptName }}</el-col>
              <el-col :span="14">付数：{{ form.pairs }}</el-col>
            </el-row>
            <el-row class="colors">
              <el-col :span="10">中医诊断：{{ form.diagName }}</el-col>
              <el-col :span="14">西医诊断：{{ form.wesDiagName }}</el-col>
            </el-row>
            <el-row class="colors" style="padding-bottom: 2px;">
              <el-col :span="24">地址：{{ form.addressId }}</el-col>
            </el-row>
            <el-row class="colors marginbor" style="padding-bottom: 2px;">
              <el-col :span="24">手机：{{ form.patientPhone }}</el-col>
            </el-row>
          </el-row>
          <el-row>
            <el-row>
              <div class="rp">Rp</div>
              <div class="row wrap">
                <div class="row drug" v-for="(item, index) in PrescriptionDrugList" :key="index">
                  <div class="column center end left">
                    <div class="xj">{{ item.usage }}</div>
                    <div class="drug-container" style="display: flex; align-items: flex-start;">
                      <span class="rowSpan">{{ item.drug_name }}</span>
                      <div style="position: relative; margin: 0 1px;">
                        <div style="position: absolute; top: -10px; font-size: 12px;">
                          <!-- <div v-if="item.remarks" style="display: inline-block;">{{ item.remarks }}</div> -->
                          <div v-if="item.remarks" style="display: inline-block;width: 200px;">{{ item.remarks }}</div>
                          <div :style="{ 'margin-top': item.remarks ? '13px' : '28px' }"
                            v-if="item.vis_docsign_flag == 0">
                            <img :src="`data:image/png;base64,${form.visDocsign}`" class="visDoc" />
                          </div>
                        </div>
                      </div>
                      <span class="rowSpan"
                        :style="{ 'margin-left': (item.remarks || item.vis_docsign_flag == 0) ? '25px' : '5px' }">{{
                          Number(item.drug_amount) }}g</span>
                    </div>
                  </div>
                </div>
              </div>
            </el-row>
          </el-row>
        </div>
        <div class="footer">
          <el-row class="colors">
            <el-col :span="14">付数：{{ form.pairs }}</el-col>
            <el-col :span="10">频次：{{ form.frequency }}</el-col>
          </el-row>
          <el-row class="colors marginbor">
            <el-col :span="24">用法：{{ form.usemethod }}</el-col>
          </el-row>
          <el-row class="colors" style="padding-top: 2px;">
            <el-col :span="8">医师：<span class="underline">{{ form.doctorName }}</span></el-col>
            <el-col :span="8">审核：<span class="underline"></span></el-col>
            <el-col :span="8">金额：{{ form.totalAmount }}</el-col>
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
    <!-- 服药单 -->
    <el-dialog title="服药单" :visible.sync="cfOpen1" width="220px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="el-icon-download" size="mini"
            @click="handlePrint('medication')">打印</el-button>
          <el-button type="warning" plain icon="el-icon-download" size="mini"
            @click="testScreen('medication', '服药单')">保存</el-button>
        </el-col>
      </el-row>
      <div id="medication">
        <div style="width: 100%;">
          <el-row>
            <h2 style="text-align: center; font-size: 13px;" class="marginbor">金乡县人民医院服药单</h2>
            <el-row>
              <el-col :span="12"><span class="cspan">姓名：{{ form.patientName }}</span></el-col>
              <!-- <el-col :span="12"><span class="cspan">科室：{{ form.deptName }}</span></el-col> -->
              <!-- <el-col :span="16">
                <span class="cspan">姓名：{{ form.patientName }}</span>
                <br />
                <span class="cspan">科室：{{ form.deptName }}</span>
              </el-col> -->
              <!-- <el-col :span="8" style="text-align: right;">
                <qrcode-vue :text="form.prescriptionNo" :size="50" style="display: inline-block;"></qrcode-vue>
              </el-col> -->
            </el-row>
            <el-row>
              <el-col :span="24"><span class="cspan">科室：{{ form.deptName }}</span></el-col>
            </el-row>
            <el-row>
              <el-col :span="24"><span class="cspan">用法：{{ form.usemethod }}</span></el-col>
            </el-row>
            <el-row>
              <el-col :span="12"><span class="cspan">付数：</span><b>{{ form.pairs }}</b></el-col>
              <el-col :span="12"><span><dict-tag :options="dict.type.dec_isdaijian"
                    :value="form.isdaijian" /></span></el-col>
            </el-row>
            <el-row>
              <el-col :span="12"><span class="cspan">频率：{{ form.frequency }}</span></el-col>
              <!-- <el-col :span="12"><span class="cspan">用量：{{ form.usequantity }}</span></el-col> -->
            </el-row>
            <el-row>
              <el-col :span="12"><span class="cspan">备注：{{ form.remark }}</span></el-col>
            </el-row>
            <!-- <el-row  >
              <el-col :span="12"><span class="cspan">浸泡加水：{{ form.soakWater }} </span></el-col>
              <el-col :span="12"><span class="cspan">浸泡时间：{{ form.soakTime }} </span></el-col>
            </el-row> -->
            <el-row>
              <el-col :span="24"><span class="cspan">处方号：{{ form.prescriptionNo }}</span></el-col>
              <el-col :span="24"><span class="cspan">日期：{{ form.prescriptionTime }}</span></el-col>
            </el-row>
            <qrcode-vue :text="form.prescriptionNo" :size="70" style="display: inline-block;"></qrcode-vue>
          </el-row>
        </div>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {
  listPrescriptionDetail,
  getPrescriptionDetail,
  delPrescriptionDetail,
  addPrescriptionDetail,
  updatePrescriptionDetail,
  kflistNewPrescriptionDrug,
  updateDecoctStatus
} from '@/api/decUser/prescriptionDetail'
import { addDeviceCommands, freeDeviceList, freeJYJList } from '@/api/dec/deviceCommands'
import moment from "moment"; // 日期选择
// 引入 qrcode.js 库
import QRCode from 'qrcode.js'
import QrcodeVue from 'vue-qrcode-component'
import JsBarcode from 'jsbarcode'
import printJS from 'print-js'
export default {
  name: "PrescriptionDetail",
  dicts: ['dec_isdaijian', 'dec_delivery_mode', 'sys_user_sex', 'dec_prescription_type',
    'dec_decoction_plan', 'dec_process_type', 'device_commands', 'dec_command', 'dec_status', 'device_compare','hospital_dict'],
  components: {
    QrcodeVue
  },
  data() {
    return {
      cfOpen: false, // 处方笺是否显示
      cfOpen1: false, // 服药单是否显示
      activeName: 'first', // tab切换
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
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        prescriptionNo: undefined,
        hospitalName: undefined,
        patientName: undefined,
        doctorName: undefined,
        realtimeStatus: '泡药中'
      },
      // 表单参数
      form: {},
      // 表单校验
      // rules: {
      //   id: [
      //     { required: true, message: "不能为空", trigger: "blur" }
      //   ],
      //   prescriptionNo: [
      //     { required: true, message: "处方号不能为空", trigger: "blur" }
      //   ],
      //   medicalRecordNo: [
      //     { required: true, message: "病历号不能为空", trigger: "blur" }
      //   ],
      //   hospitalName: [
      //     { required: true, message: "医院名称不能为空", trigger: "blur" }
      //   ],
      //   patientName: [
      //     { required: true, message: "患者姓名不能为空", trigger: "blur" }
      //   ],
      //   patientAge: [
      //     { required: true, message: "患者年龄	不能为空", trigger: "blur" }
      //   ],
      //   patientSex: [
      //     { required: true, message: "患者性别	不能为空", trigger: "change" }
      //   ],
      //   doctorName: [
      //     { required: true, message: "医生名称不能为空", trigger: "blur" }
      //   ],
      //   diagName: [
      //     { required: true, message: "诊断名称不能为空", trigger: "blur" }
      //   ],
      //   usemethod: [
      //     { required: true, message: "用法说明不能为空", trigger: "blur" }
      //   ],
      //   deptName: [
      //     { required: true, message: "科室名称不能为空", trigger: "blur" }
      //   ],
      //   pairs: [
      //     { required: true, message: "副数不能为空", trigger: "blur" }
      //   ],
      //   frequency: [
      //     { required: true, message: "次数不能为空", trigger: "blur" }
      //   ],
      //   processType: [
      //     { required: true, message: "加工类型	汤药、制丸等不能为空", trigger: "change" }
      //   ],
      //   decoctionPlan: [
      //     { required: true, message: "煎药方案	普煎等不能为空", trigger: "blur" }
      //   ],
      //   takeMode: [
      //     { required: true, message: "服用方式	内服、外用不能为空", trigger: "blur" }
      //   ],
      //   usequantity: [
      //     { required: true, message: "每次用量不能为空", trigger: "blur" }
      //   ],
      //   useunit: [
      //     { required: true, message: "每次用量单位不能为空", trigger: "blur" }
      //   ],
      //   soakWater: [
      //     { required: true, message: "浸泡加水(ml)	不能为空", trigger: "blur" }
      //   ],
      //   soakTime: [
      //     { required: true, message: "浸泡时间(分)不能为空", trigger: "blur" }
      //   ],
      //   isdaijian: [
      //     { required: true, message: "是否代煎	不能为空", trigger: "blur" }
      //   ],
      //   deliveryMode: [
      //     { required: true, message: "配送方式	快递、自取不能为空", trigger: "blur" }
      //   ],
      //   drugsDataId: [
      //     { required: true, message: "药品数据集id不能为空", trigger: "blur" }
      //   ],
      //   processStatusId: [
      //     { required: true, message: "流程状态id不能为空", trigger: "blur" }
      //   ],
      //   addressId: [
      //     { required: true, message: "物流地址id不能为空", trigger: "blur" }
      //   ],
      // },
      rules: {},
      PrescriptionDrugLoading: true,
      PrescriptionDrugList: [], // 处方列表
      isjianzhu: null,
      shebeiOpen: false, // 是否显示煎煮设备
      freeDeviceListData: [],
      deviceType: undefined,
      deviceId: undefined,
      shebeiForm: {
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
        prescriptionId: undefined,
        prescriptionNo: undefined
      },
      shebeiRules: {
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
          { required: true, message: "待发送指令不能为空", trigger: "blur" }
        ],
        // p1Temp: [
        //   { required: true, message: "一段温度，单位为摄氏度不能为空", trigger: "blur" }
        // ],
        // p1Time: [
        //   { required: true, message: "一段时间，单位为分钟，允许为空不能为空", trigger: "blur" }
        // ],
        // p2Temp: [
        //   { required: true, message: "二段温度，单位为摄氏度不能为空", trigger: "blur" }
        // ],
        // p2Time: [
        //   { required: true, message: "二段时间，单位为分钟，允许为空不能为空", trigger: "blur" }
        // ],
        // p3Temp: [
        //   { required: true, message: "三段温度，单位为摄氏度不能为空", trigger: "blur" }
        // ],
        // p3Time: [
        //   { required: true, message: "三段时间，单位为分钟不能为空", trigger: "blur" }
        // ],
        // packPacket: [
        //   { required: true, message: "包装袋数，单位为个不能为空", trigger: "blur" }
        // ],
        // packVolume: [
        //   { required: true, message: "包装容量，单位为毫升或克不能为空", trigger: "blur" }
        // ],
        // makeTime: [
        //   { required: true, message: "指令创建时间，格式为YYYY-MM-DD HH:MM:SS不能为空", trigger: "blur" }
        // ],
        // remark: [
        //   { required: true, message: "备注说明不能为空", trigger: "blur" }
        // ]
      },
      shebeiLoading: false,
      statusNum: undefined, // 煎煮设备状态
      jianzhuTitle: undefined,
      // 日期范围
      dateRange: [],
      totalAmount: 0, // 处方总价
    };
  },
  created() {
    this.getList();
  },
  methods: {
    // 点击处方笺按钮的处理函数
    handlePrescriptionNote() {
      this.cfOpen = true;
      // 使用 $nextTick 确保弹窗渲染完成后再生成二维码
      this.$nextTick(() => {
        this.generateBarcode();
      });
    },
    // 点击服药单按钮的处理函数
    handleProcessingMedication() {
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
    testScreen(id, text) { // 保存图片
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
    handlePrint(id) { // 打印图片
      const printElement = document.getElementById(id);
      printJS({
        printable: printElement,
        type: 'html',
        targetStyles: ["*"], // 使用dom的所有样式，很重要
        scanStyles: true, // 添加此参数扫描所有样式
        // style: '@page {zoom :34% } ',
        //解决字体样式失效的问题
        font_size: ''
      })
    },
    handleClick(tab) {
      if (tab.index == 0) {
        this.queryParams.realtimeStatus = '泡药中';
      } else if (tab.index == 1) {
        this.queryParams.realtimeStatus = '煎煮中';
      } else {
        this.queryParams.realtimeStatus = '';
      }
      this.getList()
    },
    /** 查询处方详情列表 */
    getList() {
      this.loading = true;
      listPrescriptionDetail(this.queryParams).then(response => {
        this.prescriptionDetailList = response.rows;
        this.total = response.total;
        this.totalAmount = 0;
        this.loading = false;
        this.prescriptionDetailList.forEach(item => {
            this.totalAmount += parseFloat(item.totalAmount || 0);
          });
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
        useunit: undefined,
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
        updateTime: undefined
      };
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加处方详情";
    },
    /** 修改按钮操作 */
    handleUpdate(row, isjianzhu) {
      // this.loading = true;
      this.PrescriptionDrugLoading = true;
      this.reset();
      this.isjianzhu = isjianzhu;
      const id = row.id || this.ids.join(',')
      this.form = row;
      this.open = true;
      this.title = "处方详情";
      // getPrescriptionDetail(id).then(response => {
      //   this.loading = false;
      //   this.form = response.data;
      //   this.open = true;
      //   this.title = "处方详情";
      // });
      kflistNewPrescriptionDrug({ pageNum: 1, pageSize: 50, prescriptionDetailId: id }).then(response => {
        this.PrescriptionDrugLoading = false;
        this.PrescriptionDrugList = response;
      });
    },
    /** 提交按钮 */
    /*     submitForm(num) {
          this.$refs["form"].validate(valid => {
            if (valid) {
              if (num == 0 && !this.form.examineFeedback) {
                this.$modal.msg("驳回请填写反馈意见!");
                return
              }
              this.buttonLoading = true;
              if (this.form.id != null) {
                updatePrescriptionDetail(this.form).then(response => {
                  this.$modal.msgSuccess("修改成功");
                  this.open = false;
                  this.getList();
                }).finally(() => {
                  this.buttonLoading = false;
                });
              } else {
                addPrescriptionDetail(this.form).then(response => {
                  this.$modal.msgSuccess("新增成功");
                  this.open = false;
                  this.getList();
                }).finally(() => {
                  this.buttonLoading = false;
                });
              }
            }
          });
        }, */
    /** 导出按钮操作 */
    handleExport() {
      this.download('dec/prescriptionDetail/export', {
        ...this.queryParams
      }, `prescriptionDetail_${new Date().getTime()}.xlsx`)
    },
    handStatus(row, num) {
      this.shebeiCancel()
      let that = this;
      this.shebeiLoading = false;
      this.shebeiOpen = true;
      this.shebeiForm.prescriptionId = row.id;
      this.shebeiForm.prescriptionNo = row.prescriptionNo;
      this.statusNum = num;
      if (num == 0) {
        this.shebeiForm.command = 'startHeat';
        this.jianzhuTitle = '选择煎煮设备信息';
        this.deviceType = 'JYJ'
        this.deviceId = ''
        this.handleFreeDeviceList();
      } else {
        this.shebeiForm.command = 'startPack';
        this.jianzhuTitle = '选择包装设备信息';
        this.deviceType = 'BZJ'
        this.deviceId = row.deviceDynamicData.device
        this.handleFreeDeviceList();
      }
      return
      this.$modal.confirm('请确认是否开始煎煮？').then(function () {
        console.log("开始煎煮11111111")
        // row.currentStatusName = '煎药开始';
        // return updatePrescriptionDetail(row);
      }).then(() => {
        // that.open = false;
        this.buttonLoading = false;
        this.shebeiOpen = true;
        that.$modal.msgSuccess('开始煎煮');
        that.getList()
      }).catch(function () {
        that.$modal.msg('已取消操作');
      });
    },
    handleFreeDeviceList() {//获取空闲机列表
      freeDeviceList({ deviceType: this.deviceType, deviceId: this.deviceId }).then(response => {
        this.freeDeviceListData = response;
      }).error(() => {
        this.$modal.msgError("获取空闲煎药机列表失败，联系管理员！")
      });
    },
    commandsSelectChange(list) {
      console.log("设备列表", list)
      this.shebeiForm.id = list.id;
      this.shebeiForm.ip = list.ip;
      this.shebeiForm.device = list.device;
      this.shebeiForm.name = list.name;
      this.shebeiForm.p1Temp = list.p1Temp != null ? list.p1Temp : undefined;
      this.shebeiForm.p1Time = list.p1Time != null ? list.p1Time : undefined;
      this.shebeiForm.p2Temp = list.p2Temp != null ? list.p2Temp : undefined;
      this.shebeiForm.p2Time = list.p2Time != null ? list.p2Time : undefined;
      this.shebeiForm.p3Temp = list.p3Temp != null ? list.p3Temp : undefined;
      this.shebeiForm.p3Time = list.p3Time != null ? list.p3Time : undefined;
      this.shebeiForm.packVolume = list.packVolume != null ? list.packVolume : undefined;
      this.shebeiForm.packPacket = list.packPacket != null ? list.packPacket : undefined;
      this.shebeiForm.prescriptionNo = this.form.prescriptionNo;
    },
    submitshebeiForm() { // 确定设备信息
      this.$refs["shebeiForm"].validate(valid => {
        if (valid) {
          this.shebeiLoading = true;
          this.form.deviceCommandsBo = this.shebeiForm;
          const { visDocsign, ...requestData } = this.form;
          updateDecoctStatus(requestData).then(response => {
            this.shebeiLoading = false;
            this.$modal.msgSuccess("执行成功");
            this.open = false;
            this.shebeiOpen = false;
            this.getList();
          }).finally(() => {
            this.shebeiLoading = false;
          });
        }
      });
    },
    shebeiCancel(num) { // 关闭选择设备弹窗
      this.shebeiForm = {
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
        prescriptionId: undefined,
        prescriptionNo: undefined
      }
      if (num == 1) {
        this.shebeiOpen = false;
      }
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
  width: 208px;
}

/* 选择设备信息 */
.shebei /deep/ .el-form-item__content {
  width: 270px;
}

/* 处方笺样式 */
#container {
  color: #000000;
  height: 1080px;
  padding: 20px;
  display: flex;
  flex-direction: column;
}

.marginbor {
  border-bottom: 1px solid #606266;
}

.colors {
  line-height: 30px;
}

.cspan {
  font-size: 10px;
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
}

.wrap {
  flex-wrap: wrap;
}

#medication {
  color: #000000;
  display: flex;
  flex-direction: column;
  font-size: medium;
}

.drug {
  margin-bottom: 20px;
  position: relative;
  width: 30%;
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
  padding-bottom: 10px;
  width: 100%;
  font-size: 16px;
  /* position: absolute;
  bottom: 0;
  width: 100%; */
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

.fuwudb {
  font-size: 16px;
  /* 增加基础字体大小 */
  padding-top: 30px;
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

.rowSpan {
  font-size: 16px;
}
</style>
