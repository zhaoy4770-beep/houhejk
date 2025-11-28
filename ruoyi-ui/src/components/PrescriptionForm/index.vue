<template>
    <div>
        <!-- 处方笺 -->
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
                            <el-col :span="6"><qrcode-vue :text="prescriptionData.prescriptionNo" :size="60"
                                    style="display: inline-block;"></qrcode-vue></el-col>
                            <el-col :span="14">
                                <h2 style="margin: 10px; display: flex; align-items: center;">
                                    {{ prescriptionData.hospitalName }}
                                    <dict-tag :options="dict.type.dec_prescription_type"
                                        :value="prescriptionData.prescriptionType" />处方笺
                                </h2>
                            </el-col>
                            <el-col :span="4"> <canvas ref="barcodeCanvas"
                                    style="display: inline-block; width: 200px;"></canvas></el-col>
                        </el-row>
                    </div>
                    <el-row class="colors marginbor" style="padding-bottom: 2px;">
                        <el-col :span="4">姓名：{{ prescriptionData.patientName }}</el-col>
                        <el-col :span="3"><span style="display: flex; align-items: center;">性别：<dict-tag
                                    :options="dict.type.sys_user_sex" :value="prescriptionData.patientSex"
                                    style="margin-left: 2px;" /></span></el-col>
                        <el-col :span="3">年龄：{{ prescriptionData.patientAge }}</el-col>
                        <el-col :span="7">处方号：{{ prescriptionData.prescriptionNo }}</el-col>
                        <el-col :span="7">日期：{{ prescriptionData.prescriptionTime }}</el-col>
                    </el-row>
                    <el-row class="colors" style="padding-top: 2px;">
                        <!--              <el-col :span="8">病历号：{{ prescriptionData.medicalRecordNo }}</el-col>-->
                        <el-col :span="10">科室：{{ prescriptionData.deptName }}</el-col>
                        <el-col :span="14">付数：{{ prescriptionData.pairs }}</el-col>
                        <!-- <el-col :span="7">费别：{{ prescriptionData.person }}</el-col> -->
                        <!-- <el-col :span="7">日期：{{ prescriptionData.personTel }}</el-col> -->
                    </el-row>
                    <el-row class="colors">
                        <el-col :span="10">中医诊断：{{ prescriptionData.diagName }}</el-col>
                        <el-col :span="14">西医诊断：{{ prescriptionData.wesDiagName }}</el-col>
                    </el-row>
                    <!-- <el-row class="colors">
              <el-col :span="24">病历号：{{ prescriptionData.medicalRecordNo }}</el-col>
            </el-row> -->
                    <el-row class="colors" style="padding-bottom: 2px;">
                        <el-col :span="24">地址：{{ prescriptionData.addressId }}</el-col>
                    </el-row>
                    <el-row class="colors marginbor" style="padding-bottom: 2px;">
                        <el-col :span="24">手机：{{ prescriptionData.patientPhone }}</el-col>
                    </el-row>
                </el-row>
                <el-row>
                    <el-row>
                        <div class="rp">Rp</div>
                        <div class="row wrap">
                            <div class="row drug" v-for="(item, index) in PrescriptionDrugList" :key="index">
                                <div class="column center end left">
                                    <div class="rowSpan">{{ item.usage }}</div>
                                    <div style="display: flex; align-items: flex-start;">
                                        <span class="rowSpan">{{ item.drug_name }}</span>
                                        <div style="position: relative; margin: 0 1px;">
                                            <div style="position: absolute; top: -10px; font-size: 12px;">
                                                <div v-if="item.remarks" class="rowSpan">{{ item.remarks }}</div>
                                                <div :style="{ 'margin-top': item.remarks ? '13px' : '28px' }"
                                                    v-if="item.vis_docsign_flag == 0">
                                                    <img :src="`data:image/png;base64,${prescriptionData.visDocsign}`"
                                                        class="visDoc" />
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
                    <el-col :span="12">付数：{{ prescriptionData.pairs }}</el-col>
                    <el-col :span="12">频次：{{ prescriptionData.frequency }}</el-col>
                </el-row>
                <el-row class="colors marginbor">
                    <el-col :span="12"><span style="display: flex; align-items: center;">煎法：<dict-tag
                                :options="dict.type.dec_isdaijian"
                                :value="prescriptionData.isdaijian" /></span></el-col>
                    <el-col :span="12">用法：{{ prescriptionData.usemethod }}</el-col>
                </el-row>
                <el-row class="colors" style="padding-top: 2px;">
                    <el-col :span="8">医师：<span class="underline">{{ prescriptionData.doctorName }}</span></el-col>
                    <el-col :span="8">审核：<span class="underline"></span></el-col>
                    <el-col :span="8">金额：{{ prescriptionData.totalAmount }}</el-col>
                </el-row>
                <el-row class="colors" style="padding-top: 2px;">
                    <el-col :span="8">调配：<span class="underline"></span></el-col>
                    <el-col :span="8">核对：<span class="underline"></span></el-col>
                    <el-col :span="8">发药：<span class="underline"></span></el-col>
                </el-row>
                <p>除主诊医师特别注明外，处方仅当日有效。按卫生部规定，药房药品一经发出，不得退换</p>
            </div>
        </div>
    </div>

</template>

<script>
// 引入 qrcode.js 库PrescriptionForm
import QRCode from 'qrcode.js'
import QrcodeVue from 'vue-qrcode-component'
import JsBarcode from 'jsbarcode'
import { getDicts } from "@/api/system/dict/data";

export default {
    name: 'PrescriptionNote',
    components: {
        QrcodeVue
    },
    props: {
        visible: {
            type: Boolean,
            default: false
        },
        prescriptionData: {
            type: Object,
            required: true
        },
        title: {
            type: String,
            default: '处方笺'
        }
    },
    data() {
        return {
            dict: {
                type: {
                    sys_user_sex: [],
                    dec_prescription_type: [],
                    dec_isdaijian: []
                }
            }
        }
    },
    created() {
        this.getDicts("sys_user_sex").then(response => {
            this.dict.type.sys_user_sex = response.data;
        });
        this.getDicts("dec_prescription_type").then(response => {
            this.dict.type.dec_prescription_type = response.data;
        });
        this.getDicts("dec_isdaijian").then(response => {
            this.dict.type.dec_isdaijian = response.data;
        });
    },
    methods: {
        handlePrint() {
            this.$emit('print', 'container')
        },
        handleSave() {
            this.$emit('save', 'container', '处方笺')
        }
    }
}
</script>

<style scoped>
.fuwudb {
    padding: 10px;
}

.colors {
    font-size: 14px;
    line-height: 24px;
}

.marginbor {
    border-bottom: 1px solid #000;
}

.underline {
    text-decoration: underline;
}

/* 其他样式保持不变 */
</style>