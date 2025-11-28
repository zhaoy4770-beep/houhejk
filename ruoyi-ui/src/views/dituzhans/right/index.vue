<template>
    <div id="container">
        <div class="item top">
            <CustomSpan>近七日处方趋期</CustomSpan>
            <Shang :prescriptionData="prescriptionData" />
        </div>
        <div class="item middle">
            <CustomSpan>近七日常用饮片品种</CustomSpan>
            <Zhong :listPrescriptionDrug="listPrescriptionDrug" />
        </div>
        <div class="item bottom">
            <CustomSpan>近七日患者年龄分析</CustomSpan>
            <Xia :prescriptionData="prescriptionData" />
        </div>
    </div>
</template>

<script>
import Shang from './shang';
import Zhong from './zhong';
import Xia from './xia';
import CustomSpan from '@/components/CustomSpan';

export default {
    name: "listNewPrescriptionDetail",
    components: {
        Zhong,
        Shang,
        Xia,
        CustomSpan
    },
    props: {
        prescriptionData: {
            type: Array,
            default: () => []
        },
        listPrescriptionDrug: {
            type: Array,
            default: () => []
        }
    },
    data() {
        return {
            queryParams: {
                warehouseName: undefined,
                drugPlace: undefined,
            },
            listNewPrescriptionDetail: [],
            animationPlay: false,
        };
    },
    watch: {
        prescriptionData: {
            handler(newVal) {
                // 在这里处理数据更新
            },
            deep: true
        },
        listPrescriptionDrug: {
            handler(newVal) {
                console.log('处方数据已更新:', newVal);
            },
        }
    }
}
</script>

<style scoped>
#container {
    display: flex;
    flex-direction: column;
    height: 100%;
    width: 100%;
}   
.item {
    padding: 0px;
    margin: 0px;
    box-sizing: border-box;
}
.top {
    height: 34%;
}
.middle {
    height: 32%;
}
.bottom {
    height: 34%; 
}
</style>