<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="处方号" prop="Code">
        <el-input
          v-model="queryParams.Code"
          placeholder="请输入处方号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="患者姓名" prop="Patient">
        <el-input
          v-model="queryParams.Patient"
          placeholder="请输入患者姓名"
          clearable
          @keyup.enter.native="handleQuery"
          style="width: 120px;"
        />
      </el-form-item>
      <el-form-item  label="创建时间" >
          <el-date-picker v-model="dateRange" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss" type="daterange"
            range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
            :default-time="['00:00:00', '23:59:59']"></el-date-picker>
      </el-form-item>
      <!-- <el-form-item label="创建时间" prop="PrescribeTime">
        <el-date-picker clearable
          v-model="queryParams.PrescribeTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择创建时间">
        </el-date-picker>
      </el-form-item> -->
      <el-form-item label="医生名称" prop="PhysicianName">
        <el-input
          v-model="queryParams.PhysicianName"
          placeholder="请输入医生名称"
          clearable
          @keyup.enter.native="handleQuery"
                    style="width: 120px;"
        />
      </el-form-item>
      <!-- <el-form-item label="手机号" prop="Phone">
        <el-input
          v-model="queryParams.Phone"
          placeholder="请输入患者手机号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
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
          v-hasPermi="['dec:ptParticle:add']"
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
          v-hasPermi="['dec:ptParticle:edit']"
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
          v-hasPermi="['dec:ptParticle:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dec:ptParticle:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ptParticleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="处方号" align="center" prop="code" />
      <el-table-column label="患者姓名" align="center" prop="patient" />
      <el-table-column label="患者年龄	" align="center" prop="ageYear" />
      <el-table-column label="性别" align="center" prop="sex" />
      <el-table-column label="创建时间" align="center" prop="prescribeTime" width="180">

      </el-table-column>
      <el-table-column label="处方总金额" align="center" prop="totalPrice" />
      <el-table-column label="科室名称" align="center" prop="department" />
      <el-table-column label="医生名称" align="center" prop="physicianName" />
      <el-table-column label="患者手机号" align="center" prop="phone" />
      <el-table-column label="床号" align="center" prop="bed" />
      <el-table-column label="配送方式" align="center" prop="deliveryWay" />
      <el-table-column label="处方备注" align="center" prop="description" />
      <el-table-column label="副数" align="center" prop="days" />
      <el-table-column label="用药频率" align="center" prop="frequency" />
      <el-table-column label="服用方法" align="center" prop="takeMode" />
      <el-table-column label="剂量是否以饮片量为准" align="center" prop="baseOnHerbDose" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dec:ptParticle:edit']"
          >查看</el-button>
          <!-- <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dec:ptParticle:remove']"
          >删除</el-button> -->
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

    <!-- 添加或修改颗粒处方对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body class="prescription-dialog">
  <el-form ref="form" :model="form" :rules="rules" label-width="120px" label-position="right">
    <el-row :gutter="20">
      <!-- 左侧表单列 -->
      <el-col :span="12">
        <el-form-item label="处方号" prop="code">
          <el-input v-model="form.code" placeholder="请输入处方号" clearable />
        </el-form-item>
        
        <el-form-item label="患者姓名" prop="patient">
          <el-input v-model="form.patient" placeholder="请输入患者姓名" clearable />
        </el-form-item>
        
        <el-form-item label="患者年龄" prop="ageYear">
          <el-input v-model="form.ageYear" placeholder="请输入患者年龄" clearable>
            <template slot="append">岁</template>
          </el-input>
        </el-form-item>
        
        <el-form-item label="创建时间" prop="prescribeTime">
          <el-date-picker 
            v-model="form.prescribeTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择创建时间"
            style="width: 100%"
            clearable>
          </el-date-picker>
        </el-form-item>
        
        <el-form-item label="处方总金额" prop="totalPrice">
          <el-input v-model="form.totalPrice" placeholder="请输入处方总金额" clearable>
            <template slot="append">元</template>
          </el-input>
        </el-form-item>
        
        <el-form-item label="科室名称" prop="department">
          <el-input v-model="form.department" placeholder="请输入科室名称" clearable />
        </el-form-item>
      </el-col>
      
      <!-- 右侧表单列 -->
      <el-col :span="12">
        <el-form-item label="医生名称" prop="physicianName">
          <el-input v-model="form.physicianName" placeholder="请输入医生名称" clearable />
        </el-form-item>
        
        <el-form-item label="患者手机号" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入患者手机号" clearable />
        </el-form-item>
        
        <el-form-item label="床号" prop="bed">
          <el-input v-model="form.bed" placeholder="请输入床号" clearable />
        </el-form-item>
        
        <el-form-item label="配送方式" prop="deliveryWay">
          <el-select v-model="form.deliveryWay" placeholder="请选择配送方式" style="width: 100%">
            <el-option label="快递" :value="'0'" />
            <el-option label="自取" :value="'1'" />
            <el-option label="院内" :value="'2'" />
          </el-select>
        </el-form-item>
        
        <el-form-item label="副数" prop="days">
          <el-input-number v-model="form.days" :min="1" controls-position="right" style="width: 100%" />
        </el-form-item>
        
        <el-form-item label="用药频率" prop="frequency">
          <el-input v-model="form.frequency" placeholder="请输入用药频率" clearable />
        </el-form-item>
      </el-col>
    </el-row>
    
    <!-- 全宽表单项 -->
    <el-row :gutter="20">
      <el-col :span="24">
        <el-form-item label="服用方法" prop="takeMode">
          <el-select v-model="form.takeMode" placeholder="请选服用方法" style="width: 100%">
            <el-option label="内服" :value="0" />
            <el-option label="外用" :value="1" />
            <el-option label="其他" :value="-1" />
          </el-select>
        </el-form-item>
        
        <el-form-item label="处方备注" prop="description">
          <el-input 
            v-model="form.description" 
            type="textarea" 
            :rows="2" 
            placeholder="请输入处方备注" 
            clearable />
        </el-form-item>
        
        <el-form-item label="以饮片量为准" prop="baseOnHerbDose">

          <el-input v-model="form.baseOnHerbDose" placeholder="请输入剂量是否以饮片量为准" />

        </el-form-item>
      </el-col>
    </el-row>
  </el-form>
  
  <!-- 药品表格 -->
  <div class="drug-table-container">
    <div class="table-title">药品明细</div>
    <el-table 
      v-loading="PrescriptionDrugLoading" 
      :data="detailParticleList" 
      border 
      stripe
      :cell-style="cellStayle"
      style="width: 100%">
      <el-table-column label="药品名称" align="center" prop="name" width="150" />
      <el-table-column label="药品数量" align="center" prop="herbDose">
        <template slot-scope="scope">
          <el-tag type="info">{{ Number(scope.row.herbDose) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="所需总数量" align="center">
        <template slot-scope="scope">
          <el-tag type="primary">{{ Number((Number(scope.row.herbDose) * Number(form.pairs || 1)).toFixed(2)) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="颗粒序号" align="center" prop="indexNo" width="150" />
      <el-table-column label="药品单位" align="center" prop="unit" />
    </el-table>
  </div>
  
  <!-- 底部按钮 -->
  <div slot="footer" class="dialog-footer">
    <!-- <el-button type="primary" plain @click="handlePrint">打 印</el-button> -->
    <el-button @click="cancel">取 消</el-button>
  </div>
</el-dialog>
  </div>
</template>

<script>
import { listPtParticle, getPtParticle, delPtParticle, addPtParticle, updatePtParticle } from "@/api/dec/ptParticle";
import { listDetailParticle, getDetailParticle, delDetailParticle, addDetailParticle, updateDetailParticle } from "@/api/dec/detailParticle";

export default {
  name: "PtParticle",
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
      // VIEW表格数据
      ptParticleList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      dateRange: [],
      detailParticleList:[],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        Code: undefined,
        Patient: undefined,
        PrescribeTime: undefined,
        PhysicianName: undefined,
        Phone: undefined,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        PrescriptionId: [
          { required: true, message: "不能为空", trigger: "blur" }
        ],
        Code: [
          { required: true, message: "处方号不能为空", trigger: "blur" }
        ],
        Patient: [
          { required: true, message: "患者姓名不能为空", trigger: "blur" }
        ],
        AgeYear: [
          { required: true, message: "患者年龄	不能为空", trigger: "blur" }
        ],
        Sex: [
          { required: true, message: "不能为空", trigger: "change" }
        ],
        PrescribeTime: [
          { required: true, message: "创建时间不能为空", trigger: "blur" }
        ],
        TotalPrice: [
          { required: true, message: "处方总金额不能为空", trigger: "blur" }
        ],
        Department: [
          { required: true, message: "科室名称不能为空", trigger: "blur" }
        ],
        PhysicianName: [
          { required: true, message: "医生名称不能为空", trigger: "blur" }
        ],
        Phone: [
          { required: true, message: "患者手机号不能为空", trigger: "blur" }
        ],
        Bed: [
          { required: true, message: "床号不能为空", trigger: "blur" }
        ],
        DeliveryWay: [
          { required: true, message: "配送方式	0:快递、1:自取、2:院内不能为空", trigger: "blur" }
        ],
        Description: [
          { required: true, message: "处方备注不能为空", trigger: "blur" }
        ],
        Days: [
          { required: true, message: "副数不能为空", trigger: "blur" }
        ],
        Frequency: [
          { required: true, message: "用药频率不能为空", trigger: "blur" }
        ],
        takeMode: [
          { required: true, message: "服用方法不能为空", trigger: "blur" }
        ],
        BaseOnHerbDose: [
          { required: true, message: "不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询VIEW列表 */
    getList() {
      this.loading = true;
      listPtParticle(this.queryParams).then(response => {
        this.ptParticleList = response.rows;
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
        PrescriptionId: undefined,
        Code: undefined,
        Patient: undefined,
        AgeYear: undefined,
        Sex: undefined,
        PrescribeTime: undefined,
        TotalPrice: undefined,
        Department: undefined,
        PhysicianName: undefined,
        Phone: undefined,
        Bed: undefined,
        DeliveryWay: undefined,
        Description: undefined,
        Days: undefined,
        Frequency: undefined,
        takeMode: undefined,
        BaseOnHerbDose: undefined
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
      this.ids = selection.map(item => item.prescriptionId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加VIEW";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.loading = true;
      this.reset();
      const PrescriptionId = row.prescriptionId || this.ids
      // this.form = row

      getPtParticle(PrescriptionId).then(response => {
        this.loading = false;
        this.form = response.data;
        this.open = true;
        this.title = "查询详情";
          listDetailParticle({'prescriptionId':row.prescriptionId}).then(response => {
          this.detailParticleList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.buttonLoading = true;
          if (this.form.prescriptionId != null) {
            updatePtParticle(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).finally(() => {
              this.buttonLoading = false;
            });
          } else {
            addPtParticle(this.form).then(response => {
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
      const PrescriptionIds = row.prescriptionId || this.ids;
      this.$modal.confirm('是否确认删除VIEW编号为"' + PrescriptionIds + '"的数据项？').then(() => {
        this.loading = true;
        return delPtParticle(PrescriptionIds);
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
      this.download('dec/ptParticle/export', {
        ...this.queryParams
      }, `ptParticle_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
