<template>
  <div style="max-width: 720px;margin: 0 auto;">
    <!-- <el-tabs v-model="activeName" type="card" :label="true">
      <el-tab-pane label="煎配信息" name="first">
        <div :style="{height: 80 * statusList.length + 'px'}" class="verticals">
          <el-steps direction="vertical" :active="statusList.length">
            <el-step v-for="(item, index) in statusList" :key="index" :title="item.currentStatusName"></el-step>
          </el-steps>
        </div>
      </el-tab-pane>
      <el-tab-pane label="物流信息" name="second">
        <div class="deliverySn">
          <div>
            <img src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2023/07/29/logo_sf_20230729104817A001.png" mode="" style="width: 35px;height: 35px;border-radius: 50%;margin-right: 10px;"></img>
            <span style="font-size: 14px;margin-right: 8px">顺丰快递</span>
            <span style="font-size: 14px;">{{ deliverySn }}</span>
          </div>
          <div>
            <text style="font-size: 14px;margin-right: 8px" @click="copy">复制</text>
            <a href="tel:95338" style="font-size: 14px;color: #000000;text-decoration: none;">打电话</a>
          </div>
        </div>
        <div :style="{height: 80 * statusList.length + 'px'}" class="verticals">
          <el-steps direction="vertical" :active="statusList.length">
            <el-step v-for="(item, index) in statusList" :key="index" :title="item.currentStatusName"></el-step>
          </el-steps>
        </div>
      </el-tab-pane>
    </el-tabs> -->
    <div class="fixedTop">
			<div class="rowjaic bottom" style="height: 40px;">
				<div v-for="(item,index) in watertatusList" :key='index' class="contenttab">
					<div @click="changeStatus(item.id)" :class="statusCursor==item.id?'statusActive':'statusNoActive'">
						{{item.name}}
					</div>
				</div>
			</div>
		</div>
		<div class="paddrl" v-if="statusCursor == 0">
      <div class="deliverySn">
				<div style="display: flex;">
					<img src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2024/11/06/wj_20241106105204A013.png" mode="" style="width: 35px;height: 35px;border-radius: 8px;margin-right: 10px;"></img>
					<div>
						<p style="font-size: 13px;margin: 0 0 3px;color: #848285;">煎药单号: {{ prescriptionNo }}</p>
						<p style="font-size: 15px;color: #4e4c4c;margin: 0;">患者姓名: {{ patientName }}</p>
					</div>
				</div>
			</div>
			<div class="box2">
				<div class="flow flex-y-center" v-if="statusList.length != 0">
					<div class="line"></div>
					<div>
						<div class="item flex-y-center" v-for="(item,index) in statusList" :key="index">
							<div class="dot flex-grow-0"></div>
							<div class="flex-grow-1">
								<div class="name" style="color: #848285;">{{item.createTime}}</div>
								<div class="title titles" v-if="item.currentStatusName == '待审核'">
									<span class="examinePass">待审核</span>
									<!-- <span class="renyuan">申请人员: {{ item.createBy }}</span> -->
								</div>
								<div class="title titles" v-else-if="item.currentStatusName == '已审核'">
									<span class="examinePass">审核通过</span>
									<span class="renyuan">审核人员: {{ item.createBy }}</span>
								</div>
								<div class="title titles" v-else-if="item.currentStatusName == '配药开始'">
									<span class="examinePass">配药开始</span>
									<span class="renyuan">配药人员: {{ item.createBy }}</span>
								</div>
								<div class="title titles" v-else-if="item.currentStatusName == '泡药开始'">
									<span class="examinePass">泡药开始</span>
									<span class="renyuan">泡药人员: {{ item.createBy }}</span>
								</div>
								<div class="title titles" v-else-if="item.currentStatusName == '泡药完成'">
									<span class="examinePass">泡药完成</span>
									<span class="renyuan">泡药人员: {{ item.createBy }}</span>
								</div>
								
								<div class="title titles" v-else-if="item.currentStatusName == '煎药开始'">
									<span class="examinePass">煎药开始</span>
									<span class="renyuan">煎药人员: {{ item.createBy }}</span>
								</div>
								<div class="title titles" v-else-if="item.currentStatusName == '煎药完成'">
									<span class="examinePass">煎药完成</span>
									<span class="renyuan">煎药人员: {{ item.createBy }}</span>
								</div>
								<div class="title titles" v-else-if="item.currentStatusName == '包装完成'">
									<span class="examinePass">包装完成</span>
									<span class="renyuan">包装人员: {{ item.createBy }}</span>
								</div>
								<div class="title titles" v-else-if="item.currentStatusName == '待发货'">
									<span class="examinePass">待发货</span>
									<span class="renyuan">发货人员: {{ item.createBy }}</span>
								</div>
								<div class="title titles" v-else-if="item.currentStatusName == '已发货'">
									<span class="examinePass">已发货</span>
									<span class="renyuan">发货人员: {{ item.createBy }}</span>
								</div>
							</div>
						</div>
					</div>
				</div>
        <div v-else style="text-align: center;color: #A5A5A5;margin: 30px 0;">
          暂无煎配信息~~
        </div>
			</div>
		</div>
		<!-- 物流信息 -->
		<div class="paddrl" v-else>
			<div class="deliverySn" v-if="deliverySn">
				<div style="display: flex;">
					<img src="https://xcxqd.houhejiankang.cn/prod-api/profile/upload/2023/07/29/logo_sf_20230729104817A001.png" mode="" style="width: 35px;height: 35px;border-radius: 50%;margin-right: 10px;"></img>
					<div>
						<p style="font-size: 13px;margin: 0 0 3px;color: #848285;">物流单号: <span>{{ deliverySn }}</span></p>
						<p style="font-size: 15px;color: #4e4c4c;margin: 0;">物流公司: 顺丰快递</p>
					</div>
				</div>
			</div>
			<div class="box2">
				<div class="flow flex-y-center" v-if="deliverySn">
					<div class="line"></div>
					<div>
						<div class="item flex-y-center" v-for="(item,index) in apiResultData.msgData.routeResps[0].routes">
							<div class="dot flex-grow-0"></div>
							<div class="flex-grow-1">
								<div class="title">{{item.remark}}</div>
								<div class="name">快件已到达{{item.acceptAddress}}</div>
								<div class="time">{{item.acceptTime}}</div>
							</div>
						</div>
					</div>
				</div>
        <div v-else style="text-align: center;color: #A5A5A5;margin: 30px 0;">
          暂无物流信息~~
        </div>
			</div>
		</div>
  </div>
