<template>
    <div class="prescription-stats">
        <div class="total-count">
            <div class="header">
                <span class="title">今日接入处方总数:</span>
                <div class="number-display">
                    <span v-for="(digit, index) in formattedNumber" :key="index"
                        :class="digit == ',' ? 'digit comma' : 'digit'">
                        {{ digit }}
                    </span>
                </div>
            </div>
        </div>
        <div class="stats-container">
            <div class="stat-item" v-for="(item, index) in statsData" :key="index">
                <div class="chart" :ref="`chart${index}`"></div>
                <div class="stat-info">
                    <div class="count">{{ item.value }}</div>
                    <div class="label">{{ item.name }}</div>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import * as echarts from 'echarts'

export default {
    name: 'PrescriptionStats',
    props: {
        prescriptionData: {
            type: Object,
            default: () => []
        }
    },
    data() {
        return {
            totalPrescriptions: 0,
            statsData: [
                { name: '待处理处方数', value: 0, color: '#1890FF' },
                { name: '进行中处方数', value: 0, color: '#52C41A' },
                { name: '已完成处方数', value: 0, color: '#13C2C2' }
            ],
            charts: [],
            fontSize: '18px' // 初始字体大小
        }
    },
    created() {
        this.updateFontSize();
        window.addEventListener('resize', this.updateFontSize);

        // this.getList();
    },
    watch: {
        prescriptionData: {
            handler(newVal) {
                if (newVal.today && newVal.today.length > 0) {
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

                    // 更新总处方数
                    this.totalPrescriptions = todayPrescriptions.length;

                    // 统计不同状态的处方数量
                    const statusCounts = {
                        pending: 0,    // 待处理
                        processing: 0, // 进行中
                        completed: 0   // 已完成
                    };
                    // if (prescription.currentStatusName === '待审核') {
                    //         statusCounts.pending++;

                    //     } else if (prescription.currentStatusName in('已发货','待发货','待配送','已收货','已配送','已完成')) {
                    //         statusCounts.completed++;
                    //     } else {
                    //         statusCounts.processing++;
                    //     }
                    todayPrescriptions.forEach(prescription => {
                        // 根据处方状态进行分类统计
                        if (prescription.currentStatusName === '待审核') {
                            statusCounts.pending++;
                        } else {
                            const completedStatuses = ['已发货', '待发货', '待配送', '已收货', '已配送', '已完成'];
                            if (completedStatuses.includes(prescription.realtimeStatus) || completedStatuses.includes(prescription.currentStatusName)) {
                                statusCounts.completed++;
                            } else {
                                statusCounts.processing++;
                            }
                        }
                    });

                    // 更新统计数据
                    this.statsData[0].value = statusCounts.pending;
                    this.statsData[1].value = statusCounts.processing;
                    this.statsData[2].value = statusCounts.completed;

                    // 重新初始化图表
                    this.charts.forEach((chart, index) => {
                        const option = chart.getOption();
                        option.series[0].data[0].value = this.statsData[index].value;
                        option.series[0].data[1].value = this.totalPrescriptions - this.statsData[index].value;
                        chart.setOption(option);
                    });
                }
            },
            immediate: true, // 组件创建时立即执行一次
            deep: true      // 深度监听
        }
    },
    computed: {
        formattedNumber() {
            const num = this.totalPrescriptions;
            if (num < 1000) {
                // 不超过1000时，显示格式：00,xxx
                return ['0', '0', ',', ...num.toString().padStart(3, '0')].map(char => char);
            } else if (num < 10000) {
                // 不超过10000时，显示格式：0x,xxx
                const thousands = Math.floor(num / 1000);
                return ['0', thousands.toString(), ',', ...(num % 1000).toString().padStart(3, '0')].map(char => char);
            } else {
                // 超过10000时，显示格式：xx,xxx
                const prefix = Math.floor(num / 1000).toString().padStart(2, '0');
                return [prefix[0], prefix[1], ',', ...(num % 1000).toString().padStart(3, '0')].map(char => char);
            }
        },
    },
    methods: {
        updateFontSize() {
            const width = window.innerWidth;
            if (width < 1024) {
                width = 1024;
            } else if (width > 1920) {
                width = 1920;
            }
            var html = document.documentElement; // 获取html
            // 设置html的基准值
            var fontSize = width / 60 + 'px';
            // 设置给html
            html.style.fontSize = fontSize;

            // 应用header样式
            var header = document.querySelector('.header');
            if (header) {
                header.style.fontSize = '18px'; // 设置字体大小
                header.style.whiteSpace = 'nowrap'; // 设置不换行
            }
        },
        formatNumber(num) {
            return num.toString().padStart(6, '0').split('')
        },
        initChart(index) {
            const chartDom = this.$refs[`chart${index}`][0]
            const chart = echarts.init(chartDom)
            const item = this.statsData[index]

            const option = {
                legend: {
                    top: 0,
                    left: 'center',
                    textStyle: {
                        color: '#fff',
                        fontSize: 12,
                        padding: [0, 0, 15, 0]
                    },
                    data: [item.name]
                },
                grid: {
                    top: '25%'
                },
                series: [{
                    type: 'pie',
                    radius: ['75%', '90%'],
                    top: '10%',  // 调整环形图位置
                    avoidLabelOverlap: false,
                    label: {
                        show: false
                    },
                    emphasis: {
                        disabled: true
                    },
                    data: [
                        {
                            value: item.value,
                            name: item.name,
                            itemStyle: {
                                color: item.color
                            }
                        },
                        {
                            value: this.totalPrescriptions - item.value,
                            name: '',
                            itemStyle: {
                                color: 'rgba(255, 255, 255, 0.5)'
                            }
                        }
                    ]
                }]
            }

            chart.setOption(option)
            this.charts.push(chart)
        }
    },
    mounted() {
        this.$nextTick(() => {
            this.statsData.forEach((_, index) => {
                this.initChart(index)
            })
        })

        window.addEventListener('resize', () => {
            this.charts.forEach(chart => {
                chart.resize()
            })
        })
    },
    beforeDestroy() {
        this.charts.forEach(chart => {
            chart.dispose()
        })
        window.removeEventListener('resize', this.handleResize)
        window.removeEventListener('resize', this.updateFontSize);
    }
}
</script>

