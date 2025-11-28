<template>
  <div class="app-container" style="max-width: 720px;margin: 0 auto;">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch || total == 0" @submit.native.prevent>
      <el-form-item label="手机号码" prop="prescriptionNo" class="widthflex">
        <el-input
          v-model="queryParams.patientPhone"
          placeholder="请输入手机号码"
          clearable
          @keyup.enter.native="getList"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click.stop="getList">搜索</el-button>
      </el-form-item>
    </el-form>

    <div>
      <div class="liDemo contentDetails" v-for="(item, index) in listDetail" :key="index" @click.stop="getGocfj(item)">
        <SlideToDel
          @onClick="getGoliucheng(item)"
          @onSlide="onSlide"
          :sliderId="item.id"
          :curSlideID="curSlideID"
          :handles="handles"
          :sensitivity="sensitivity"
        >
          <div class="df fg1 f-ac">
            <!-- <p class="df fg1"> -->
              <div class="contentDetail">
                <span>{{ item.patientName }}</span>
                <span style="margin-left: 15px;">[医:{{item.doctorName}}]</span>
                <span v-if="item.patientSex == '0'" style="color: #1776FE;margin-left: 15px;">男</span>
                <span v-else-if="item.patientSex == '1'" style="color: #E67A8E;margin-left: 15px;">女</span>
                <span v-else-if="item.patientSex == '2'" style="color: #ccc;margin-left: 15px;">未知</span>
                <span style="margin-left: 15px;">({{item.deptName}})</span>
              </div>
              <div class="contentDetail">
                <span style="color: #4A83B6;">{{item.patientPhone}}</span>
                
                <span style="margin-left: 15px;">医院名称: {{item.hospitalName}}</span>
              </div>
              <div class="contentDetail">
                <span v-if="item.diagName">诊断: {{item.diagName}}</span>
              </div>
            <!-- </p> -->
          </div>
        </SlideToDel>
      </div>
      <!-- <div v-for="(item, index) in listDetail" :key="index" @click="getGoInfo(item)" class="contentDetail">
        <p><span>{{ item.doctorName }}</span><span style="margin: 0 10px;display: inline-block;">{{ item.patientAge }}</span><span v-if="item.patientSex == 0">男</span><span v-if="item.patientSex == 1">女</span></p>
        <p>医院名称： {{ item.hospitalName }}</p>
        <p>处方号： {{ item.prescriptionNo }}</p>
        <p>医生名称： {{ item.doctorName }}</p>
        <p>诊断名称： {{ item.diagName }}</p>
        <p>手机号码： {{ item.patientPhone }}</p>
        <p>科室名称： {{ item.deptName }}</p>
      </div> -->
    </div>
  </div>
</template>

<script>
import SlideToDel from "@/components/SlideToDel/index.vue";
import { listNewPrescriptionDetail, getlistNewPrescriptionDrug } from "@/api/decUser/prescriptionDetail";

export default {
  name: "PrescriptionDetail",
  components: {
    SlideToDel,
  },
  data() {
    return {
      queryParams: {
        patientPhone: null
      },
      showSearch: false,
      listDetail: [],
      total: 0,
      nihao: "bushiba",
      curSlideID: null,
      handles: [
        { title: "处方流程", id: 0 }
      ],
      sensitivity: 3
    };
  },
  created() {
    document.title = '处方详情';
    if (window.location.search) {
      this.showSearch = false;
      this.queryParams.patientPhone = window.location.search.split('=')[1];
      this.getList()
    } else {
      this.showSearch = true;
    }
  },
  methods: {
    /** 修改按钮操作 */
    getList() {
      const patientPhones = {
        patientPhone: this.queryParams.patientPhone
      }
      listNewPrescriptionDetail(patientPhones).then(res => {
        this.listDetail = res.rows;
        this.total = res.total;
      });
    },
    getGoInfo(item) {
      this.form = item;
      this.open = true;
    },
    getGocfj(item) { // 处方笺
      this.$router.push('/prescriptionPad?patientPhone=' + item.patientPhone);
    },
    getGoliucheng(item) { // 处方流程
      this.$router.push('/prescriptionProcess?prescriptionNo=' + item.prescriptionNo + '&patientName=' + item.patientName);
    },
    onSlide(val) {// 监听当前滑动的哪个slider组件
      console.log("csx onSlide val:", val);
      this.curSlideID = val;
    },
  }
};
</script>
<style scoped>
.app-container {
  padding: 15px 15px 5px;
  background: #FFFFFF;
}
.widthflex /deep/ .el-form-item__content {
  width: calc(100vw - 180px);
}
.contentDetails {
  width: 100%;
  padding: 10px 8px 10px;
  border-bottom: 1px dashed #777777;
}
/* .contentDetails:last-child {
  border-bottom: 0;
} */
.contentDetails p {
  margin: 8px 0;
}
.contentDetail {
  width: 100%;
  margin-bottom: 5px;
  line-height: normal;
}
.contentDetail span {
  display: inline-block;
}
/* 右滑 */
html,
body,
#app {
  height: 100%;
}
 
#app {
  font-family: "Avenir", Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
  background: rgba(220, 220, 220);
}
 
ul,
li {
  list-style-type: none;
  margin: 0;
  padding: 0;
}
 
.liDemo {
  color: #000;
  margin-bottom: 3px;
  height: 100px;
  line-height: 100px;
}
 
.img {
  width: 20%;
  height: auto;
  margin: 5px;
}
 
.df {
  display: flex;
  display: -webkit-flex;
  flex-wrap: wrap;
}
.fg1 {
  flex-grow: 1;
}
.f-ac {
  align-content: center;
  -webkit-align-content: center;
}
.f-js {
  justify-content: flex-start;
  -webkit-justify-content: flex-start;
}
.f-jc {
  justify-content: center;
  -webkit-justify-content: center;
}
</style>