<template>
  <div class="viewport" id="applag" style="display: none;" :style="{ display: 'flex' }">
    <div class="column">
      <!-- 排行榜 -->
      <div class="top monitor panel">
        <div class="inner">
          <div class="tabs">
            <h3>库存数量超预警药材</h3>
          </div>
          <div class="content monitor" style="display: block;">
            <div class="head">
              <span class="col" style="width: 8rem;">药材名称</span>
              <span class="col" style="width: 5rem;">规格</span>
              <span class="col" style="width: 8rem;">生产厂家</span>
              <span class="col" style="width: 8rem;">仓库名称</span>
              <span class="col" style="width: 3rem;">库存</span>
              <span class="col" style="width: 3rem;">上限数量</span>
              <span class="col" style="width: 3rem;">下限数量</span>
              <!-- <span class="col">紧急库存</span> -->
              <span class="col" style="width: 3rem;">缺货</span>
            </div>
            <div class="marquee-view">
              <div id="marquee" :class="animationPlay ? 'marquee' : ''">
                <div class="row" v-for="(item, index) in listInventory" :key="item.id">
                  <span class="col" style="width: 8rem;">{{ item.drugName }}</span>
                  <span class="col" style="width: 5rem;">{{ item.drugSpecifications }}</span>
                  <span class="col" style="width: 8rem;">{{ item.drugProducer }}</span>
                  <span class="col" style="width: 8rem;">{{ item.warehouseName }}</span>
                  <span class="col" style="width: 3rem;">{{ item.drugAmount }}</span>
                  <span class="col" style="width: 3rem;">{{ item.inventoryMaximum }}</span>
                  <span class="col" style="width: 3rem;">{{ item.inventoryMinimal }}</span>
                  <!-- <span class="col">{{item.phoneNumber}}</span> -->
                  <span class="col" style="width: 3rem;">{{ item.inventoryMaximum - item.inventoryMinimal }}</span>
                  <span class="icon-dot"></span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
<script>
import { listInventory } from "@/api/decUser/inventory";

export default {
  name: "listInventory",
  data() {
    return {
      // 查询参数
      queryParams: {
        sxxstatus: "3", // 设置为3，查询低于等于下限的药材
        warehouseName: undefined,
        drugPlace: undefined,
        
        // 其他查询参数...
      },
      listInventory: [],
      animationPlay: false,
    };
  },
  created() {
    var html = document.documentElement;// 获取html
    // 获取宽度
    var width = html.clientWidth;

    // 判断
    if (width < 1024) width = 1024
    if (width > 1920) width = 1920
    // 设置html的基准值
    var fontSize = width / 60 + 'px';
    // 设置给html
    html.style.fontSize = fontSize;
    this.getList();
  },
  updated() {
    if (document.querySelector("#marquee").offsetHeight > document.querySelector(".marquee-view").offsetHeight) {
      this.animationPlay = true;
    }
  },
  methods: {
    getList() {
      const queryParams = {
        pageNum: 1,
        pageSize: 1000
      }
      listInventory(this.queryParams).then(response => {
        this.listInventory = response.rows;
        this.loading = false;
      });
    },
  }
};
</script>
<style scoped>
#applag {
  background-color: #101129;
  padding: 20px;
}
</style>
<style>
body {
  line-height: 1.15;
  font-size: 0.5rem;
  margin: 0;
  padding: 0;
  background-repeat: no-repeat;
  background-position: 0 0 / cover;
}

ul {
  list-style: none;
}

a {
  text-decoration: none;
}

.timeDates {
  position: absolute;
  top: -1.68rem;
}

.timeDate {
  /* 日期时间 */
  font-weight: bold;
  font-size: 0.833rem;
  color: #61a8ff;
}

.timeDate:nth-child(2) {
  margin: 0 0.5rem;
}

.viewport {
  /* 限定大小 */
  min-width: 1024px;
  /* max-width: 1920px; */
  min-height: 780px;
  margin: 0 auto;
  /* background: url(../images/logo.png) no-repeat 0 0 / contain; */
  display: flex;
  padding: 3.667rem 0.833rem 0;
}

.column {
  flex: 3;
  position: relative;
}

.column:nth-child(2) {
  flex: 4;
  margin: 1.333rem 0.833rem 0;
}

.panel {
  /* 边框 */
  box-sizing: border-box;
  border: 2px solid red;
  border-image: url('../../assets/images/border.png') 51 38 21 132;
  border-width: 2.125rem 1.583rem 0.875rem 5.5rem;
  position: relative;
  margin-bottom: 0.833rem;
}

.panel .inner {
  /* 装内容 */
  /* height: 60px; */
  position: absolute;
  top: -2.125rem;
  right: -1.583rem;
  bottom: -0.875rem;
  left: -5.5rem;
  padding: 1rem 1.5rem;
}

.panel h3 {
  font-size: 0.833rem;
  color: #fff;
}

/* 概览区域 */
.overview {
  height: calc(100vh - 3rem);
}

.overview .inner {
  display: flex;
  justify-content: space-between;
}

.overview h4 {
  font-size: 1.167rem;
  padding-left: 0.2rem;
  color: #fff;
  margin-bottom: 0.333rem
}

.overview span {
  font-size: 0.667rem;
  color: #4c9bfd;
}

/* 监控 */
.monitor {
  height: calc(100vh - 3rem);
}

.monitor .inner {
  padding: 1rem 0;
  display: flex;
  flex-direction: column;
}

