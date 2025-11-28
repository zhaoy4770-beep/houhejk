<!--处方确认-->
<template>
    <div class="app-container">
        <el-tabs v-model="activeName" type="card" @tab-click="handleClick" :label="true">
            <el-tab-pane label="待确认" name="first"></el-tab-pane>
        </el-tabs>

        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"
            label-width="68px">
            <el-row class="nowrap">
                <el-form-item label="扫码" prop="prescriptionNo" class="underline-input">
                    <el-input v-model="prescriptionNo" placeholder="请扫码" clearable
                        @keyup.enter.native="handlePrescriptionNoEnter" ref="prescriptionNoInput"
                        class="underline-input-inner" />
                </el-form-item>
                <el-form-item label="患者姓名" prop="patientName">
                    <el-input v-model="queryParams.patientName" placeholder="请输入患者姓名" clearable
                        @keyup.enter.native="handleQuery" style="width: 140px;" />
                </el-form-item>

                <el-form-item label="开方时间">
                    <el-date-picker v-model="dateRange" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss"
                        type="daterange" range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
                        :default-time="['00:00:00', '23:59:59']"></el-date-picker>
                </el-form-item>
                <el-form-item label="处方状态" prop="realtimeStatusList">
                    <el-select v-model="queryParams.realtimeStatusList" placeholder="请选择处方状态" clearable
                        style="width: 240px;" multiple>
                        <el-option v-for="dict in dict.type.realtime_status" :key="dict.value" :label="dict.label"
                            :value="dict.label"></el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="" prop="patFlag" class="marleftauto">
                    <el-radio v-model="activeModel" label=""
                        @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
                </el-form-item>
                <el-form-item class="flex">
                    <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
                    <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
                </el-form-item>
            </el-row>
            <!-- <el-form-item label="处方号" prop="prescriptionNo" v-if="gaojiSearch">
                <el-input v-model="queryParams.prescriptionNo" placeholder="请输入处方号" clearable
                    @keyup.enter.native="handleQuery" ref="prescriptionNoInput" />
            </el-form-item> -->
            <el-form-item label="医院名称" prop="hospitalName" v-if="gaojiSearch">
                <el-select v-model="queryParams.hospitalName" placeholder="请选择医院名称" clearable filterable
                    style="width: 140px;" @change="handleQuery">
                    <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
                        :value="dict.label"></el-option>
                </el-select>
            </el-form-item>
            <el-form-item label="医生名称" prop="doctorName" v-if="gaojiSearch">
                <el-input v-model="queryParams.doctorName" placeholder="请输入医生名称" clearable
                    @keyup.enter.native="handleQuery" style="width: 140px;" />
            </el-form-item>
            <el-form-item label="处方类型" prop="prescriptionType" v-if="gaojiSearch">
                <el-select v-model="queryParams.prescriptionType" placeholder="请选择处方类型" clearable filterable
                    style="width: 140px;">
                    <el-option v-for="dict in dict.type.dec_prescription_type" :key="dict.value" :label="dict.label"
                        :value="dict.value"></el-option>
                </el-select>
            </el-form-item>
        </el-form>

        <el-row :gutter="10" class="mb8">
            <el-col :span="1.5">
                <el-button type="success" plain icon="el-icon-s-check" size="mini" :disabled="multiple"
                    @click="batchShipmentList" v-hasPermi="['dec:prescriptionDetail:edit']">批量确认</el-button>
            </el-col>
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
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column type="index" label="序号" align="center" />
            <!--      <el-table-column label="病历号" align="center" prop="medicalRecordNo" :show-overflow-tooltip="true" />-->
            <el-table-column label="开方时间" align="center" prop="prescriptionTime" width="155"
                :show-overflow-tooltip="true" />
            <el-table-column label="医院名称" align="center" prop="hospitalName" width="150"
                :show-overflow-tooltip="true" />
            <el-table-column label="科室名称" align="center" prop="deptName" :show-overflow-tooltip="true" width="120" />
            <el-table-column label="患者姓名" align="center" prop="patientName" :show-overflow-tooltip="true" />
            <el-table-column label="患者性别" align="center" prop="patientSex" :show-overflow-tooltip="true">
                <template slot-scope="scope">
                    <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.patientSex" />
                </template>
            </el-table-column>
            <el-table-column label="患者年龄" align="center" prop="patientAge" :show-overflow-tooltip="true" />
            <el-table-column label="医生名称" align="center" prop="doctorName" :show-overflow-tooltip="true" />
            <el-table-column label="处方号" align="center" prop="prescriptionNo" width="180"
                :show-overflow-tooltip="true" />
            <!--      <el-table-column label="手机号码" align="center" prop="patientPhone" :show-overflow-tooltip="true" width="110"/>-->
            <!--      <el-table-column label="身份证号" align="center" prop="patientCardId" :show-overflow-tooltip="true" width="150" />-->

            <el-table-column label="中医诊断" align="center" prop="diagName" width="120" :show-overflow-tooltip="true" />
            <el-table-column label="西医诊断" align="center" prop="wesDiagName" width="120" :show-overflow-tooltip="true" />
            <!--      <el-table-column label="用法说明" align="center" prop="usemethod" :show-overflow-tooltip="true" width="150" />-->

            <!--      <el-table-column label="副数" align="center" prop="pairs" :show-overflow-tooltip="true" />-->
            <!--      <el-table-column label="次数" align="center" prop="frequency" :show-overflow-tooltip="true" />-->
            <!--      <el-table-column label="加工类型" align="center" prop="processType" :show-overflow-tooltip="true" />-->
            <!--      <el-table-column label="煎药方案" align="center" prop="decoctionPlan" :show-overflow-tooltip="true" />-->
            <!--      <el-table-column label="服用方式" align="center" prop="takeMode" :show-overflow-tooltip="true" />-->
            <!--      <el-table-column label="每次用量" align="center" prop="usequantity" :show-overflow-tooltip="true" />-->
            <!--      <el-table-column label="浸泡加水(ml)" align="center" prop="soakWater" width="100" :show-overflow-tooltip="true" />-->
            <!--      <el-table-column label="浸泡时间(分)" align="center" prop="soakTime" width="100" :show-overflow-tooltip="true" />-->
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
            <el-table-column label="处方状态" align="center" prop="realtimeStatus" :show-overflow-tooltip="true" />
            <el-table-column label="处理账号" align="center" prop="updateBy" :show-overflow-tooltip="true" />
            <el-table-column label="处理时间" align="center" prop="updateTime" :show-overflow-tooltip="true" width="180" />
            <el-table-column label="反馈记录" align="center" prop="examineFeedback" :show-overflow-tooltip="true" />
            <el-table-column label="手机号码" align="center" prop="patientPhone" width="120"
                :show-overflow-tooltip="true" />
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
                <template slot-scope="scope">
                    <el-button size="mini" type="text" icon="el-icon-bangzhu" @click="handleUpdate(scope.row)"
                        v-hasPermi="['dec:prescriptionDetail:edit']" v-if="activeName == 'first'">确认</el-button>
                    <el-button size="mini" type="text" icon="el-icon-view" @click="handleUpdate(scope.row)"
                        v-hasPermi="['dec:prescriptionDetail:edit']" v-else>查看</el-button>
                </template>
            </el-table-column>
        </el-table>

        <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
            :limit.sync="queryParams.pageSize" @pagination="getList" />

        <!-- 添加或修改处方详情对话框 -->
        <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body>
            <el-form ref="form" :model="form" :rules="rules" label-width="106px" :inline="true">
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
                <el-form-item label="患者年龄" prop="patientAge">
                    <el-input v-model="form.patientAge" placeholder="请输入患者年龄" disabled />
                </el-form-item>
                <el-form-item label="开方时间" prop="prescriptionTime">
                    <el-input v-model="form.prescriptionTime" placeholder="开方时间" disabled />
                </el-form-item>
                <el-form-item label="处方类型" prop="prescriptionType">
                    <el-select v-model="form.prescriptionType" placeholder="请选择处方类型" clearable filterable
                        style="width: 202px" disabled>
                        <el-option v-for="dict in dict.type.dec_prescription_type" :key="dict.value" :label="dict.label"
                            :value="dict.value"></el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="医生名称" prop="doctorName">
                    <el-input v-model="form.doctorName" placeholder="请输入医生名称" disabled />
                </el-form-item>
                <el-form-item label="中医诊断" prop="diagName">
                    <el-input v-model="form.diagName" placeholder="请输入中医诊断名称" disabled />
                </el-form-item>
                <el-form-item label="西医诊断" prop="wesDiagName">
                    <el-input v-model="form.wesDiagName" placeholder="请输入西医诊断名称" disabled />
                </el-form-item>
                <el-form-item label="用法说明" prop="usemethod">
                    <el-input v-model="form.usemethod" placeholder="请输入用法说明" disabled />
                </el-form-item>
                <el-form-item label="科室名称" prop="deptName">
                    <el-input v-model="form.deptName" placeholder="请输入科室名称" disabled />
                </el-form-item>
                <el-form-item label="副数" prop="pairs">
                    <el-input v-model="form.pairs" placeholder="请输入副数" disabled />
                </el-form-item>
                <el-form-item label="服用方式" prop="takeMode">
                    <el-input v-model="form.takeMode" placeholder="请输入服用方式" disabled />
                </el-form-item>
                <el-form-item label="是否代煎" prop="isdaijian">
                    <el-radio-group v-model="form.isdaijian" style="width: 202px" disabled>
                        <el-radio v-for="dict in dict.type.dec_isdaijian" :key="dict.value" :label="dict.value">{{
                            dict.label
                            }}</el-radio>
                    </el-radio-group>
                    <!-- <el-input v-model="form.isdaijian" placeholder="请输入是否代煎" /> -->
                </el-form-item>
                <el-form-item label="配送方式" prop="deliveryMode">
                    <el-select v-model="form.deliveryMode" placeholder="请选择配送方式" clearable filterable
                        style="width: 202px" disabled>
                        <el-option v-for="dict in dict.type.dec_delivery_mode" :key="dict.value" :label="dict.label"
                            :value="dict.value"></el-option>
                    </el-select>
                </el-form-item>
                <el-row>
                    <el-form-item label="处方备注" prop="prescriptionRemark">
                        <el-input type="textarea" :autosize="{ minRows: 2, maxRows: 4 }"
                            v-model="form.prescriptionRemark" disabled />
                    </el-form-item>
                    <el-form-item label="反馈记录" prop="examineFeedback">
                        <el-input type="textarea" :autosize="{ minRows: 2, maxRows: 4 }" v-model="form.examineFeedback"
                            placeholder="请输入反馈记录" style="width: 202px;" :rows="1" />
                    </el-form-item>
                </el-row>
                <!-- <el-row>
                    <el-form-item label="代煎费单价:" prop="decoctMoney">

                        <span>{{ Number(form.decoctMoney) }} 元</span>
                    </el-form-item>
                    <el-form-item label="调配费单价:" prop="adjustMoney">
                        <span>{{ Number(form.adjustMoney) }} 元</span>
                    </el-form-item>
                    <el-form-item label="药品总价:" prop="ztotalMoney">
                        <span>{{ Number(ztotalMoney) }} 元</span>
                    </el-form-item>
                    <el-form-item label="处方总价:" prop="totalAmount">
                        <span>{{ Number(form.totalAmount) }} 元</span>
                    </el-form-item>
                </el-row> -->
            </el-form>
            <!-- <el-table v-loading="PrescriptionDrugLoading" :data="PrescriptionDrugList" border class="spdGoodsBatchs"
                :cell-style="cellStayle">
                <el-table-column label="药品名称" align="center" prop="drug_name" width="220" />
                <el-table-column label="药品规格" align="center" prop="drug_specifications" />
                <el-table-column label="药品单位" align="center" prop="drug_unit" />
                <el-table-column label="零售单价" align="center" prop="drug_selling_price" />
                <el-table-column label="总价" align="center" prop="drug_money" />
                <el-table-column label="药品数量" align="center" prop="drug_amount">
                    <template slot-scope="scope">
                        <span>{{ Number(scope.row.drug_amount) }}</span>
                    </template>
                </el-table-column>
                <el-table-column label="所需数量" align="center">
                    <template slot-scope="scope">
                        <span>{{ Number((Number(scope.row.drug_amount) * Number(form.pairs)).toFixed(2)) }}</span>
                    </template>
                </el-table-column>
                <el-table-column label="仓库数量" align="center" prop="kufangsl">
                    <template slot-scope="scope">
                        <span>{{ Number(scope.row.kufangsl) }}</span>
                    </template>
                </el-table-column>
            </el-table> -->
            <div slot="footer" class="dialog-footer">
                <!-- <el-button :loading="buttonLoading" type="primary" @click="cfOpen = true" plain
                    v-if="activeName == 'first' || activeName == 'second'">处方笺</el-button> -->
                <el-button :loading="buttonLoading" type="primary" @click="submitForm" v-if="activeName == 'first'">确
                    认</el-button>
                <el-button @click="cancel">取 消</el-button>
            </div>
        </el-dialog>

        <!-- 处方笺 -->
        <el-dialog :title="title" :visible.sync="cfOpen" width="800px" append-to-body>
            <el-row :gutter="10" class="mb8">
                <el-col :span="1.5">
                    <el-button type="primary" plain icon="el-icon-download" size="mini"
                        @click="handlePrint">打印</el-button>
                    <el-button type="warning" plain icon="el-icon-download" size="mini"
                        @click="testScreen">保存</el-button>
                </el-col>
            </el-row>
            <div id="zqPrescription">
                <div style="width: 100%;">
                    <el-row class="fuwudb">
                        <h3 style="text-align: center;">处方笺</h3>
                        <el-row class="colors marginbor" style="padding-bottom: 2px;">
                            <el-col :span="5">姓名：{{ form.patientName }}</el-col>
                            <el-col :span="5">年龄：{{ form.patientAge }}</el-col>
                            <el-col :span="7">处方号：{{ form.medicalRecordNo }}</el-col>
                            <el-col :span="7">手机：{{ form.patientPhone }}</el-col>
                        </el-row>
                        <el-row class="colors" style="padding-top: 2px;">
                            <el-col :span="8">病历号：{{ form.medicalRecordNo }}</el-col>
                            <el-col :span="8">科室：{{ form.deptName }}</el-col>
                            <el-col :span="8">副数：{{ form.pairs }}</el-col>
                            <!-- <el-col :span="7">费别：{{ form.person }}</el-col> -->
                            <!-- <el-col :span="7">日期：{{ form.personTel }}</el-col> -->
                        </el-row>
                        <el-row class="colors">
                            <el-col :span="10">中医诊断：{{ form.diagName }}</el-col>
                            <el-col :span="14">西医诊断：{{ form.wesDiagName }}</el-col>
                        </el-row>
                        <el-row class="colors marginbor" style="padding-bottom: 2px;">
                            <el-col :span="24">地址：{{ form.addressId }}</el-col>
                        </el-row>
                    </el-row>
                    <el-row>
                        <div class="rp">Rp</div>
                        <div class="row wrap">
                            <div class="row drug" v-for="(item, index) in PrescriptionDrugList" :key="index">
                                <div class="column center end left">
                                    <div class="xj">{{ item.usage }}</div>
                                    <div>{{ item.drug_name }}<span style="margin-left: 5px">{{ Number(item.drug_amount)
                                            }}g</span></div>
                                </div>
                            </div>
                        </div>
                    </el-row>
                    <p style="margin-top: 18px;">用法：{{ form.usemethod }}</p>
                </div>
                <div class="footer">
                    <p>除主诊医师特别注明外，处方仅当日有效。按卫生部规定，药房药品一经发出，不得退换</p>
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
    </div>
