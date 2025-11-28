<template>
    <div class="map-container">
        <div class="stats-header">
            <div class="stat-item">
                <i class="el-icon-office-building"></i>
                <span class="stat-label">合作医疗机构数量</span>
                <span class="stat-value">{{ hospitalCount }}</span>
                <span class="stat-unit">家</span>
            </div>
            <div class="stat-item">
                <i class="el-icon-document"></i>
                <span class="stat-label">当月总计处方数量</span>
                <span class="stat-value">{{ prescriptionCount }}</span>
                <span class="stat-unit">张</span>
            </div>
            <div class="stat-item">
                <i class="el-icon-money"></i>
                <span class="stat-label">当月总计处方付数</span>
                <span class="stat-value">{{ formatAmount(paris) }}</span>
                <span class="stat-unit">付</span>
            </div>
            <!-- <div class="stat-item">
                <i class="el-icon-money"></i>
                <span class="stat-label">当月总计处方金额</span>
                <span class="stat-value">{{ formatAmount(totalAmount) }}</span>
                <span class="stat-unit">元</span>
            </div> -->
        </div>

        <div id="map-container" ref="mapChart"></div>
    </div>
</template>

<script>
import * as echarts from 'echarts';
import jinxiangGeoJson from '@/utils/map/金乡县.json';
import chinaCityJson from '@/utils/map/中华人民共和国.json'

