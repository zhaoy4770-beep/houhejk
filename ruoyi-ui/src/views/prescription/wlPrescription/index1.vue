<template>
  <div class="app-container">
    <el-tabs v-model="activeName" type="card" @tab-click="handleClick" :label="true">
      <el-tab-pane label="待发货" name="first"></el-tab-pane>
      <el-tab-pane label="已发货" name="second"></el-tab-pane>
    </el-tabs>

    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="处方号" prop="prescriptionNo">
        <el-input
          v-model="queryParams.prescriptionNo"
          placeholder="请输入处方号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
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
      <el-form-item label="医生名称" prop="doctorName">
        <el-input
          v-model="queryParams.doctorName"
          placeholder="请输入医生名称"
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
        <el-button
          type="success"
          plain
          icon="el-icon-s-check"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['dec:prescriptionDetail:edit']"
        >审核</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:prescriptionDetail:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-s-check"
          size="mini"
          @click="openlist = true"
          :disabled="multiple"
        >打印</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="prescriptionDetailList" @selection-change="handleSelectionChange" :cell-style="{padding:'5px 0'}" border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" width="180" :show-overflow-tooltip="true" />
<!--      <el-table-column label="病历号" align="center" prop="medicalRecordNo" :show-overflow-tooltip="true" />-->
      <el-table-column label="医院名称" align="center" prop="hospitalName" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="患者姓名" align="center" prop="patientName" :show-overflow-tooltip="true" />
      <el-table-column label="患者年龄" align="center" prop="patientAge" :show-overflow-tooltip="true" />
      <el-table-column label="患者性别" align="center" prop="patientSex" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.patientSex" />
        </template>
      </el-table-column>
<!--      <el-table-column label="手机号码" align="center" prop="patientPhone" :show-overflow-tooltip="true" width="110"/>-->
<!--      <el-table-column label="身份证号" align="center" prop="patientCardId" :show-overflow-tooltip="true" width="150" />-->
      <el-table-column label="医生名称" align="center" prop="doctorName" :show-overflow-tooltip="true" />
      <el-table-column label="诊断名称" align="center" prop="diagName" width="120" :show-overflow-tooltip="true" />