</template>

<script>
import moment from "moment"; // 日期选择
import Cookies from "js-cookie";
import html2canvas from 'html2canvas'
import printJS from 'print-js'
import {
    listPrescriptionDetail,
    getPrescriptionDetail,
    delPrescriptionDetail,
    addPrescriptionDetail,
    kflistNewPrescriptionDrug,
    updateDispensStatus,
    updateCheckStatus,
    updateConfirmationStatus,
    updateConfirmationStatusList
} from '@/api/decUser/prescriptionDetail'
import { formatDate } from '@/utils/index'

export default {
    name: "PrescriptionDetail",
    dicts: ['dec_isdaijian', 'realtime_status', 'dec_delivery_mode', 'sys_user_sex', 'dec_prescription_type', 'dec_decoction_plan', 'dec_process_type', 'hospital_dict'],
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
            // 是否显示弹出层
            open: false,
            gaojiSearch: false, // 是否显示高级搜索内容  
            // 查询参数
            queryParams: {
                pageNum: 1,
                pageSize: 10,
                prescriptionNo: undefined,
                realtimeStatusList: ['待确认'],
                hospitalName: undefined,
                patientName: undefined,
                doctorName: undefined
            },
            // 表单参数
            form: {},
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
                // diagName: [
                //   { required: true, message: "诊断名称不能为空", trigger: "blur" }
                // ],
                deptName: [
                    { required: true, message: "科室名称不能为空", trigger: "blur" }
                ],
                pairs: [
                    { required: true, message: "副数不能为空", trigger: "blur" }
                ],
                frequency: [
                    { required: true, message: "次数不能为空", trigger: "blur" }
                ],
                usequantity: [
                    { required: true, message: "每次用量不能为空", trigger: "blur" }
                ],
                soakWater: [
                    { required: true, message: "浸泡加水(ml)	不能为空", trigger: "blur" }
                ],
                soakTime: [
                    { required: true, message: "浸泡时间(分)不能为空", trigger: "blur" }
                ],
                isdaijian: [
                    { required: true, message: "是否代煎	不能为空", trigger: "blur" }
                ],
                deliveryMode: [
                    { required: true, message: "配送方式	快递、自取不能为空", trigger: "change" }
                ],
            },
            PrescriptionDrugLoading: true,
            PrescriptionDrugList: [], // 处方列表
            cfOpen: false, // 是否显示处方笺
            ztotalMoney: 0, // 商品总价
            // 打印列表
            selectionlist: [], // 选中的列表
            openlist: false, // 是否显示打印列表
            activeName: 'first', // tab切换
            // 日期范围
            dateRange: [],
            totalAmount: 0, // 处方总价
            prescriptionNo: '', // 处方号
            activeModel: false, // 激活
        };
    },
    created() {
        this.getList();
    },
    mounted() {
        // 页面加载后自动聚焦到扫码输入框
        this.focusPrescriptionInput();

        // 全局监听键盘事件，防止焦点丢失
        document.addEventListener('keydown', this.handleGlobalKeydown);
    },
    beforeDestroy() {
        // 组件销毁时移除监听
        document.removeEventListener('keydown', this.handleGlobalKeydown);
    },
    methods: {
        // 聚焦到扫码输入框
        focusPrescriptionInput() {
            this.$nextTick(() => {
                if (this.$refs.prescriptionNoInput) {
                    this.$refs.prescriptionNoInput.focus();
                }
            });
        },
        handlePrescriptionNoEnter() {

            const prescriptionNo = this.prescriptionNo?.trim();

            // 1. 验证输入
            if (!prescriptionNo) {
                this.$modal.msgWarning("请输入有效的处方号");
                return;
            }

            // 2. 防止重复处理相同的处方号
            if (prescriptionNo === this.lastPrescriptionNo) {
                this.$modal.msgWarning("处方" + prescriptionNo + '已确认');
                return;
            }

            // 3. 显示加载状态
            this.autoConfirmLoading = true;

            // 4. 查询处方详情
            this.queryParams.pageNum = 1;
            this.queryParams.pageSize = 10;

            const params = {
                ...this.queryParams,
                realtimeStatusList: null,
                prescriptionNo: prescriptionNo,
            };

            listPrescriptionDetail(params).then(response => {
                const prescriptionList = response.rows;

                // 5. 处理查询结果
                if (prescriptionList.length === 0) {
                    this.$modal.msgWarning("未找到该处方号对应的处方");
                    return;
                }

                // 6. 如果只有一条记录，直接确认
                if (prescriptionList.length === 1) {
                    this.autoConfirmPrescription(prescriptionList[0]);
                } else {
                    // 如果有多条记录，提示用户手动选择
                    this.$modal.msgWarning("找到多条匹配的处方记录，请手动选择需要确认的处方");
                    this.prescriptionDetailList = prescriptionList;
                    this.total = response.total;
                }
            }).catch(error => {

                this.$modal.msgError("查询处方信息失败");
            }).finally(() => {
                this.autoConfirmLoading = false;
            });
        },

        autoConfirmPrescription(prescription) {
            this.buttonLoading = true;


            const { visDocsign, ...requestData } = prescription;


            // 调用确认API
            updateConfirmationStatus(requestData).then(response => {
                this.lastPrescriptionNo = prescription.prescriptionNo;
                this.$modal.msgSuccess(`处方 ${prescription.prescriptionNo} 确认成功`);

                // const today = new Date();
                // const startOfDay = new Date(today.setHours(0, 0, 0, 0));
                // const endOfDay = new Date(today.setHours(23, 59, 59, 999));


                // this.queryParams.beginUpdateTime = formatDate(startOfDay);
                // this.queryParams.endUpdateTime = formatDate(endOfDay);
                this.queryParams.realtimeStatusList = ['已确认'];
                this.getList(); // 刷新列表
                this.prescriptionNo = ''; // 清空输入框
            }).catch(error => {
                // this.$modal.msgError(`确认处方失败: ${error.message || '未知错误'}`);
            }).finally(() => {
                this.buttonLoading = false;
            });
        },

        // 批量通过
        batchShipmentList() {

            if (this.selectionlist.length === 0) {
                this.$modal.msgWarning("请至少选择一条记录");
                return;
            }

            let msg = '确认要批量确认选中的记录吗？';
            this.$modal.confirm(msg).then(() => {
                this.loading = true;
                return updateConfirmationStatusList(this.selectionlist);
            }).then(response => {
                this.$modal.msgSuccess("批量确认成功");
                this.getList();  // 刷新列表
                this.selectionlist = [];  // 清空选中

            }).catch(error => {
                if (error !== 'cancel') {  // 忽略用户取消的情况

                    this.$modal.msgError("批量确认失败: " + (error.message || '未知错误'));
                }
            }).finally(() => {
                this.deliveryOpenList = false;
                this.loading = false;
            });
        },

        handleClick(tab) {
            if (tab.index == 0) {
                this.queryParams.realtimeStatus = '待确认';
            }
            else {
                this.queryParams.realtimeStatus = '';
            }
            this.getList()
        },
        /** 查询处方详情列表 */
        getList() {
            this.loading = true;

            const params = {
                ...this.queryParams,
                realtimeStatusList: this.queryParams.realtimeStatusList.join(',')
            };

            listPrescriptionDetail(params).then(response => {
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
                realtimeStatus: undefined,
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
            this.queryParams.beginUpdateTime = undefined;
            this.queryParams.endUpdateTime = undefined;
            this.getList();
        },
        /** 重置按钮操作 */
        resetQuery() {
            this.queryParams.beginUpdateTime = undefined;
            this.queryParams.endUpdateTime = undefined;
            this.dateRange = [];
            this.resetForm("queryForm");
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
            const id = row.id || this.ids.join(',')
            getPrescriptionDetail(id).then(response => {
                this.loading = false;
                this.form = response.data;
                this.open = true;
                this.title = "处方详情";
            });
            kflistNewPrescriptionDrug({ pageNum: 1, pageSize: 50, prescriptionDetailId: id }).then(response => {
                this.ztotalMoney = 0;
                this.PrescriptionDrugLoading = false;
                this.PrescriptionDrugList = response;
                this.PrescriptionDrugList.forEach(item => {
                    this.ztotalMoney += Number(item.drug_money) * 100 / 100; // 总金额
                })
            });
        },
        /** 提交按钮 */
        submitForm() {
            this.$refs["form"].validate(valid => {
                if (valid) {
                    this.$modal.loading("正在执行，请稍等!")
                    this.buttonLoading = true;
                    if (this.form.id != null) {
                        const { visDocsign, ...requestData } = this.form;
                        updateConfirmationStatus(requestData).then(response => {
                            this.$modal.msgSuccess("确认成功");
                            this.open = false;
                            this.getList();
                            this.$modal.closeLoading();
                        }).finally(() => {
                            this.buttonLoading = false;
                            this.$modal.closeLoading();
                        });
                    } else {
                        this.$modal.msgError("确认失败,ID为null")
                    }
                }
            });
        },
        /** 导出按钮操作 */
        handleExport() {
            this.download('dec/prescriptionDetail/export', {
                ...this.queryParams
            }, `prescriptionDetail_${new Date().getTime()}.xlsx`)
        },
        testScreen() { // 保存图片
            html2canvas(document.getElementById('zqPrescription'), {
                useCORS: true
            }).then((canvas) => {
                // this.downLoadFile(`${this.form.patName}服务报告`, canvasImg);
                let a = document.createElement('a')
                a.href = canvas.toDataURL("image/png");
                a.download = `${this.form.patientName}处方笺`;
                let event = document.createEvent("MouseEvents")
                event.initMouseEvent("click", true, false, window, 0, 0, 0, 0, 0, false, false, false, false, 0, null)
                a.dispatchEvent(event)
            })
        },
        handlePrint() { // 打印图片
            const printElement = document.getElementById("zqPrescription");

            printJS({
                printable: printElement,
                type: 'html',
                targetStyles: ["*"], // 使用dom的所有样式，很重要
                // style: '@page {zoom :34% } ',
                //解决字体样式失效的问题
                font_size: ''
            })
        },
        cellStayle(row) {
            if ((Number(row.row.drug_amount) * Number(this.form.pairs)) > Number(row.row.kufangsl)) {
                return "background-color : #f3cdcd";
            }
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
        }
    }
};
</script>
<style scoped>
.spdGoodsBatchs /deep/ .cell {
    padding: 0 !important;
}

.rp {
    color: #606266;
    text-align: left;
    font-style: normal;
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

.marginbor {
    border-bottom: 1px solid #606266;
}

.colors {
    line-height: 30px;
}

#zqPrescription {
    color: #000000;
    height: 1100px;
    padding: 10px;
    display: flex;
    flex-direction: column;
}

.drug {
    margin-bottom: 20px;
    position: relative;
    width: 25%;
    display: flex;
    flex-direction: row;
    justify-content: flex-start;
}

.column {
    display: flex;
    flex-direction: column;
}

.footer {
    border-top: 1px solid #606266;
    margin-top: auto;
    /* 推动子元素到底部 */
    width: 100%;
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

.marleftauto {
    margin-left: auto;
}

.el-form /deep/ .el-row {
    display: flex;
}

.flex /deep/ .el-form-item__content {
    display: flex;
}

.nowrap /deep/ .el-form-item {
    display: flex;
}

.nowrap /deep/ .el-form-item__label {
    white-space: nowrap;
}

/* 新增加载状态样式 */
.el-input /deep/ .el-input__inner {
    position: relative;
}

.el-input.is-loading /deep/ .el-input__inner::after {
    content: "";
    position: absolute;
    right: 10px;
    top: 50%;
    width: 14px;
    height: 14px;
    margin-top: -7px;
    border: 2px solid #409EFF;
    border-radius: 50%;
    border-top-color: transparent;
    animation: rotating 1s linear infinite;
}

@keyframes rotating {
    from {
        transform: rotate(0deg);
    }

    to {
        transform: rotate(360deg);
    }
}

/* 使用深度选择器穿透 */
.underline-input ::v-deep .el-form-item__content {
    margin-left: 0 !important;
}

.underline-input-inner ::v-deep .el-input__inner {
    border: none;
    border-bottom: 1px solid #dcdfe6;
    border-radius: 0;
    padding-left: 0;
    background-color: transparent;
}

.underline-input-inner ::v-deep .el-input__inner:focus {
    border-bottom-color: #409eff;
    box-shadow: none;
}
</style>