export default {
    name: 'JinxiangMap',
    props: {
        prescriptionData: {
            type: Array, 
            default: () => ({
                month: {
                    monthly_hospital_count: 0,
                    monthly_prescription_count: 0,
                    monthly_prescription_amount: 0
                }
            })
        }
    },
    data() {
        return {
            hospitalCount: 0,
            prescriptionCount: 0,
            totalAmount: 0,
            paris: 0,
            chart: null
        };
    },
    watch: {
        prescriptionData: {
            handler(newVal) {
                if (newVal && newVal.month) {
                    this.hospitalCount = newVal.month.monthly_hospital_count || 0;
                    this.prescriptionCount = newVal.month.monthly_prescription_count || 0;
                    this.totalAmount = newVal.month.monthly_prescription_amount || 0;
                    this.paris = newVal.month.monthly_prescription_pairs || 0;
                } else {
                    this.hospitalCount = 0;
                    this.prescriptionCount = 0;
                    this.totalAmount = 0;
                    this.paris = 0;
                }
                // this.initMap(); // 数据更新后重新渲染地图
            },
            immediate: true,
            deep: true
        }
    },
    mounted() {
        this.initMap();
    },
    mounted() {
        this.initMap();
        window.addEventListener('resize', this.resizeHandler);
    },
    beforeDestroy() {
        if (this.chart) {
            this.chart.dispose();
            this.chart = null;
        }
        window.removeEventListener('resize', this.resizeHandler);
    },
    methods: {
        fetchData(row) {
            console.log('111,'+row);
            // console.log('111,'+this.prescriptionData);
            // 从prescriptionData中计算统计数据
            if (row.month && row.month.length > 0) {
                this.hospitalCount = row.month.monthly_hospital_count;
                // 获取当月处方总数
                this.prescriptionCount = row.month.monthly_prescription_count;
                // 计算当月处方总金额
                this.totalAmount = row.month.monthly_prescription_amount;
                
            } else {
                // 如果没有数据，重置为0
                this.hospitalCount = 0;
                this.prescriptionCount = 0;
                this.totalAmount = 0;
            }
        },
        formatAmount(amount) {
            // 先进行四舍五入处理，保留两位小数
            const roundedAmount = Math.round(amount * 100) / 100;
            // 格式化金额，添加千位分隔符
            return roundedAmount.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ',');
        },
        initMap() {
            echarts.registerMap('jinxiang', jinxiangGeoJson);
            this.chart = echarts.init(this.$refs.mapChart);

            const option = {
                // 地理坐标系组件配置
                geo: {
                    map: 'jinxiang', // 使用注册的金乡地图
                    roam: false,     // 禁用地图平移缩放
                    zoom: 1.12,       // 地图缩放比例，1.0为原始大小
                    center: [116.310364, 35.067345], // 地图中心点坐标[经度,纬度]
                    itemStyle: {
                        areaColor: '#0c2c5a',    // 地图区域填充颜色
                        borderColor: '#1890ff',   // 地图边界线颜色
                        borderWidth: 1,           // 地图边界线宽度
                    },
                    emphasis: {
                        itemStyle: {
                            areaColor: '#0c2c5a',    // 鼠标悬停时地图区域填充颜色
                            borderColor: '#1890ff',   // 鼠标悬停时边界线颜色
                            borderWidth: 2            // 鼠标悬停时边界线宽度
                        }
                    },
                    label: {
                        show: true,      // 显示地图区域文字标签
                        color: '#fff',   // 标签文字颜色
                        fontSize: 12     // 标签文字大小
                    }
                },
                // 系列列表配置
                series: [{
                    type: 'lines',               // 路线图类型
                    coordinateSystem: 'geo',     // 使用地理坐标系
                    zlevel: 2,                   // 路线图所在的层级
                    effect: {
                        show: true,              // 显示特效
                        period: 6,               // 特效动画的时间
                        trailLength: 0.7,        // 特效尾迹的长度
                        color: '#fff',           // 特效颜色
                        symbolSize: 3            // 特效标记的大小
                    },
                    lineStyle: {
                        color: '#ffd700',        // 线条颜色
                        width: 1,                // 线条宽度
                        opacity: 0.6,            // 线条透明度
                        curveness: 0.2           // 线条曲度
                    },
                    data: [
                        // 金乡人民医院的四条线路 116.311904, 35.065435
                        {
                            coords: [[116.311904, 35.065435], [116.251904, 35.025435]], // 西南方向
                        },
                        {
                            coords: [[116.311904, 35.065435], [116.391904, 35.105435]], // 东北方向
                        },
                        {
                            coords: [[116.311904, 35.065435], [116.331904, 35.115435]], // 北方向
                        },
                        {
                            coords: [[116.311904, 35.065435], [116.371904, 34.925435]], // 东南方向
                        },
                        
                        // 金乡县中医院的三条线路 116.324068, 35.065435
                        {
                            coords: [[116.324068, 35.065435], [116.284068, 35.105435]], // 西北方向
                        },
                        {
                            coords: [[116.324068, 35.065435], [116.284068, 34.945435]], // 东南方向
                        },
                        {
                            coords: [[116.324068, 35.065435], [116.324068, 35.115435]], // 正北方向
                        }
                        ,
                        // 金乡妇幼保健院的两条新线路 116.318000, 35.067000
                        {
                            coords: [[116.318000, 35.067000], [116.278000, 35.037000]], // 西南方向
                        },
                        {
                            coords: [[116.318000, 35.067000], [116.358000, 35.097000]], // 东北方向
                        }
                    ]
                }]
            };

            this.chart.setOption(option);
        },
        resizeHandler() {
            if (this.chart) {
                this.chart.resize();
            }
        }
    },
};
</script>

<style scoped>
#map-container {
    width: 100vh;
    height: 60vh; /* 使用视口高度单位 */
    min-height: 300px;  /* 减小最小高度 */
    max-height: 500px;  /* 添加最大高度限制 */
    margin-bottom: 20px;
}
/*
.map-container {
    width: 100%;
    height: 100%;
    background: rgba(0, 0, 0, 0.2);
    border-radius: 8px;
    padding: 15px;
} */


.stats-header {
    width: 90%;
    display: flex;
    justify-content: space-between;
    margin-bottom: -10px;
}

.stat-item {
    display: flex;
    align-items: center;
    color: #fff;
}

.stat-item i {
    font-size: 20px;
    margin-right: 8px;
    color: #1890ff;
}

.stat-value {
    font-size: 14px;
    font-weight: bold;
    margin-right: 8px;
    color: #ebcd0d;
}

.stat-unit {
    font-size: 8px;
    color: #b7b7b6;
    margin: 0 0 -2px  -6px ;
}

.stat-label {
    width: 50px;
    font-size: 12px;
    opacity: 0.8;
}

#map-container {
    width: 100%;
    height: calc(100% - 160px);
    min-height: 300px;  /* 减小最小高度 */
    max-height: 500px;  /* 添加最大高度限制 */
    margin-bottom: 20px;
}
</style>