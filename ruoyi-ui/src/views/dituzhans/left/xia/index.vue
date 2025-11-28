<template>
  <div class="list-wrapper">
    <div class="scroll-container">
      <div class="list-content">
        <div class="list-item" v-for="(item, index) in listData" :key="index">
          <div class="item-left">
            <span class="dot"></span>
            <span class="no">No.{{ index+1 }}</span>
            <span class="name">{{ item.name }}</span>
          </div>
          <div class="item-right">
              <span class="span1">月同比增加</span>
            <span class="trend" :class="item.status ? 'up' : 'down'">
              <!-- 增加还是减少xxx张 -->
              <i class="el-icon-caret-top" v-if="item.status"></i>
              <i class="el-icon-caret-bottom" v-if="!item.status"></i>
            </span>
            <span style="padding-right: 10px;">
              <span>{{ Math.abs(item.trend) }}</span>
              <span  class="span1">张</span>
            </span>
  
            <span class="count">{{ item.count }}张</span>
          </div>
        </div>
        <div class="divider"></div>
        
        <!-- 复制一份列表用于无缝滚动 -->
        <div class="list-item" v-for="(item, index) in listData" :key="'copy-'+index">
          <div class="item-left">
            <span class="dot"></span>
            <span class="no">No.{{ index + 1 }}</span>
            <span class="name">{{ item.name }}</span>
          </div>
          <div class="item-right">
              <span class="span1">月同比增加</span>
            <span class="trend" :class="item.status ? 'up' : 'down'">
              <!-- 增加还是减少xxx张 -->
              <i class="el-icon-caret-top" v-if="item.status"></i>
              <i class="el-icon-caret-bottom" v-if="!item.status"></i>
            </span>
            <span style="padding-right: 10px;">
              <span>{{ Math.abs(item.trend) }}</span>
              <span  class="span1">张</span>
            </span>
  
            <span class="count">{{ item.count }}张</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'HospitalRanking',
  props: {
      prescriptionData: {
          type: Object,
          default: () => []
      }
  },
  data() {
        return {
          listData: [],

        }
    },
  watch: {
        prescriptionData: {
            handler(newVal) {
                if (newVal.tongBi && newVal.tongBi.length > 0) {
                    // console.log('tongbi',newVal.tongBi)
                    this.listData = newVal.tongBi.map((item, index) => {
                        return {
                            name: item.hospital_name,
                            trend: item.prescription_count_difference,
                            status: item.prescription_count_difference > 0,
                            count: item.current_month_prescription_count
                        }
                    })
                }
            },
            immediate: true, // 组件创建时立即执行一次
            deep: true      // 深度监听
        }
    }
}
</script>
<style scoped>
.list-wrapper {
  background: rgba(0, 0, 0, 0.2);
  border-radius: 8px;
  padding: 15px;
  /* height: 18%; */
  width: 100%;
  overflow: hidden;
}

.scroll-container {
  height: 100%;
  overflow: hidden;
  position: relative;
}

.list-content {
  animation: scrolling 10s linear infinite;
}

.list-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 0;
  color: #fff;
  font-size: 12px;
}

.item-left {
  display: flex;
  align-items: center;
}

.dot {
  width: 6px;
  height: 6px;
  background: #00f2f1;
  border-radius: 50%;
  margin-right: 8px;
}

.no {
  margin-right: 8px;
  color: #00f2f1;
}

.name {
  color: rgba(255, 255, 255, 0.8);
}

.item-right {
  display: flex;
  align-items: center;
}

.trend {
  display: flex;
  align-items: center;
  margin-right: 10px;
  font-size: 12px;
}

.trend.up {
  color: #00ff00;
}

.trend.down {
  color: #ff0000;
}

.count {
  color: rgba(255, 255, 255, 0.8);
}

.el-icon-caret-top,
.el-icon-caret-bottom {
  margin-right: 2px;
}

.span1 {
  color: #5a5a5a;
}

@keyframes scrolling {
  0% {
    transform: translateY(0);
  }
  100% {
    transform: translateY(-50%);
  }
}

/* 鼠标悬停时暂停动画 */
.scroll-container:hover .list-content {
  animation-play-state: paused;
}

.divider {
  height: 1px;
  background: rgba(255, 255, 255, 0.2);
  margin: 5px 0;
}
</style>
