<template>
  <div class="app-container">
    <el-tabs v-model="activeName" type="card" @tab-click="handleClick" :label="true">
      <el-tab-pane label="待发货" name="second"></el-tab-pane>
      <el-tab-pane label="已发货" name="third"></el-tab-pane>
      <el-tab-pane label="已收货" name="fourth"></el-tab-pane>

    </el-tabs>
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="96px">
      <el-row class="nowrap">
        <el-form-item label="收货人名称" prop="name">
          <el-input
            v-model="queryParams.name"
            placeholder="请输入收货人名称"
            clearable
            @keyup.enter.native="handleQuery"
            style="width: 150px;"
          />
        </el-form-item>
        <el-form-item label="收货人手机号" prop="phoneNumber">
          <el-input
            v-model="queryParams.phoneNumber"
            placeholder="请输入收货人手机号"
            clearable
            @keyup.enter.native="handleQuery"
            style="width: 170px;"
          />
        </el-form-item>

        <el-form-item label="发货方式：" prop="deliveryMethod">
          <el-select  v-model="queryParams.deliveryMethod" placeholder="请选择发货方式" style="width: 140px;"
            filterable >
            <el-option v-for="dict in dict.type.delivery_method" :key="dict.value" :label="dict.label" 
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="发货时间" v-if="activeName != 'second'">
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
        <el-form-item label="" prop="patFlag" class="marleftauto">
          <el-radio v-model="activeModel" label="" @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
        </el-form-item>
        <el-form-item class="flex">
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-row>
      <el-form-item label="处方号" prop="prescriptionNo" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.prescriptionNo"
          placeholder="请输入处方号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      
      <el-form-item label="邮政编码" prop="postCode" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.postCode"
          placeholder="请输入邮政编码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="省份/直辖市" prop="province" v-if="gaojiSearch">
          <el-input
            v-model="queryParams.province"
            placeholder="请输入省份/直辖市"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
      <el-form-item label="城市" prop="city" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.city"
          placeholder="请输入城市"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="区" prop="region" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.region"
          placeholder="请输入区"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="备注" prop="remarks" v-if="gaojiSearch">
        <el-input
          v-model="queryParams.remarks"
          placeholder="请输入备注"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-if="activeName == 'second'"
          type="primary"
          plain
          icon="el-icon-truck"
          size="mini"
          :disabled="multiple"
          @click="batchShipmentList"
          v-hasPermi="['decUser:userReceiveAddress:edit']"
        >批量发货</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['decUser:userReceiveAddress:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="userReceiveAddressList" @selection-change="handleSelectionChange" :cell-style="{padding:'5px 0'}" border>
      <el-table-column type="selection" width="55" align="center" :selectable="checkSelectable" />
      <el-table-column label="序号" type="index" width="50" align="center" />
      <el-table-column label="收货人名称" align="center" prop="name" :show-overflow-tooltip="true" width="100" />
      <el-table-column label="收货人手机号" align="center" prop="phoneNumber" :show-overflow-tooltip="true" width="120" />
      <el-table-column label="邮政编码" align="center" prop="postCode" :show-overflow-tooltip="true" />
      <el-table-column label="处方号" align="center" prop="prescriptionNo" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="省份/直辖市" align="center" prop="province" :show-overflow-tooltip="true" width="120" />
      <el-table-column label="城市" align="center" prop="city" :show-overflow-tooltip="true" />
      <el-table-column label="区" align="center" prop="region" :show-overflow-tooltip="true" />
      <el-table-column label="详细地址(街道)" align="center" prop="detailAddress" :show-overflow-tooltip="true" width="220" />
      
      <el-table-column label="是否为默认" align="center" prop="defaultStatus" :show-overflow-tooltip="true" width="110">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.defaultStatus"
            :active-value = "1"
            :inactive-value = "0"
            @change="handleStatusChange(scope.row)"
          ></el-switch>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remarks" :show-overflow-tooltip="true" width="150" />
      <el-table-column label="发货方式" align="center" prop="deliveryMethod" :show-overflow-tooltip="true">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.delivery_method" :value="scope.row.deliveryMethod" />
          </template>
        </el-table-column>
      <el-table-column label="发货状态" align="center" prop="shippingstatus" :show-overflow-tooltip="true" />
      <el-table-column label="快递订单号" align="center" prop="ordercode" :show-overflow-tooltip="true" width="240" />
      <el-table-column label="快递付费金额" align="center" prop="expressfee" :show-overflow-tooltip="true" width="110" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="100" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-truck"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:prescriptionDetail:edit']"
            v-if="scope.row.shippingstatus == '待发货'"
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

    <!-- 添加或修改用户收货地址对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-row :gutter="10" style="border-bottom: 1px dashed #666;padding: 8px 3px;border-top: 1px dashed #666;margin-bottom: 15px;">
        <el-col :span="24" style="font-size: 16px;margin-bottom: 5px">
          <strong>{{ form.name }}</strong>
          <strong style="margin-left: 15px;">{{ form.phoneNumber }}</strong>
        </el-col>
        <el-col :span="24">
          {{ form.province }}{{ form.city }}{{ form.region }}{{ form.detailAddress }}
        </el-col>
      </el-row>
      <el-table v-loading="prescriptionLoading" :data="prescriptionDetailList" border>
        <el-table-column type="index" label="序号" align="center" />
        <el-table-column label="医院名称" align="center" prop="hospitalName" width="150" :show-overflow-tooltip="true" />
        <el-table-column label="患者姓名" align="center" prop="patientName" :show-overflow-tooltip="true" />
        <el-table-column label="患者年龄" align="center" prop="patientAge" :show-overflow-tooltip="true" />
        <el-table-column label="患者性别" align="center" prop="patientSex" :show-overflow-tooltip="true">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.patientSex" />
          </template>
        </el-table-column>
        <el-table-column label="处方状态" align="center" prop="realtimeStatus" :show-overflow-tooltip="true" width="110">
          <template slot-scope="scope">
            <span>{{ scope.row.realtimeStatus }}</span>
          </template>
        </el-table-column>
        <el-table-column label="设备名称" align="center" :show-overflow-tooltip="true">
          <template slot-scope="scope" v-if="scope.row.deviceDynamicData">
            <span v-for="(dict, index) in dict.type.device_commands" :key="index" v-if="dict.raw.remark == scope.row.deviceDynamicData.device">
              {{ dict.label }}
            </span>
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
        <el-table-column label="处方号" align="center" prop="prescriptionNo" width="180" :show-overflow-tooltip="true" />
        <el-table-column label="病历号" align="center" prop="medicalRecordNo" :show-overflow-tooltip="true" />
        <el-table-column label="反馈意见" align="center" prop="examineFeedback" :show-overflow-tooltip="true" width="220" />
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button plain v-if="form.shippingstatus == '已发货'" type="primary" @click="confirmReceipt" >确认收货</el-button>
          <!-- <el-select  v-if="form.shippingstatus == '待发货'" v-model="form.deliveryMethod" placeholder="请选择发货方式"
            filterable style="width: 100px; padding-right: 10px;">
            <el-option v-for="dict in dict.type.delivery_method" :key="dict.value" :label="dict.label" 
              :value="dict.value"></el-option>
          </el-select> -->
          <el-button v-if="delivered == true" @click="deliveredOpen = true">送达凭证</el-button>

        <el-button plain type="primary" @click="zycxOpen = true">物流信息</el-button>
        <el-button :loading="buttonLoading" type="primary" @click="batchShipment" v-if="form.shippingstatus == '待发货'">发 货</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="中药煎配查询" :visible.sync="zycxOpen" width="700px" append-to-body>
      <!-- 物流信息 -->
      <div class="paddrl">
        <div class="deliverySn" v-if="form.waybillNo">
          <div v-if="form.deliveryMethod === 'sf'" style="display: flex;">
            <!-- <img src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2025/03/24/EMS56x56_20250324092412A041.png" mode="" style="width: 35px;height: 35px;border-radius: 50%;margin-right: 10px;"></img> -->
            <img src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2023/07/29/logo_sf_20230729104817A001.png" mode="" style="width: 35px;height: 35px;border-radius: 50%;margin-right: 10px;"></img>
            <div>
              <p style="font-size: 13px;margin: 0 0 3px;color: #848285;">物流单号: <span>{{ form.waybillNo }}</span></p>
              <p style="font-size: 15px;color: #4e4c4c;margin: 0;">物流公司: 顺丰速运</p>
            </div>
          </div>
          <div v-else-if="form.deliveryMethod === 'tc'" style="display: flex;">
            <!-- <img src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2025/03/24/EMS56x56_20250324092412A041.png" mode="" style="width: 35px;height: 35px;border-radius: 50%;margin-right: 10px;"></img> -->
            <img src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2023/07/29/logo_sf_20230729104817A001.png" mode="" style="width: 35px;height: 35px;border-radius: 50%;margin-right: 10px;"></img>
            <div>
              <p style="font-size: 13px;margin: 0 0 3px;color: #848285;">物流单号: <span>{{ form.waybillNo }}</span></p>
              <p style="font-size: 15px;color: #4e4c4c;margin: 0;">同城派送</p>
            </div>
          </div>
        </div>
        <div class="box2">
          <div class="flow flex-y-center" v-if="form.waybillNo">
            <div class="line"></div>
            <div  v-if="form.deliveryMethod === 'ems'">
              <div class="item flex-y-center" v-for="(item,index) in responseItems" :key="index">
                <div class="dot flex-grow-0"></div>
                <div class="flex-grow-1">
                  <div class="title">{{item.opDesc}}</div>
                  <div class="name">快件已到达{{item.opOrgCity}}</div>
                  <div class="time">{{item.opTime}}</div>
                </div>
              </div>
            </div>
            <div v-else-if="form.deliveryMethod === 'sf'">
              <div class="item flex-y-center" v-for="(item,index) in responseItems" :key="index">
                <div class="dot flex-grow-0"></div>
                <div class="flex-grow-1">
                  <div class="title">{{item.remark}}</div>
                  <div class="name">快件已到达{{item.acceptAddress}}</div>
                  <div class="time">{{item.acceptTotaltime}}</div>
                </div>
              </div>
            </div>
            <div v-else-if="form.deliveryMethod === 'tc'">
              <div class="item flex-y-center" v-for="(item,index) in responseItems" :key="index">
                <div class="dot flex-grow-0"></div>
                <div class="flex-grow-1">
                  <div class="title">{{item.remark}}</div>
                  <div class="name">订单状态：{{item.title}}</div>
                  <div class="name">名称：{{item.name}}</div>
                  <div class="name">联系电话：{{item.tel}}</div>
                  <div class="time">{{item.time}}</div>
                </div>
              </div>
            </div>
          </div>
          <div v-else style="text-align: center;color: #A5A5A5;margin: 30px 0;">
            暂无物流信息~~
          </div>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="zycxOpen = false">关 闭</el-button>
      </div>
    </el-dialog>
    <!--  批量发货添加发货方式发货人 -->
    <el-dialog title="选择发货信息" :visible.sync="deliveryOpenList" width="400px" append-to-body>  
      <el-form ref="deliveryForm" :model="deliveryForm" :rules="shipperRules"  size="small" :inline="true"
        label-width="120px">
        
        <el-form-item label="发货方式：" prop="deliveryMethod">
          <el-select  v-model="deliveryForm.deliveryMethod" placeholder="请选择发货方式"
            filterable >
            <el-option v-for="dict in dict.type.delivery_method" :key="dict.value" :label="dict.label" 
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>

      <el-form-item label="发货人：" prop="shipper">
          <el-input
            v-model="deliveryForm.shipper"
            placeholder="请输入发货人信息"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>

    </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="submitList">确定</el-button>
        <el-button @click="deliveryOpenList = false">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- 单独发货添加发货方式发货人 -->
    <el-dialog title="选择发货信息" :visible.sync="deliveryOpen" width="400px" append-to-body>  
      <el-form ref="ReceiveAddressForm" :model="ReceiveAddressForm" :rules="shipperRules"  size="small" :inline="true"
        label-width="120px">
        
        <el-form-item label="发货方式：" prop="deliveryMethod">
          <el-select  v-model="ReceiveAddressForm.deliveryMethod" placeholder="请选择发货方式"
            filterable >
            <el-option v-for="dict in dict.type.delivery_method" :key="dict.value" :label="dict.label" 
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>

      <el-form-item label="发货人：" prop="shipper">
          <el-input
            v-model="ReceiveAddressForm.shipper"
            placeholder="请输入发货人信息"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>

    </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="submitForm">确定</el-button>
        <el-button @click="deliveryOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <el-dialog title="送达凭证" :visible.syne="deliveredOpen" width="400px" append-to-body :before-close="beforeClose">
        <el-row :gutter="20">
          <el-col :span="8" v-for="(item, index) in imageList" >
            <el-card :body-style="{ padding: '0px' }">
              <el-image  :src="item" class="image" :preview-src-list="imageList"></el-image>
            </el-card>
          </el-col>
        </el-row>
      <div slot="footer" class="dialog-footer">
        <el-button @click="deliveredOpen = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { regionData } from 'element-china-area-data'
import { listPrescriptionDetail } from "@/api/decUser/prescriptionDetail";
import { listUserReceiveAddress, getUserReceiveAddress, delUserReceiveAddress, updateUserReceiveAddress, updateUserReceiveAddressList } from "@/api/decUser/userReceiveAddress";
import { number } from 'echarts';

export default {
  name: "WlPrescription",
  dicts: ['dec_isdaijian', 'dec_delivery_mode', 'sys_user_sex', 'dec_decoction_plan', 'dec_process_type','delivery_method'],
  data() {
    return {
      // 按钮loading
      buttonLoading: false,
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      names: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 用户收货地址表格数据
      userReceiveAddressList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        name: null,
        phoneNumber: null,
        defaultStatus: null,
        postCode: null,
        province: null,
        city: null,
        region: null,
        detailAddress: null,
        remarks: null,
        shippingstatus:'待发货'
      },

      // 表单参数
      form: {},
      // 表单校验
      rules: {
        userId: [
          { required: true, message: "用户id不能为空", trigger: "blur" }
        ],
        name: [
          { required: true, message: "收货人名称不能为空", trigger: "blur" }
        ],
        phoneNumber: [
          { required: true, message: "收货人手机号不能为空", trigger: "blur" }
        ],
        defaultStatus: [
          { required: true, message: "是否为默认不能为空", trigger: "change" }
        ],
        // postCode: [
        //   { required: true, message: "邮政编码不能为空", trigger: "blur" }
        // ],
        yuliu1: [
          { required: true, message: "所在地区不能为空", trigger: "change" }
        ],
        city: [
          { required: true, message: "城市不能为空", trigger: "blur" }
        ],
        region: [
          { required: true, message: "区不能为空", trigger: "blur" }
        ],
        detailAddress: [
          { required: true, message: "详细地址(街道)不能为空", trigger: "blur" }
        ],
        remarks: [
          { required: true, message: "备注不能为空", trigger: "blur" }
        ]
      },
      shipperRules: {
        shipper: [
          { required: true, message: "请输入发货人信息", trigger: "change" }
        ]

      },
      provincesList: regionData, // 选择省市区
      defaultStatusOptions: [{
        label: "否",
        value: 0
      }, {
        label: "是",
        value: 1
      }],
      activeModel: 'flood',
      gaojiSearch: false, // 是否显示高级搜索内容
      responseItems: [], // 物流列表
      zycxOpen: false, // 物流信息是否显示
      prescriptionLoading: false, // 处方加载
      prescriptionDetailList: [], // 处方详情列表
      ReceiveAddressForm: {
        id: '',
        hospitalName: '',
        pairs: 0,
        totalAmount: 0,
        ids: [],
        prescriptionNo: null,
        deliveryMethod: 'tc',
      }, // 更改发货信息
      selectionlist: [], // 选中的列表
      deliveryOpen:false, // 选择发货方式弹窗
      deliveryOpenList:false, // 批量选择发货方式弹窗
      deliveryForm: {
        deliveryMethod:'tc', // 选择发货方式
        shipper: null, // 发货人
      },
      activeName: 'second', // tab切换 
      delivered:false, // 是否送达
      imageList: [], // 送达凭证列表
      deliveredOpen: false, // 送达凭证弹窗
      // 日期范围
      dateRange: [],
    };
  },
  created() {
    this.getList();
  },
  methods: {
    beforeClose() {
      this.deliveredOpen = false;

    },
    // 确认到达前台
    confirmArrival() {
      this.$modal.confirm('处方药品已到达？').then(() => {
        this.loading = true;
        this.ReceiveAddressForm.shippingstatus = '待发货';
        return updateUserReceiveAddress(this.ReceiveAddressForm);
      }).then(response => {
        this.$modal.msgSuccess("确认成功");
        this.open = false;
        this.getList();  //
      }).finally(() => {
        this.$modal.msgSuccess("确认失败");
        this.open = false;
        this.loading = false;
      });
    },
    // 确认收货
    confirmReceipt() {
      this.$modal.confirm('确认要确认收货吗？').then(() => {
        this.loading = true;
        this.ReceiveAddressForm.shippingstatus = '已收货';
        return updateUserReceiveAddress(this.ReceiveAddressForm);
      }).then(response => {
        this.$modal.msgSuccess("确认收货成功");
        this.open = false;
        this.getList();  //
      }).finally(() => {
        this.$modal.msgSuccess("确认收货失败");
        this.open = false;
        this.loading = false;
      });
    },
    // 批量发货选择发货方式发货人
    batchShipmentList(){
      if (this.selectionlist.length === 0) {
        this.$modal.msgWarning("请至少选择一条记录");
        return;
      }
      let ids = '';
      this.selectionlist.forEach(item => {
        ids += item.id + ',';
      });
      this.prescriptionDetailList = [];
      listPrescriptionDetail({addressIds: ids}).then(response => {
        this.prescriptionDetailList = response.rows;
      });
      
      this.deliveryOpenList = true;
    },
    // 单独发货选择发货方式发货人
    batchShipment(){
      this.deliveryOpen = true;
    },
    /** 提交批量发货 */
    submitList() {
      let prescriptionNo = '';
      let msg = '确认要批量发货选中的记录吗？';
      this.prescriptionDetailList.forEach(item => {
        if(item.realtimeStatus != '待发货'){
          prescriptionNo+=item.prescriptionNo+',';
        }
      });
      if(prescriptionNo.length > 0){
        msg = "处方号为"+prescriptionNo+"的处方前台未确认，是否发货?";
      }
      this.$refs["deliveryForm"].validate(valid => {
        if(valid){
          this.$modal.confirm(msg).then(() => {
            this.loading = true;
            return updateUserReceiveAddressList(this.selectionlist,this.deliveryForm.deliveryMethod,this.deliveryForm.shipper);
          }).then(response => {
            this.$modal.msgSuccess("批量发货成功");
            this.getList();  // 刷新列表
            this.selectionlist = [];  // 清空选中

          }).catch(error => {
            if (error !== 'cancel') {  // 忽略用户取消的情况

              this.$modal.msgError("批量发货失败: " + (error.message || '未知错误'));
            }
          }).finally(() => {
            this.deliveryOpenList = false;
            this.loading = false;
          });
        }

      });

    },
    checkSelectable(row, index) {
      // 只有当 shippingstatus 为 '待发货' 时才允许选择
      return row.shippingstatus === '待发货';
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
    handleChange(value) {
      this.form.province = value[0];
      this.form.city = value[1];
      this.form.region = value[2];
      this.form.cantCode = this.$refs['cascader'].getCheckedNodes()[0].data.value;
    },
    /** 查询用户收货地址列表 */
    getList() {
      this.loading = true;
      listUserReceiveAddress(this.queryParams).then(response => {
        this.userReceiveAddressList = response.rows;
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
        userId: null,
        name: null,
        phoneNumber: null,
        defaultStatus: 0,
        postCode: null,
        province: null,
        city: null,
        region: null,
        detailAddress: null,
        remarks: null,
        yuliu1: []
      };
      this.ReceiveAddressForm = {
        id: '',
        hospitalName: '',
        pairs: 0,
        totalAmount: 0,
        ids: [],
        prescriptionNo: null
      }
      this.resetForm("form");
    },
    handleClick(tab) {
      if (tab.index == 0) {
        this.queryParams.shippingstatus = '待发货';
      } else if (tab.index == 1) {
        this.queryParams.shippingstatus = '已发货';
      } else if (tab.index == 2) {
        this.queryParams.shippingstatus = '已收货';
      }else {
        this.queryParams.shippingstatus = '';
      }

      this.queryParams.pageNum = 1;
      this.getList()
    },
    /** 搜索按钮操作 */
    handleQuery() {

      this.queryParams.pageNum = 1;
      if (this.dateRange && this.dateRange.length > 0) {
        this.queryParams.beginDeliveryTime = this.dateRange[0];
        this.queryParams.endDeliveryTime = this.dateRange[1];
      } else {
        this.queryParams.beginDeliveryTime = undefined;
        this.queryParams.endDeliveryTime = undefined;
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
      this.names = selection.map(item => item.name)
      this.single = selection.length!==1
      this.multiple = !selection.length
      this.selectionlist = selection;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加用户收货地址";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.prescriptionLoading = true;
      this.reset();
      const id = row.id || this.ids;

      listPrescriptionDetail({addressId: id}).then(response => {
        this.prescriptionLoading = false;
        this.prescriptionDetailList = response.rows;
        this.prescriptionDetailList.forEach(item => {
          this.ReceiveAddressForm.pairs += item.pairs;
          this.ReceiveAddressForm.totalAmount += (Number(item.totalAmount) * 10000 / 10000);
          this.ReceiveAddressForm.hospitalName = item.hospitalName;
          this.ReceiveAddressForm.ids.push(item.id)
        });
      });
      getUserReceiveAddress(id).then(response => {
        this.loading = false;
        this.form = response.data;
        this.ReceiveAddressForm.id = this.form.id;
        this.ReceiveAddressForm.prescriptionNo = this.form.prescriptionNo;
        this.ReceiveAddressForm.phoneNumber = this.form.phoneNumber;
        this.ReceiveAddressForm.detailAddress = this.form.detailAddress;
        this.ReceiveAddressForm.defaultStatus = this.form.defaultStatus;
        this.ReceiveAddressForm.remarks = this.form.remarks;
        this.ReceiveAddressForm.province = this.form.province;
        this.ReceiveAddressForm.city = this.form.city;
        this.ReceiveAddressForm.region = this.form.region;
        this.ReceiveAddressForm.cantCode = this.form.cantCode;
        this.ReceiveAddressForm.postCode = this.form.postCode;
        this.ReceiveAddressForm.userId = this.form.userId;
        this.ReceiveAddressForm.name = this.form.name;
        this.ReceiveAddressForm.ordercode = this.form.ordercode;

        this.open = true;
        this.title = "发货地址";
        // 默认发同城
        if(this.form.shippingstatus === '待发货'){
          this.form.deliveryMethod ='tc';
          this.ReceiveAddressForm.deliveryMethod = 'tc';
        }
        this.delivered = false;
        if (this.form.deliveryMethod === 'tc') {
          this.responseItems = JSON.parse(this.form.huicanbw).data;
          this.delivered = this.responseItems.some(x => {
            return x.type === "16";
          });
        } else {
          this.responseItems = JSON.parse(this.form.huicanbw).result;
        }
        // this.responseItems = JSON.parse(JSON.parse(this.form.huicanbw).retBody).responseItems.reverse();
        if(this.delivered){
          this.imageList = JSON.parse(this.form.voucher);
        }
        console.log(this.imageList)
      });
    },
    /** 提交按钮 */
    submitForm() {
      let that = this;
      that.buttonLoading = true;
      if (!that.ReceiveAddressForm.totalAmount) {
        that.ReceiveAddressForm.totalAmount = 0;
      }
      this.ReceiveAddressForm.deliveryMethod = this.form.deliveryMethod
      let prescriptionNo = '';
      let msg = '请确认是否开始发货?';
      this.prescriptionDetailList.forEach(item => {
        if(item.realtimeStatus != '待发货'){
          prescriptionNo+=item.prescriptionNo+',';
        }
      });
      if(prescriptionNo.length > 0){
        msg = "处方号为"+prescriptionNo+"的处方前台未确认，是否发货?";
      }
      that.$modal.confirm(msg).then(function() {
        return updateUserReceiveAddress(that.ReceiveAddressForm);
      }).then(() => {
        that.$modal.msgSuccess("发货成功");
        that.open = false;
        that.buttonLoading = false;
        that.getList();
      }).catch(function() {
        that.buttonLoading = false;
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      const names = row.name || this.names;
      this.$modal.confirm('是否确认删除收货人名称为"' + names + '"的数据项？').then(() => {
        this.loading = true;
        return delUserReceiveAddress(ids);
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
      this.download('decUser/userReceiveAddress/export', {
        ...this.queryParams
      }, `userReceiveAddress_${new Date().getTime()}.xlsx`)
    },
    handleStatusChange(row) {
      row.defaultStatus = !row.defaultStatus
    },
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
.cityWidth /deep/ .el-cascader {
  width: 100%;
}
.paddrl {
  padding: 10px;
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
.el-table ::-webkit-scrollbar {
  height: 12px;
}
.image {
    width: 100%;
    display: block;
  }
</style>