</template>

<script>
import { listNewPrescriptionStatus } from "@/api/decUser/prescriptionStatus";
import { listLuyouCX } from "@/api/decUser/prescriptionDetail";

export default {
  name: "PrescriptionDetail",
  data() {
    return {
      statusList: [], // 状态列表
      activeName: 'first', // tab切换
      wuliuList: {}, // 物流单号
      apiResultData: {
        msgData: {
          routeResps: [
            {
              routes: []
            }
          ]
        }
      }, // 物流查询
      deliverySn: '',
      watertatusList: [{
          id: 0,
          name: '煎配信息'
        }, {
          id: 1,
          name: '物流信息'
        }
      ],
      statusCursor: 0, //状态下标
      prescriptionStatusList: [],
      prescriptionNo: '', // 煎药单号
      patientName: '', // 患者姓名
    };
  },
  created() {
    document.title = '中药煎配查询';
    this.prescriptionNo = window.location.search.split('=')[1].split('&')[0];
    this.patientName = decodeURI(window.location.search.split('=')[2]);
    this.getInfo()
    this.getluyouCX()
  },
  beforeCreate () {
    document.querySelector('body').setAttribute('style', 'background: #f8f8f8')
  },
  beforeDestroy () {
    document.querySelector('body').setAttribute('style', '')
  },
  methods: {
    getInfo() {
      listNewPrescriptionStatus({pageNum: 1, pageSize: 200, prescriptionNo: window.location.search.split('=')[1].split('&')[0]}).then(res => {
        this.statusList = res.rows.reverse();
      });
    },
    getluyouCX() {
      listLuyouCX({order_sn: window.location.search.split('=')[1].split('&')[0]}).then(res => {
        this.wuliuList = res;
        this.apiResultData = JSON.parse(this.wuliuList.apiResultData);
        this.deliverySn = this.apiResultData.msgData.routeResps[0].mailNo;
        this.apiResultData.msgData.routeResps[0].routes.reverse()
      });
    },
    copy() {
      const range = document.createRange();
      range.selectNode(document.getElementById('article'));
      const selection = window.getSelection();
      if(selection.rangeCount > 0) selection.removeAllRanges();
      selection.addRange(range);
      document.execCommand('copy');
      this.$modal.msgSuccess("复制成功");
    },
    changeStatus(id) { //改变订单状态
      this.statusCursor = id;
    },
  }
};
</script>
<style scoped>
.rowjaic {
  display: flex;
  align-items: center;
  background: #FFFFFF;
}
.contenttab {
  width: 50%;
  text-align: center;
}

.orderActive {
  font-size: 16px;
  font-weight: bold;
  color: #010101;
  border-bottom: 3px solid #010101;
  margin-bottom: -3px;
  line-height: 44px;
}
.paddrl {
  padding: 10px;
}
.orderNoActive {
  color: #BBBBBB;
  font-size: 16px;
}

.statusActive {
  color: #47A19C;
  font-size: 15px;
  border-bottom: 2px solid #47A19C;
  line-height: 40px;
  margin-bottom: -3px;
}

.statusNoActive {
  font-size: 15px;
  color: #BBBBBB;
}

.deliverySn {
  display: flex;
  justify-content: space-between;
  border-bottom: 1px solid #F1F1F1;
  padding: 20px;
  background: #FFFFFF;
  border-radius: 10px;
  margin-bottom: 10px;
}
	
.box2 {
  background: #fff;
  border-radius: 7px;
  padding: 3px 12px;
}
.box2 .flow {
  position: relative;
  overflow: hidden;
  margin: 15px 0;
}
.box2 .flow .item {
  margin-bottom: 20px;
  display: flex;
}
.box2 .flow .item .dot {
  width: 10px;
  height: 10px;
  background: #eff0f2;
  border-radius: 50%;
  position: relative;
  margin-right: 16px;
	margin-top: 4px;

}
.box2 .flow .item .title {
  color: #a5a5a5;
}
.box2 .flow .item .name {
  font-size: 0.75rem;
  margin-top: 3px;
  color: #707070;
}
.box2 .flow .item .time {
  font-size: 0.75rem;
  margin-top: 3px;
  color: #707070;
}

.box2 .flow .item:first-child {
  color: #47A19C;
}
.box2 .flow .item:first-child .title {
  color: #47A19C;
}
.box2 .flow .item:first-child .name {
  color: #47A19C;
}
.box2 .flow .item:first-child .time {
  color: #47A19C;
}
.box2 .flow .item:first-child .dot {
  background: #47A19C;
}
.box2 .flow .line {
  height: 100%;
  width: 1px;
  background: #eff0f2;
  position: absolute;
  left: 5px;
  z-index: 0;
}
.titles {
  color: #47A19C;
  margin-top: 3px;
}
.examinePass {
  font-weight: 600;
  font-size: 15px;
}
.renyuan {
  font-size: 13px;
  margin-left: 15px;
}
</style>