<!--      <el-table-column label="用法说明" align="center" prop="usemethod" :show-overflow-tooltip="true" width="150" />-->
      <el-table-column label="科室名称" align="center" prop="deptName" :show-overflow-tooltip="true" width="120" />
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
      <el-table-column label="处方状态" align="center" prop="currentStatusName" :show-overflow-tooltip="true" />
      <el-table-column label="处理账号" align="center" prop="updateBy" :show-overflow-tooltip="true" />
      <el-table-column label="处理时间" align="center" prop="updateTime" :show-overflow-tooltip="true" width="180" />
      <el-table-column label="反馈记录" align="center" prop="examineFeedback" :show-overflow-tooltip="true" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-truck"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:prescriptionDetail:edit']"
            v-if="activeName == 'first'"
          >发货</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:prescriptionDetail:edit']"
            v-else
          >查看</el-button>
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

    <!-- 添加或修改处方详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="106px" :inline="true">
        <el-form-item label="处方号" prop="prescriptionNo">
          <el-input v-model="form.prescriptionNo" placeholder="请输入处方号" disabled />
        </el-form-item>
        <el-form-item label="病历号" prop="medicalRecordNo">
          <el-input v-model="form.medicalRecordNo" placeholder="请输入病历号" disabled />
        </el-form-item>
        <el-form-item label="开方时间" prop="prescriptionTime">
          <el-input v-model="form.prescriptionTime" placeholder="开方时间" disabled />
        </el-form-item>
        <el-form-item label="医院名称" prop="hospitalName">
          <el-input v-model="form.hospitalName" placeholder="请输入医院名称" disabled />
        </el-form-item>
        <el-form-item label="处方类型" prop="prescriptionType">
          <el-select v-model="form.prescriptionType" placeholder="请选择处方类型" clearable filterable style="width: 202px" disabled>
            <el-option v-for="dict in dict.type.dec_prescription_type" :key="dict.value" :label="dict.label" :value="dict.value" ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="患者姓名" prop="patientName">
          <el-input v-model="form.patientName" placeholder="请输入患者姓名" disabled />
        </el-form-item>
        <div v-if="isShow">
          <el-form-item label="患者性别" prop="patientSex">
            <el-select v-model="form.patientSex" placeholder="请选择患者性别" clearable filterable style="width: 202px" disabled>
              <el-option v-for="dict in dict.type.sys_user_sex" :key="dict.value" :label="dict.label" :value="dict.value" ></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="患者手机号" prop="patientPhone">
            <el-input v-model="form.patientPhone" placeholder="请输入患者手机号" disabled />
          </el-form-item>
          <el-form-item label="患者身份证号" prop="patientCardId">
            <el-input v-model="form.patientCardId" placeholder="请输入患者身份证号" disabled />
          </el-form-item>
          <el-form-item label="患者年龄" prop="patientAge">
            <el-input v-model="form.patientAge" placeholder="请输入患者年龄" disabled />
          </el-form-item>
          <el-form-item label="医生名称" prop="doctorName">
            <el-input v-model="form.doctorName" placeholder="请输入医生名称" disabled />
          </el-form-item>
          <el-form-item label="诊断名称" prop="diagName">
            <el-input v-model="form.diagName" placeholder="请输入诊断名称" disabled />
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
          <el-form-item label="每日次数" prop="frequency">
            <el-input v-model="form.frequency" placeholder="请输入次数" disabled />
          </el-form-item>
          <el-form-item label="煎药方案" prop="decoctionPlan">
            <el-select v-model="form.decoctionPlan" placeholder="请选择煎药方案" clearable filterable style="width: 202px" disabled>
              <el-option v-for="dict in dict.type.dec_decoction_plan" :key="dict.value" :label="dict.label" :value="dict.value" ></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="服用方式" prop="takeMode">
            <el-input v-model="form.takeMode" placeholder="请输入服用方式" disabled />
          </el-form-item>
          <el-form-item label="每次用量(ml)" prop="usequantity">
            <el-input v-model="form.usequantity" placeholder="请输入每次用量" disabled />
          </el-form-item>
          <el-form-item label="加工类型" prop="processType">
            <el-select v-model="form.processType" placeholder="请选择加工类型" clearable filterable style="width: 202px" disabled>
              <el-option v-for="dict in dict.type.dec_process_type" :key="dict.value" :label="dict.label" :value="dict.value" ></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="浸泡加水(ml)" prop="soakWater">
            <el-input v-model="form.soakWater" placeholder="请输入浸泡加水(ml)" disabled/>
          </el-form-item>
          <el-form-item label="浸泡时间(分)" prop="soakTime">
            <el-input v-model="form.soakTime" placeholder="请输入浸泡时间(分)" disabled/>
          </el-form-item>
          <el-form-item label="是否代煎" prop="isdaijian">
            <el-radio-group v-model="form.isdaijian" style="width: 202px" disabled>
              <el-radio v-for="dict in dict.type.dec_isdaijian" :key="dict.value" :label="dict.value">{{ dict.label }}</el-radio>
            </el-radio-group>
            <!-- <el-input v-model="form.isdaijian" placeholder="请输入是否代煎" /> -->
          </el-form-item>
          <el-form-item label="配送方式" prop="deliveryMode">
            <el-select v-model="form.deliveryMode" placeholder="请选择配送方式" clearable filterable style="width: 202px" disabled>
              <el-option v-for="dict in dict.type.dec_delivery_mode" :key="dict.value" :label="dict.label" :value="dict.value" ></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="反馈记录" prop="examineFeedback">
            <el-input type="textarea" :autosize="{ minRows: 2, maxRows: 4 }" v-model="form.examineFeedback" placeholder="请输入反馈记录" style="width: 202px;" :rows="1" />
          </el-form-item>
          <el-form-item label="总价：" prop="examineFeedback" >
            <span>{{ Number(ztotalMoney.toFixed(2)) }} 元</span>
          </el-form-item>
        </div>
      </el-form>
      <el-table v-loading="PrescriptionDrugLoading" :data="PrescriptionDrugList" border class="spdGoodsBatchs" :cell-style="cellStayle" v-if="isShow">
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
      </el-table>
      <div style="text-align: center;color: #939393;cursor: pointer;" @click="isShow = true" v-if="!isShow">点击展开</div>
      <div style="text-align: center;color: #939393;cursor: pointer;margin-top: 22px;" @click="isShow = false" v-if="isShow">点击缩放</div>
      <el-row :gutter="10" class="mb8" v-for="(item, index) in fahuoList" :key="index" style="border-bottom: 1px dashed #666;padding: 8px 3px;border-top: 1px dashed #666;margin-top: 20px;">
        <el-col :span="24">
          <el-row :gutter="10">
            <el-col :span="24" style="font-size: 16px;margin-bottom: 5px">
              <strong>{{ item.name }}</strong>
              <strong style="margin-left: 15px;">{{ item.phoneNumber }}</strong>
            </el-col>
            <el-col :span="24">
              {{ item.province }}{{ item.city }}{{ item.region }}{{ item.detailAddress }}
            </el-col>
          </el-row>
        </el-col>
      </el-row>
      <div slot="footer" class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="cfOpen = true" plain v-if="activeName == 'first' || activeName == 'second'">处方笺</el-button>
        <el-button :loading="buttonLoading" type="primary" @click="submitForm" v-if="activeName == 'first'">发 货</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 处方笺 -->
    <el-dialog :title="title" :visible.sync="cfOpen" width="700px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="el-icon-download" size="mini" @click="handlePrint">打印</el-button>
          <el-button type="warning" plain icon="el-icon-download" size="mini" @click="testScreen">保存</el-button>
        </el-col>
      </el-row>
      <div id="container">
        <!-- <div class="titlep" style="display: flex;flex-wrap: wrap;">
          <p style="width: 27%;">姓名：{{ form.patientName }}</p>
          <p style="width: 27%;">年龄：{{ form.patientAge }}</p>
          <p style="width: 23%;">处方号：{{ form.medicalRecordNo }}</p>
          <p style="width: 23%;">日期：{{ form.personTel }}</p>
        </div>
        <div class="titlep" style="display: flex;flex-wrap: wrap;">
          <p style="width: 54%;">科室：{{ form.deptName }}</p>
          <p style="width: 23%;">费别：{{ form.person }}</p>
          <p style="width: 23%;">手机：{{ form.patientPhone }}</p>
        </div>
        <div class="titlep">
          <p>诊断：{{ form.diagName }}</p>
          <p>病历号：{{ form.medicalRecordNo }}</p>
          <p style="padding-bottom: 2px;">地址：{{ form.addressId }}</p>
        </div> -->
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
              <el-col :span="10">病历号：{{ form.medicalRecordNo }}</el-col>
              <el-col :span="14">科室：{{ form.deptName }}</el-col>
              <!-- <el-col :span="7">费别：{{ form.person }}</el-col> -->
              <!-- <el-col :span="7">日期：{{ form.personTel }}</el-col> -->
            </el-row>
            <el-row class="colors">
              <el-col :span="24">诊断：{{ form.diagName }}</el-col>
            </el-row>
            <!-- <el-row class="colors">
              <el-col :span="24">病历号：{{ form.medicalRecordNo }}</el-col>
            </el-row> -->
            <el-row class="colors marginbor" style="padding-bottom: 2px;">
              <el-col :span="24">地址：{{ form.addressId }}</el-col>
            </el-row>
          </el-row>
          <el-row>
            <div class="rp">Rp</div>
            <div class="row wrap">
              <div class="row drug" v-for="(item,index) in PrescriptionDrugList" :key="index">
                <div class="column center end left">
                  <div class="xj">{{ item.usage }}</div>
                  <div>{{ item.drug_name }}<span style="margin-left: 5px">{{ Number(item.drug_amount) }}g</span></div>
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
              <th style="width: 160px;text-align: center;">诊断名称</th>
            </tr>
            <tr v-for="(items, indexs) in selectionlist" :key="indexs">
              <td style="width: 40px;text-align: center;">{{ indexs + 1 }}</td>
              <td style="width: 200px;text-align: center;">{{ items.prescriptionNo }}</td>
              <td style="width: 150px;text-align: center;">{{ items.hospitalName }}</td>
              <td style="width: 80px;text-align: center;">{{ items.patientName }}</td>
              <td style="width: 120px;text-align: center;">{{ items.patientPhone }}</td>
              <td style="width: 160px;text-align: center;">{{ items.deptName }}</td>
              <td style="width: 160px;text-align: center;">{{ items.diagName }}</td>
            </tr>
          </table>
      </div>
    </el-dialog>

    <!-- <el-dialog title="发货地址选择" :visible.sync="fahuoOpen" width="600px" append-to-body>
      <el-row :gutter="10" class="mb8" v-for="(item, index) in fahuoList" :key="index" style="border-bottom: 1px dashed #666;padding: 8px 0;">
        <el-col :span="24">
          <el-row :gutter="10">
            <el-col :span="24" style="font-size: 16px;margin-bottom: 5px">
              <strong>{{ item.name }}</strong>
              <strong style="margin-left: 15px;">{{ item.phoneNumber }}</strong>
            </el-col>
            <el-col :span="24">
              {{ item.province }}{{ item.city }}{{ item.region }}{{ item.detailAddress }}
            </el-col>
          </el-row>
        </el-col>
      </el-row>
    </el-dialog> -->
  </div>
