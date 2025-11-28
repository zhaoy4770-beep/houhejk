<template>
    <div ref="chart" class="chart-container"></div>
</template>

<script>
import * as echarts from 'echarts';
import { listCommonlyMedicinal } from "@/api/decUser/prescriptionDetail";

export default {
    name: 'PieChart',
    data() {
        return {
            listNewPrescriptionDetail: [],
            timer: null,
            refreshInterval: 180000
        };
    },
    created() {
        this.getList();
        this.startRefreshTimer();
    },
    mounted() {
        this.initChart();
    },
    beforeDestroy() {
        this.clearRefreshTimer();
    },
    methods: {
        getList() {
            const queryParams = { pageNum: 1, pageSize: 1000 };
            listCommonlyMedicinal(queryParams).then(response => {
                this.listNewPrescriptionDetail = response.data;
                this.initChart();
            });
        },
        startRefreshTimer() {
            this.timer = setInterval(() => {
                this.getList();
            }, this.refreshInterval);
        },
        clearRefreshTimer() {
            if (this.timer) clearInterval(this.timer);
        },
        initChart() {
            const chartDom = this.$refs.chart;
            const myChart = echarts.init(chartDom);

            // 处理数据
            const chartData = this.listNewPrescriptionDetail.map(item => ({
                name: item.drugName,
                value: item.drugAmount
            }));

            // 计算总用量（用于显示百分比）
            const total = chartData.reduce((sum, item) => sum + item.value, 0);

            const colors = [
                '#5470C6', '#91CC75', '#FAC858', '#EE6666', 
                '#73C0DE', '#3BA272', '#FC8452', '#9A60B4', 
                '#EA7CCC', '#D4A23C'
            ];

            const option = {
                color: colors, // 使用自定义配色
                tooltip: {
                    trigger: 'item',
                    formatter: params => {
                        const percent = ((params.value / total) * 100).toFixed(2);
                        return `${params.name}<br/>用量: ${params.value.toFixed(2)}千克<br/>占比: ${percent}%`;
                    }
                },
                series: [
                    {
                        name: '药材用量占比',
                        type: 'pie',
                        radius: '90%',
                        data: chartData,
                        label: {
                            show: true,
                            formatter: '{b}: {c}', // 显示名称和用量
                            color: '#D3D3D3', // 标签颜色改为白色（适应深色背景）
                            fontSize: 12,
                            fontWeight: 'bold'
                        },
                        labelLine: {
                            show: true, // 显示标签引导线
                            length: 10,
                            length2: 15
                        },
                        emphasis: {
                            scale: false, // 禁用高亮放大效果
                            itemStyle: {
                                shadowBlur: 10,
                                shadowOffsetX: 0,
                                shadowColor: 'rgba(0, 0, 0, 0.5)'
                            }
                        },
                        itemStyle: {
                            borderRadius: 0, // 取消圆角，边缘锐利
                            borderColor: 'rgba(0, 0, 0, 0.5)', // 边框颜色（可选）
                            borderWidth: 1 // 边框宽度（可选）
                        },
                        avoidLabelOverlap: true,
                        stillShowZeroSum: false
                    }
                ]
            };

            myChart.setOption(option);
            window.addEventListener('resize', () => myChart.resize());
        }
    }
};
</script>

<style scoped>
.chart-container {
    width: 30vw;
    height: 100vh;
    background: rgba(0, 0, 0, 0.2);
    border-radius: 8px;
}
</style>