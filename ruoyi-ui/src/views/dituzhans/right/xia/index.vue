<template>
    <div class="chart-wrapper">
        <div class="chart-container" ref="chart"></div>
    </div>
</template>

<script>
import * as echarts from 'echarts';

export default {
    name: 'AgeDistributionChart',
    props: {
        prescriptionData: {
            type: Array,
            default: () => []
        }
    },
    data() {
        return {
            chart: null
        };
    },
    watch: {
        prescriptionData: {
            handler(newVal) {
                if (newVal.today && newVal.today.length > 0) {
                    const sevenDaysAgo = new Date();
                    sevenDaysAgo.setDate(sevenDaysAgo.getDate() - 7);

                    const recentData = newVal.today.filter(prescription => {
                        const prescriptionDate = new Date(prescription.prescriptionTime);
                        return prescriptionDate >= sevenDaysAgo;
                    });

                    // 2. 初始化年龄组计数
                    const ageGroups = {
                        'under20': 0,
                        '20to40': 0,
                        '40to60': 0,
                        '60to80': 0,
                        'over80': 0
                    };

                    // 3. 统计各年龄段的人数（仅统计近七日数据）
                    recentData.forEach(prescription => {
                        const age = prescription.patientAge; // 假设年龄字段为 patientAge
                        if (age < 20) {
                            ageGroups.under20++;
                        } else if (age >= 20 && age < 40) {
                            ageGroups['20to40']++;
                        } else if (age >= 40 && age < 60) {
                            ageGroups['40to60']++;
                        } else if (age >= 60 && age < 80) {
                            ageGroups['60to80']++;
                        } else {
                            ageGroups.over80++;
                        }
                    });

                    // 4. 重新初始化图表（仅传入近七日数据统计结果）
                    this.initChart(Object.values(ageGroups));
                }
            },
            immediate: true,
            deep: true
        }
    },
    mounted() {
        this.initChart([0, 0, 0, 0, 0]); // 初始化时显示全0数据
        window.addEventListener('resize', this.resizeChart);
    },
    beforeDestroy() {
        window.removeEventListener('resize', this.resizeChart);
        if (this.chart) {
            this.chart.dispose();
        }
    },
    methods: {
        initChart(data) {
            this.chart = echarts.init(this.$refs.chart);
            const option = {
                grid: {
                    top: '10%',
                    left: '3%',
                    right: '4%',
                    bottom: '3%',
                    containLabel: true
                },
                xAxis: {
                    type: 'category',
                    data: ['20岁以下', '20-40岁', '40-60岁', '60-80岁', '80岁以上'],
                    axisLine: {
                        lineStyle: {
                            color: '#fff'
                        }
                    },
                    axisLabel: {
                        color: '#fff',
                        fontSize: 12
                    }
                },
                yAxis: {
                    type: 'value',
                    splitLine: {
                        lineStyle: {
                            type: 'dashed',
                            color: 'rgba(255,255,255,0.1)'
                        }
                    },
                    axisLine: {
                        lineStyle: {
                            color: '#fff'
                        }
                    },
                    axisLabel: {
                        color: '#fff',
                        fontSize: 12
                    }
                },
                series: [{
                    data: data,
                    type: 'bar',
                    barWidth: '20%',
                    itemStyle: {
                        color: (params) => {
                            return new echarts.graphic.LinearGradient(0, 0, 0, 1, [{
                                offset: 0,
                                color: (() => {
                                    const colors = [
                                        '#00c0ff',  // 浅蓝
                                        '#9f7ce7',  // 紫色
                                        '#409eff',  // 深蓝
                                        '#ff9f40',  // 橙色
                                        '#87cefa'   // 天蓝
                                    ];
                                    return colors[params.dataIndex];
                                })()
                            }, {
                                offset: 1,
                                color: 'rgba(255, 255, 255, 0.1)'
                            }]);
                        }
                    },
                    label: {
                        show: true,
                        position: 'top',
                        color: '#fff',
                        fontSize: 12
                    }
                }]
            };

            this.chart.setOption(option);
        },
        resizeChart() {
            if (this.chart) {
                this.chart.resize();
            }
        }
    }
};
</script>

<style scoped>
.chart-wrapper {
    width: 100%;
    background: rgba(0, 0, 0, 0.2);
    border-radius: 8px;
    padding: 10px;
}

.chart-title {
    color: #fff;
    font-size: 14px;
    margin: 0;
    padding: 0 0 10px 10px;
}

.chart-container {
    width: 100%;
    height: 20vh;
}
</style>