<style scoped>
.prescription-stats {
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    padding: 10px;
    background: rgba(0, 0, 0, 0.2);
    border-radius: 9px;
    color: #fff;
    height: 100%;
    max-width: 100%;
    box-sizing: border-box;
}

.total-count {
    margin-top: 20px;
    width: 100%;
}

.header {
    display: flex;
    align-items: center;
    justify-content: center;
    width: 100%;
    gap: 10px;
}

.title {
    font-size: 18px;
    white-space: nowrap;
    flex-shrink: 0;
}

.number-display {
    display: flex;
    justify-content: flex-start;
    align-items: center;
    width: 100%;
    overflow: hidden;
    padding: 5px 0;
}

.digit {
    background: rgba(0, 150, 255, 0.2);
    border: 1px solid rgba(0, 150, 255, 0.3);
    padding: 8px 5px;
    border-radius: 4px;
    font-size: 36px;
    color: #40a9ff;
    min-width: 28px;
    text-align: center;
    flex-grow: 1;
    flex-shrink: 0;
    box-sizing: border-box;
    height: 100%;
    display: flex;
    align-items: center;
    justify-content: center;
}

.digit.comma {
    background: transparent;
    border: none;
    padding: 0;
    min-width: auto;
    font-size: 36px;
    color: #40a9ff;
}

.stats-container {
    display: flex;
    justify-content: space-around;
    margin-top: 15px;
    width: 100%;
}

.stat-item {
    text-align: center;
    position: relative;
    width: 120px;
}

.chart {
    height: 160px;
    width: 120px;
}

.stat-info {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
}

.count {
    font-size: 24px;
    font-weight: bold;
    color: #fff;
}

.label {
    font-size: 12px;
    color: rgba(255, 255, 255, 0.7);
    margin-top: 4px;
}

@media (max-width: 1280px) {

    .digit,
    .digit.comma {
        font-size: 28px;
        min-width: 24px;
    }
}
</style>