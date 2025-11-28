<template>
    <div id="div">
        <div class="item">
            <Shang :prescriptionData="prescriptionData" />
        </div>
        <div class="item span-container">
            <CustomSpan>处方实时操作动态</CustomSpan>
            <Xia :prescriptionData="prescriptionData" />
        </div>
    </div>
</template>

<script>
import Shang from './shang';
import Xia from './xia';
import CustomSpan from '@/components/CustomSpan';

export default {
    name: "listNewPrescriptionDetail",
    components: {
        Shang,
        Xia,
        CustomSpan
    },
    props: {
        prescriptionData: {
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
                // console.log('处方数据已更新:', newVal.today);
            },
            deep: true
        }
    }
}
</script>
<style scoped>
#div {
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    height: 100%;
    width: 100%;
}

.item {
    flex: 1; /* 确保每个元素均分父元素的空间 */
    padding: 0px;
    margin: 0px;
    box-sizing: border-box; /* 包括padding和border在内计算宽度 */
}

.span-container {
    width: 100%;
}
</style>