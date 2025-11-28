<template>
    <div class="list-container">
        <div class="content monitor" style="display: block;">
            <div class="head">
                <span class="col" style="width: 4rem;">时间日期</span>
                <span class="col" style="width: 3rem;">处方号</span>
                <span class="col" style="width: 6rem;">医疗机构</span>
                <span class="col" style="width: 4rem;">患者姓名</span>
                <span class="col" style="width: 4rem;">处方状态</span>
            </div>
            <div class="marquee-view">
                <div class="marquee">
                    <div class="row" v-for="(item, index) in formattedList" :key="index">
                        <span class="col" style="width: 4rem; color: #00baff;">{{ item.time }}</span>
                        <span class="col" style="width: 5rem; color: #00baff;">{{ item.prescriptionNo }}</span>
                        <span class="col" style="width: 6rem; color: #00baff;">{{ item.hospitalName }}</span>
                        <span class="col" style="width: 4rem;">{{ maskName(item.patientName) }}</span>
                        <span class="col" style="width: 4rem; color: #00baff;">{{ item.realtimeStatus }}</span>

                        <!--                         
                        <span class="col"
                            :style="{ color: item.status === '1' ? '#52c41a' : '#ff4d4f', width: '4rem' }">{{
                                item.status === '1' ? '已开' : '未开' }}</span> -->
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
export default {
    props: {
        prescriptionData: {
            type: Array,
            default: () => []
        }
    },
    computed: {
        formattedList() {
            const today = new Date();
            today.setHours(0, 0, 0, 0); // 清除时间部分，只比较日期

            if(this.prescriptionData.today && this.prescriptionData.today.length > 0){
                return this.prescriptionData.today
                .map(item => {
                    if (!item.prescriptionTime) return null;

                    // 解析日期时间
                    const dateObj = new Date(item.prescriptionTime.replace(' ', 'T') + 'Z'); // 加 'Z' 表示 UTC
                    const prescriptionDate = new Date(dateObj);
                    prescriptionDate.setHours(0, 0, 0, 0);

                    // 检查是否是今天
                    if (prescriptionDate.getTime() === today.getTime()) {
                        return {
                            time: `${dateObj.getFullYear()}-${String(dateObj.getMonth() + 1).padStart(2, '0')}-${String(dateObj.getDate()).padStart(2, '0')}`,
                            prescriptionNo: item.prescriptionNo || '',
                            hospitalName: item.hospitalName || '',
                            patientName: item.patientName || '',
                            status: item.status || '0',
                            currentStatusName: item.currentStatusName || '',
                            realtimeStatus: item.realtimeStatus || ''
                        };
                    }
                    return null;
                })
                .filter(Boolean); // 过滤掉 null 值
            }
        }
    },
    mounted() {

    },
    methods: {
        setDay() {
            const today = new Date().toLocaleDateString('zh-CN', { timeZone: 'Asia/Shanghai' });
            newVal = newVal.filter(prescription => {
                // 将日期时间字符串中的空格替换为 'T'，以符合 ISO 8601 格式
                const isoPrescriptionTime = prescription.prescriptionTime.replace(' ', 'T');

                // 创建一个 Date 对象
                const date = new Date(isoPrescriptionTime);

                // 获取中国时区的日期字符串
                const prescriptionDate = date.toLocaleDateString('zh-CN', { timeZone: 'Asia/Shanghai' });

                // 比较日期
                return prescriptionDate === today;
            });
        },
        maskName(name) {
            if (!name) return '';
            if (name.length <= 2) {
            // 名字 <=2 个字时：只保留第一个字，后面打 *
            return name[0] + '*';
            }
            // 名字 >=3 个字时：保留首尾，中间替换为 *
            return name[0] + '*'.repeat(name.length - 2) + name[name.length - 1];
        }

        
    }
};
</script>
<style scoped>
/* 外部大框架 */
.list-container {
    background: rgba(0, 0, 0, 0.2);
    border-radius: 8px;
    padding: 15px;
    height: 320px;
    overflow: hidden;
}

/* 表头样式 */
.head {
    display: flex;
    padding: 10px 0 10px 0;
    color: #fff;
    font-size: 14px;
    border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.marquee-view {
    height: calc(100% - 40px);
    overflow: hidden;
    position: relative;
}

/* 动画 */
.marquee {
    animation: scrolling 2s linear infinite;
}

/* 表格样式 */
.row {
    display: flex;
    padding: 10px 0;
    font-size: 14px;
    color: #fff;
    border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.col {
    text-align: center;
}

@keyframes scrolling {
    0% {}

    100% {
        transform: translateY(-50%);
    }
}

/* 鼠标悬停时暂停动画 */
.marquee:hover {
    animation-play-state: paused;
}
</style>