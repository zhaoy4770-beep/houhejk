<template>
    <div class="chart-container">
        <div class="echarts-section" ref="chartRef"></div>
    </div>
</template>

<script>
import * as echarts from 'echarts'

export default {
    name: 'ProgressBar',
    props: {
        prescriptionData: {
            type: Object,
            default: () => []
        }
    },
    data() {
        return {
            chart: null,
            chartData: [
                { name: '快递', value: 0 },
                { name: '自取', value: 0 },
                { name: '院内', value: 0 }
            ]
        }
    },
    watch: {
        prescriptionData: {
            handler(newVal) {
                if (newVal.today && newVal.today.length > 0) {
                    // 1. 获取当前年份和月份
                    const now = new Date();
                    const currentYear = now.getFullYear();
                    const currentMonth = now.getMonth(); // 注意：月份从 0 开始（0=1月）

                    // // 2. 过滤当前月份的数据（假设 `prescription.createTime` 是日期字段）
                    // const currentMonthData = newVal.today.filter(prescription => {
                    //     const prescriptionDate = new Date(prescription.prescriptionTime);
                    //     return (
                    //         prescriptionDate.getFullYear() === currentYear &&
                    //         prescriptionDate.getMonth() === currentMonth
                    //     );
                    // });
                    // 过滤出今天的处方数据
                    const today = new Date().toLocaleDateString('zh-CN', { timeZone: 'Asia/Shanghai' });
                    const todayPrescriptions = newVal.today.filter(prescription => {
                        // 将日期时间字符串中的空格替换为 'T'，以符合 ISO 8601 格式
                        const isoPrescriptionTime = prescription.prescriptionTime.replace(' ', 'T');

                        // 创建一个 Date 对象
                        const date = new Date(isoPrescriptionTime);

                        // 获取中国时区的日期字符串
                        const prescriptionDate = date.toLocaleDateString('zh-CN', { timeZone: 'Asia/Shanghai' });

                        // 比较日期
                        return prescriptionDate === today;
                    });

                    // 3. 统计不同配送方式的数量（仅统计当前月份数据）
                    const deliveryCounts = {
                        express: 0,    // 快递
                        selfPickup: 0, // 自取
                        inHospital: 0  // 院内
                    };

                    todayPrescriptions.forEach(prescription => {
                        switch(prescription.deliveryMode) {
                            case '0':
                                deliveryCounts.express++;
                                break;
                            case '1':
                                deliveryCounts.selfPickup++;
                                break;
                            case '2':
                                deliveryCounts.inHospital++;
                                break;
                        }
                    });

                    // 4. 更新图表数据
                    this.chartData = [
                        { name: '快递', value: deliveryCounts.express },
                        { name: '自取', value: deliveryCounts.selfPickup },
                        { name: '院内', value: deliveryCounts.inHospital }
                    ];

                    // 5. 重新初始化图表
                    this.initChart();
                }
            },
            immediate: true,
            deep: true
        }
    },
    computed: {
        totalValue() {
            return this.chartData.reduce((sum, item) => sum + item.value, 0)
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
                tooltip: {
                    trigger: 'axis',
                    axisPointer: {
                        type: 'shadow'
                    }
                },
                legend: {
                    top: -5,
                    left: 'left',
                    itemGap: 20,
                    textStyle: {
                        color: '#fff',
                        fontSize: 12
                    },
                    formatter: function (name) {
                        const data = this.chartData
                        const item = data.find(item => item.name === name)
                        const percentage = item ? Math.round((item.value / this.totalValue) * 100) : 0
                        return `${name}： ${percentage}%`
                    }.bind(this)
                },
                grid: {
                    left: 10,
                    right: 10,
                    top: '80%',
                    bottom: '25%',
                    containLabel: true
                },
                xAxis: {
                    type: 'value',
                    max: this.totalValue,
                    show: false
                },
                yAxis: {
                    type: 'category',
                    data: [''],
                    show: false
                },
                series: this.chartData.map((item, index) => ({
                    name: item.name,
                    type: 'bar',
                    stack: 'total',
                    data: [item.value],
                    barWidth: '50%',
                    label: {
                        show: true,
                        position: 'top',
                        color: '#fff',
                        formatter: function(params) {
                            return `${params.value}张`
                        },
                        offset: [0, -5]
                    },
                    itemStyle: {
                        borderRadius: index === 0 ? [4, 0, 0, 4] : [0, 4, 4, 0]  // 修改圆角设置
                    }
                })),
                color: ['#FF6B00', '#007AFF','#FFD600']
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
    width: 100%;
    /* height: 100%; */
    display: flex;
    flex-direction: column;
    background: rgba(0, 0, 0, 0.2);
    border-radius: 8px;
    padding: 10px 0;
}

.echarts-section {
    flex: 1;
    width: 100%;
    min-height: 80px;
}
</style>