</template>

<script>
import moment from "moment"; // 日期选择
import Cookies from "js-cookie";
import html2canvas from 'html2canvas'
import printJS from 'print-js'
import { listUserReceiveAddress } from "@/api/decUser/userReceiveAddress";
import { listPrescriptionDetail, getPrescriptionDetail, delPrescriptionDetail, addPrescriptionDetail, updatePrescriptionDetail, kflistNewPrescriptionDrug } from "@/api/decUser/prescriptionDetail";

export default {
  name: "PrescriptionDetail",
  dicts: ['dec_isdaijian', 'dec_delivery_mode', 'sys_user_sex','dec_prescription_type','dec_decoction_plan','dec_process_type'],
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
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        prescriptionNo: undefined,
        realtimeStatus: '待发货',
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
        diagName: [
          { required: true, message: "诊断名称不能为空", trigger: "blur" }
        ],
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
      // 发货地址
      fahuoOpen: false,
      fahuoList: [],
      isShow: false
    };
  },
  created() {
    this.getList();
  },
  methods: {
    handleClick(tab) {
      if (tab.index == 0) {
        this.queryParams.realtimeStatus = '待发货';
      } else if (tab.index == 1) {
        this.queryParams.realtimeStatus = '已发货';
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
      kflistNewPrescriptionDrug({pageNum: 1, pageSize: 50, prescriptionDetailId: id}).then(response => {
        this.ztotalMoney = 0;
        this.PrescriptionDrugLoading = false;
        this.PrescriptionDrugList = response;
        this.PrescriptionDrugList.forEach(item => {
          this.ztotalMoney += Number(item.drug_money) * 100 / 100; // 总金额
        })
      });
      console.log("row.prescriptionNo", row.prescriptionNo)
      const receiveAddressObj = {
        pageNum: 1,
        pageSize: 10,
        prescriptionNo: '2684935226183512352',
        // prescriptionNo: row.prescriptionNo
      }
      this.fahuoOpen = true;
      listUserReceiveAddress(receiveAddressObj).then(response => {
        this.fahuoList = response.rows;
      })
    },
    getFahuo() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          const receiveAddressObj = {
            pageNum: 1,
            pageSize: 10,
            prescriptionNo: '2684935226183512352',
            // prescriptionNo: this.form.prescriptionNo
          }
          this.fahuoOpen = true;
          listUserReceiveAddress(receiveAddressObj).then(response => {
            this.fahuoList = response.rows;
          })
        }
      })
    },
    /** 提交按钮 */
    submitForm(num, text) {
      this.$refs["form"].validate(valid => {
        if (valid) {
          console.log("发货")
          return
          if (num == 0 && !this.form.examineFeedback) {
            this.$modal.msg("记录   请填写反馈记录!");
            return
          }
          if (num == 1) {
            let prescriptionDrugName = [];
            for (let i = 0; i < this.PrescriptionDrugList.length; i++) {
              if ((Number(this.PrescriptionDrugList[i].drug_amount) * Number(this.form.pairs)) > Number(this.PrescriptionDrugList[i].kufangsl)) {
                prescriptionDrugName.push(this.PrescriptionDrugList[i].drug_name)
              }
            }
            if (prescriptionDrugName.length != 0) {
              this.$modal.msgError("'" + prescriptionDrugName.join(',') + "' 的库存数量不足, 无法通过!");
              return
            }
          }
          this.$modal.loading("正在审核，请稍等!")
          this.buttonLoading = true;
          this.form.currentStatusName = text;
          if (this.form.id != null) {
            updatePrescriptionDetail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              this.$modal.closeLoading();
            }).finally(() => {
              this.buttonLoading = false;
              this.$modal.closeLoading();
            });
          } else {
            addPrescriptionDetail(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
              this.$modal.closeLoading();
            }).finally(() => {
              this.buttonLoading = false;
              this.$modal.closeLoading();
            });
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
      html2canvas(document.getElementById('container'), {
        useCORS: true
      }).then((canvas) => {
        // this.downLoadFile(`${this.form.patName}服务报告`, canvasImg);
        let a = document.createElement('a')
        a.href = canvas.toDataURL("image/png");
        a.download = `${ this.form.patientName }处方笺`;
        let event = document.createEvent("MouseEvents")
        event.initMouseEvent("click", true, false, window, 0, 0, 0, 0, 0, false, false, false, false, 0, null)
        a.dispatchEvent(event)
      })
    },
    handlePrint() { // 打印图片
      const printElement = document.getElementById("container");
      // console.log(printElement,21);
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
#container {
  height: 1000px;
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
  margin-top: auto; /* 推动子元素到底部 */
  width: 100%;
  /* position: absolute;
  bottom: 0;
  width: 100%; */
}
table, th, td {
  border: 1px solid #606266;
}
th {
  padding: 10px 0;
}
td {
  padding: 5px 0;
}
</style>
