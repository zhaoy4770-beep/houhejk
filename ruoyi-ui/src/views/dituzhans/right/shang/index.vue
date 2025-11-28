<template>
    <div class="chart-container" ref="chartRef"></div>
</template>

<script>
import * as echarts from 'echarts'

export default {
    name: 'BarChart',
    props: {
        prescriptionData: {
            type: Array,
            default: () => []
        }
    },
    data() {
        return {
            chart: null,
            chartData: {
                dates: [],
                values: []
            }
        }
    },
    watch: {
        prescriptionData: {
            handler(newVal) {
                if (newVal.today && newVal.today.length > 0) {
                    // 获取今天的日期
                    const today = new Date();
                    
                    // 生成前七天的日期数组（包含今天）
                    const dates = [];
                    const values = new Array(7).fill(0); // 初始化数值数组
                    
                    for (let i = 6; i >= 0; i--) {
                        const date = new Date(today);
                        date.setDate(today.getDate() - i);
                        // 将日期格式化为月-日的格式 并且补0
                        dates.push(date.toLocaleDateString('zh-CN', { month: '2-digit', day: '2-digit' }).replace('/', '-'));
                    }
                    
                    // 统计每天的处方数量
                    newVal.today.forEach(prescription => {
                        const prescriptionDate = new Date(prescription.prescriptionTime).toLocaleDateString('zh-CN', { month: '2-digit', day: '2-digit' }).replace('/', '-');
                        const dateIndex = dates.indexOf(prescriptionDate);
                        if (dateIndex !== -1) {
                            values[dateIndex]++;
                        }
                    });
                    
                    // 更新图表数据
                    this.chartData = {
                        dates: dates,
                        values: values
                    };
                    
                    // 重新渲染图表
                    this.initChart();
                }
            },
            immediate: true,
            deep: true
        }
    },
    mounted() {
        this.initChart()
        window.addEventListener('resize', this.resizeChart)
    },
    beforeDestroy() {
        if (this.chart) {
            this.chart.dispose()
        }
        window.removeEventListener('resize', this.resizeChart)
    },
    methods: {
        initChart() {
            this.chart = echarts.init(this.$refs.chartRef)
            const option = {
                grid: {
                    left: '3%',
                    right: '4%',
                    bottom: '5%',
                    top: '10%',
                    containLabel: true
                },
                xAxis: {
                    type: 'category',
                    data: this.chartData.dates,
                    axisLine: {
                        lineStyle: {
                            color: '#fff'
                        }
                    },
                    axisLabel: {
                        color: '#fff'
                    }
                },
                yAxis: {
                    type: 'value',
                    max: 210,
                    interval: 30,
                    axisLine: {
                        lineStyle: {
                            color: '#fff'
                        }
                    },
                    axisLabel: {
                        color: '#fff'
                    },
                    splitLine: {
                        lineStyle: {
                            color: 'rgba(255,255,255,0.1)'
                        }
                    }
                },
                series: [{
                    data: this.chartData.values,
                    type: 'bar',
                    barWidth: '30%',
                    itemStyle: {
                        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                            { offset: 0, color: '#1890FF' },
                            { offset: 1, color: 'rgba(24,144,255,0.1)' }
                        ])
                    },
                    label: {
                        show: true,
                        position: 'top',
                        textStyle: {
                            color: '#fff',
                            fontSize: 12
                        }
                    }
                }]
            }
            this.chart.setOption(option)
        },
        resizeChart() {
            if (this.chart) {
                this.chart.resize()
            }
        }
    }
}
</script>

<style scoped>
.chart-container {
    width: 30vw; /* 使用视口宽度单位 */
    height: 100%; /* 使用视口高度单位 */
    background: rgba(0, 0, 0, 0.2);
    border-radius: 8px;
}
</style>