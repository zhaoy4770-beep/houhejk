<template>
  <div class="container">
    <div class="top-section">
      <CustomSpan>煎药实时数据</CustomSpan>
      <Shang :prescriptionData="prescriptionData" />
    </div>
    <div class="middle-section">
      <CustomSpan>实时配送方式统计</CustomSpan>
      <Zhong :prescriptionData="prescriptionData" />
    </div>
    <div class="bottom-section">
      <CustomSpan>医疗机构当月处方排行</CustomSpan>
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
      type: Object,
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
        // console.log('left',newVal)
      },
      deep: true
    }
  }
}
</script>

<style scoped>
.container {
  display: flex;
  flex-direction: column;
  height: 100%;
  width: 100%;
  padding: 0;
  margin: 0;
  box-sizing: border-box;
}

.top-section {
  flex: 5; /* 50% 高度 (5/10) */
  min-height: 0; /* 允许内容溢出时滚动 */
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.middle-section {
  flex: 2; /* 20% 高度 (2/10) */
  min-height: 0;
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.bottom-section {
  flex: 3; /* 30% 高度 (3/10) */
  min-height: 0;
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

/* 标题样式优化 */
.container >>> .custom-span {
  flex-shrink: 0;
  padding: 8px 0;
  font-size: 16px;
  line-height: 1.2;
  margin: 0;
}

/* 内容区域填充剩余空间 */
.top-section > *:nth-child(2),
.middle-section > *:nth-child(2),
.bottom-section > *:nth-child(2) {
  flex: 1;
  min-height: 0;
  overflow: hidden;
}
</style>