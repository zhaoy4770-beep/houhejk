<template>
    <div class="viewport" id="applag" style="display: none;" :style="{ display: 'flex' }">
        <div class="column">
            <div class="top monitor panel">
                <div class="inner">
                    <div class="tabs">
                        <h3 class="cool-border" style="text-align: center; margin-bottom: 10px;">智慧共享中医药中心药品质量追溯系统</h3>
                    </div>
                    <div class="container">
                        <div class="item">
                            <Left :prescriptionData="listNewPrescriptionDetail"/>
                        </div>
                        <div class="item">
                            <Middle :prescriptionData="listNewPrescriptionDetail"/>
                        </div>
                        <div class="item">
                            <Right :prescriptionData="listNewPrescriptionDetail" :listPrescriptionDrug="listPrescriptionDrug" />
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import { listPrescriptionDetail,getPrescriptionDrug,largeScreen } from "@/api/decUser/prescriptionDetail";
import Left from "./left/index.vue";
import Middle from "./middle/index.vue";
import Right from "./right/index.vue";
export default {
    name: "listNewPrescriptionDetail",
    components: {
        Left,
        Middle,
        Right
    },
    data() {
// 获取今天和七天前的日期
        const today = new Date();
        const sevenDaysAgo = new Date(today);
        sevenDaysAgo.setDate(today.getDate() - 6); // 设置为6天前（包括今天共7天）
        
        // 格式化今天的日期
        const endYear = today.getFullYear();
        const endMonth = today.getMonth() + 1;
        const endDay = today.getDate();
        
        // 格式化七天前的日期
        const startYear = sevenDaysAgo.getFullYear();
        const startMonth = sevenDaysAgo.getMonth() + 1;
        const startDay = sevenDaysAgo.getDate();
        
        // 设置开始和结束时间
        const beginTime = `${startYear}-${startMonth < 10 ? '0' + startMonth : startMonth}-${startDay < 10 ? '0' + startDay : startDay} 00:00:00`;
        const endTime = `${endYear}-${endMonth < 10 ? '0' + endMonth : endMonth}-${endDay < 10 ? '0' + endDay : endDay} 23:59:59`;
    
        return {
            // 查询参数
            queryParams: {
                warehouseName: undefined,
                drugPlace: undefined,
                beginTime: beginTime,  // 添加今天开始时间
                endTime: endTime,     // 添加今天结束时间
                pageNum: 1,
                pageSize: 1000
            },
            listNewPrescriptionDetail: [],
            listPrescriptionDrug:[],
            animationPlay: false,
            timer: null, 
            refreshInterval: 180000, 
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
        // 启动定时刷新
        this.startRefreshTimer();
    },
    beforeDestroy() {
        // 组件销毁前清除定时器
        this.clearRefreshTimer();
    },
    methods: {
        getList() {
            const today = new Date();
            const sevenDaysAgo = new Date(today);
            sevenDaysAgo.setDate(today.getDate() - 6); // 设置为6天前（包括今天共7天）
            
            // 格式化今天的日期
            const endYear = today.getFullYear();
            const endMonth = today.getMonth() + 1;
            const endDay = today.getDate();
            
            // 格式化七天前的日期
            const startYear = sevenDaysAgo.getFullYear();
            const startMonth = sevenDaysAgo.getMonth() + 1;
            const startDay = sevenDaysAgo.getDate();
            
            // 设置开始和结束时间
            const beginTime = `${startYear}-${startMonth < 10 ? '0' + startMonth : startMonth}-${startDay < 10 ? '0' + startDay : startDay} 00:00:00`;
            const endTime = `${endYear}-${endMonth < 10 ? '0' + endMonth : endMonth}-${endDay < 10 ? '0' + endDay : endDay} 23:59:59`;

            this.queryParams = {
                pageNum: 1,
                pageSize: 1000,
                beginTime: undefined,
                endTime: undefined,
            };

            // listPrescriptionDetail(this.queryParams).then(response => {
            //     this.listNewPrescriptionDetail = response.rows;
            // });
            largeScreen().then(response => {
                this.listNewPrescriptionDetail = response.data;
            });
            getPrescriptionDrug(this.queryParams).then(response => {
                this.listPrescriptionDrug = response.rows;
            });
        },
        startRefreshTimer() {
            // 启动定时器
            this.timer = setInterval(() => {
                this.getList();
            }, this.refreshInterval);
        },
        clearRefreshTimer() {
            // 清除定时器
            if (this.timer) {
                clearInterval(this.timer);
                this.timer = null;
            }
        }
    }
};
</script>
<style scoped>
#applag {
    background-color: #101129;
    padding: 20px;
}
 
.cool-border {
    border: 2px solid #62a8ff;
    border-radius: 10px;
    box-shadow: 0 0 10px #62a8ff;
    padding: 10px;
    margin-bottom: 5px;
}
 
.container {
    display: flex;
    flex-wrap: nowrap;
    justify-content: space-between;
    gap: 20px;
    height: calc(100vh - 4rem);
    padding: 0;
    overflow: hidden;
}
 
.item {
    flex: 1;
    min-width: 0; /* 关键：允许内容收缩 */
    background: rgba(0, 0, 0, 0.2);
    border-radius: 8px;
    padding: 15px;
    display: flex;
    flex-direction: column;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
    overflow: hidden; /* 防止内容溢出 */
}
 
/* 确保内部组件不会撑破容器 */
.item > * {
    min-width: 0;
    max-width: 100%;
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
    font-size: 1.033rem;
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
    margin-bottom: 0.2rem;
    margin-top: -1rem;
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

.container {
    display: flex;
    flex-wrap: nowrap;
    justify-content: space-between;
    gap: 20px;
    height: calc(100vh - 4rem);
    padding: 0;
    overflow: hidden;
}

.item {
    flex: 1;
    min-width: 400px;
    background: rgba(0, 0, 0, 0.2);
    border-radius: 8px;
    padding: 15px;
    display: flex;
    flex-direction: column;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2); /* 背景阴影 */
}
</style>