.monitor .tabs {
  padding: 0 1.5rem;
  margin-bottom: 0.75rem;
}

.monitor .tabs a {
  color: #1950c4;
  font-size: 0.75rem;
  padding: 0 1.125rem;
}

.monitor .tabs a:first-child {
  border-right: 0.083rem solid #00f2f1;
  padding-left: 0;
}

.monitor .tabs a.active {
  color: #fff;
}

.monitor .content {
  flex: 1;
  display: none;
  position: relative;
}

.monitor .head {
  background: rgba(255, 255, 255, 0.1);
  font-size: 0.583rem;
  padding: 0.5rem 1.5rem;
  color: #68d8fe;
  display: flex;
  justify-content: space-between;
  line-height: 1.05;
}

.monitor .col:nth-child(1) {
  width: 3rem;
}

.monitor .col:nth-child(2) {
  width: 2.6rem;
  /* 不换行  一行省略*/
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.monitor .col:nth-child(3) {
  width: 4rem;
}

.monitor .col:nth-child(4) {
  width: 8rem;
}

.monitor .marquee-view {
  position: absolute;
  top: 1.6rem;
  bottom: 0;
  width: 100%;
  overflow: hidden;
}

.monitor .row {
  line-height: 1.05;
  padding: 0.5rem 1.5rem;
  color: #61a8ff;
  font-size: 0.5rem;
  position: relative;
  display: flex;
  justify-content: space-between;
}

.monitor .row:hover {
  color: #68d8ff;
  background: rgba(255, 255, 255, 0.1);
}

.monitor .row:hover .icon-dot {
  opacity: 1;
}

.monitor .icon-dot {
  position: absolute;
  left: 0.64rem;
  opacity: 0;
}

.monitor .marquee-view {
  position: absolute;
  top: 1.6rem;
  bottom: 0;
  width: 100%;
  overflow: hidden;
}

.monitor .row {
  line-height: 1.05;
  padding: 0.5rem 1.5rem;
  color: #61a8ff;
  font-size: 0.5rem;
  position: relative;
  display: flex;
  justify-content: space-between;
}

.monitor .row:hover {
  color: #68d8ff;
  background: rgba(255, 255, 255, 0.1);
}

.monitor .row:hover .icon-dot {
  opacity: 1;
}

.monitor .icon-dot {
  position: absolute;
  left: 0.64rem;
  opacity: 0;
}

/* ------------------------------------------------------------动画 */
@keyframes row {
  0% {}

  100% {
    transform: translateY(-50%);
  }
}

/* 调用动画 */
.monitor .marquee {
  display: block;
  /* //infinite永久调用动画 */
  animation: row 150s linear infinite;
}

/*鼠标划入 停止动画  */
.monitor .marquee:hover {
  animation-play-state: paused;
}

/* 排行榜 */
.top {
  /* height: 11.8rem; */
  height: calc(100vh - 1.3rem);
}

.top .inner {
  display: flex;
}

.top .all {
  display: flex;
  flex-direction: column;
  width: 7rem;
  color: #4c9bfd;
  font-size: 0.6rem;
  vertical-align: middle;
}

.top .all ul {
  padding-left: 0.5rem;
  margin-top: 0.5rem;
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: space-around;
}

.top .all li {
  overflow: hidden;
}

.top .all [class^="icon-"] {
  font-size: 1.5rem;
  vertical-align: middle;
  margin-right: 0.5rem;
}

.top .province {
  flex: 1;
  display: flex;
  flex-direction: column;
  color: #fff;
}

.top .province i {
  padding: 0 0.5rem;
  margin-top: 0.208rem;
  float: right;
  font-style: normal;
  font-size: 0.583rem;
  color: #0bace6;
}

.top .province s {
  display: inline-block;
  transform: scale(0.8);
  text-decoration: none;
}

.top .province .icon-up {
  color: #dc3c33;
}

.top .province .icon-down {
  color: #36be90;
}

.top .province .data {
  flex: 1;
  display: flex;
  margin-top: 0.6rem;
}

.top .province ul {
  flex: 1;
  line-height: 1;
  margin-bottom: 0.25rem;
}

.top .province ul li {
  display: flex;
  justify-content: space-between;
}

.top .province ul span {
  display: block;
  overflow: hidden;
  white-space: nowrap;
  text-overflow: ellipsis;
}

.top .province ul.sup {
  font-size: 0.583rem;
}

.top .province ul.sup li {
  color: #4995f4;
  padding: 0.5rem;
}

.top .province ul.sup li.active {
  color: #a3c6f2;
  background-color: rgba(10, 67, 188, 0.2);
}

.top .province ul.sub {
  display: flex;
  flex-direction: column;
  justify-content: space-around;
  font-size: 0.5rem;
  background-color: rgba(10, 67, 188, 0.2);
}

.top .province ul.sub li {
  color: #52ffff;
  padding: 0.417rem 0.6rem;
}

.clock {
  position: absolute;
  top: -1.5rem;
  right: 1.667rem;
  font-size: 0.833rem;
  color: #0bace6;
}

.clock i {
  margin-right: 5px;
  font-size: 0.833rem;
}

@media screen and (max-width: 1600px) {
  .top span {
    transform: scale(0.9);
  }

  .top .province ul.sup li {
    padding: 0.4rem 0.5rem;
  }

  .top .province ul.sub li {
    padding: 0.23rem 0.5rem;
  }

  .quarter span {
    transform: scale(0.9);
  }
}
</style>