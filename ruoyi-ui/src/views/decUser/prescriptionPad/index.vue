<template>
  <div class="app-container" style="max-width: 720px;margin: 0 auto;">
    <!-- <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch || total == 0" @submit.native.prevent>
      <el-form-item label="手机号码" prop="prescriptionNo" class="widthflex">
        <el-input
          v-model="queryParams.patientPhone"
          placeholder="请输入手机号码"
          clearable
          @keyup.enter.native="handleUpdate"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" size="mini" @click="handleUpdate">搜索</el-button>
      </el-form-item>
    </el-form> -->

    <!-- 处方笺 -->
    <div>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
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
              <el-col :span="12">姓名：{{ form.patientName }}</el-col>
              <el-col :span="12">年龄：{{ form.patientAge }}</el-col>
              <el-col :span="12">处方号：{{ form.medicalRecordNo }}</el-col>
              <el-col :span="12">手机：{{ form.patientPhone }}</el-col>
            </el-row>
            <el-row class="colors" style="padding-top: 2px;">
              <el-col :span="24">病历号：{{ form.medicalRecordNo }}</el-col>
              <el-col :span="24">科室：{{ form.deptName }}</el-col>
              <!-- <el-col :span="12">费别：{{ form.person }}</el-col>
              <el-col :span="12">日期：{{ form.personTel }}</el-col> -->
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
                  <div>{{ item.drugName }}<span style="margin-left: 5px">{{ Number(item.drugAmount) }}g</span></div>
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
    </div>
  </div>
</template>

<script>
import html2canvas from 'html2canvas'
import { listNewPrescriptionDetail, getlistNewPrescriptionDrug } from "@/api/decUser/prescriptionDetail";

export default {
  name: "PrescriptionDetail",
  data() {
    return {
      queryParams: {
        patientPhone: null
      },
      showSearch: false,
      form: {},
      PrescriptionDrugList: [],
      total: 0
    };
  },
  created() {
    document.title = '处方笺';
    if (window.location.search) {
      this.showSearch = false;
      this.queryParams.patientPhone = window.location.search.split('=')[1];
      this.handleUpdate()
    } else {
      this.showSearch = true;
    }
  },
  methods: {
    /** 修改按钮操作 */
    handleUpdate() {
      const patientPhones = {
        patientPhone: this.queryParams.patientPhone
      }
      listNewPrescriptionDetail(patientPhones).then(res => {
        this.form = res.rows[0];
        getlistNewPrescriptionDrug({pageNum: 1, pageSize: 50, prescriptionDetailId: this.form.id}).then(response => {
          this.PrescriptionDrugList = response.rows;
          this.total = response.total;
        });
      });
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
    }
  }
};
</script>
<style scoped>
.app-container {
  padding: 15px 5px 5px;
  background: #FFFFFF;
}
.widthflex /deep/ .el-form-item__content {
  width: calc(100vw - 160px);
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
  height: 850px;
  padding: 5px;
  display: flex;
  flex-direction: column;
}
.drug {
  margin-bottom: 20px;
  position: relative;
  width: 33.3%;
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
</style>