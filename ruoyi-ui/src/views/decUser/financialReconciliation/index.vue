<template>
    <div class="app-container">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"
            label-width="68px">
            <el-row class="nowrap">
                <el-form-item label="医院名称" prop="hospitalName">
                    <el-select v-model="queryParams.hospitalName" placeholder="请选择医院名称" clearable filterable
                        style="width: 140px;" @change="handleQuery">
                        <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
                            :value="dict.label"></el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="处方类型" prop="prescriptionType">
                    <el-select v-model="queryParams.prescriptionType" placeholder="请选择处方类型" clearable filterable
                        style="width: 140px;" @change="handleQuery">
                        <el-option v-for="dict in dict.type.dec_prescription_type" :key="dict.value" :label="dict.label"
                            :value="dict.value"></el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="开方时间">
                    <el-date-picker v-model="dateRange" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss"
                        type="daterange" range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
                        :default-time="['00:00:00', '23:59:59']" ></el-date-picker>
                </el-form-item>
                <el-form-item label="出库时间">
                    <el-date-picker v-model="dateRange2" style="width: 240px" value-format="yyyy-MM-dd HH:mm:ss"
                        type="daterange" range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
                        :default-time="['00:00:00', '23:59:59']" ></el-date-picker>
                </el-form-item>
                <el-form-item label="" prop="patFlag" class="marleftauto">
                    <el-radio v-model="activeModel" label=""
                        @click.native.prevent="onRadioChange('flood')">高级搜索</el-radio>
                </el-form-item>

                <el-form-item class="flex">
                    <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
                    <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
                </el-form-item>
            </el-row>
            <el-form-item label="医生姓名" prop="doctorName" v-if="gaojiSearch">
                <el-input v-model="queryParams.doctorName" placeholder="请输入医生姓名" clearable
                    @keyup.enter.native="handleQuery" />
            </el-form-item>
            <el-form-item label="药材类型" prop="medicinalType" v-if="gaojiSearch">
                    <el-select v-model="queryParams.medicinalType" placeholder="请选择药材类型" clearable filterable
                        style="width: 140px;" @change="handleQuery">
                        <el-option v-for="dict in dict.type.dec_medicinal_type" :key="dict.value" :label="dict.label"
                            :value="dict.value"></el-option>
                    </el-select>
                </el-form-item>
        </el-form>

        <el-row :gutter="10" class="mb8">
            <el-col :span="1.5">
                <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
                    v-hasPermi="['decUser:purchaseInventory:export']">导出</el-button>
            </el-col>
            <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>


        <el-table v-loading="loading" :data="purchaseInventoryList" @selection-change="handleSelectionChange"
            @sort-change="handleSortChange">
            <el-table-column type="selection" width="55" align="center" />
            <!-- <el-table-column label="id" align="center" prop="id" v-if="false" /> -->
            <el-table-column label="医院名称" align="center" prop="hospitalName" />
            <el-table-column label="处方数量(付数)" align="center" prop="totalAmount">
                <template slot-scope="scope">
                    {{ scope.row.totalAmount }}({{ scope.row.totalPairs }})
                </template>
            </el-table-column>
            <!-- <el-table-column label="医院编码" align="center" prop="hospitalCode" /> -->
            <!-- <el-table-column label="处方付数" align="center" prop="totalPairs" /> -->
            <!-- <el-table-column label="共使用数量" align="center" prop="drugAmount" /> -->
            <el-table-column label="处方总金额" align="center" prop="totalMoney" />
            <el-table-column label="代煎处方（付数）" align="center">
                <template slot-scope="scope">
                    {{ scope.row.daijianAmount }}({{ scope.row.daijianPairs }})
                </template>
            </el-table-column>
            <el-table-column label="代煎费" align="center" prop="decoctMoney" />
            <el-table-column label="调配费" align="center" prop="adjustMoney" />
            <el-table-column label="药材费用" align="center" prop="medicinalMoney" />
            <el-table-column label="集采金额" align="center" prop="jicaiMoney" />
            <el-table-column label="药材进价" align="center" prop="drugSechengPrice" />
            <el-table-column label="当前类型药材售价" align="center" prop="specificMedicinalMoney" v-if="queryParams.medicinalType" />


            <el-table-column label="操作"><template slot-scope="scope">
                    <el-button type="text" size="mini" @click="handleEdit(scope.row)">查看详情</el-button>
                </template>
            </el-table-column>

        </el-table>

        <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
            :limit.sync="queryParams.pageSize" @pagination="getList" />

    </div>
</template>

<script>
import { financialReconciliation } from "@/api/decUser/prescriptionDetail";
import { listDrugInfo, getDrugList } from "@/api/decUser/drugInfo"; // 药品列表
export default {
    name: "PurchaseInventory",
    dicts: ["hospital_dict", "dec_prescription_type","dec_medicinal_type"],
    data() {
        return {
            // 按钮loading
            buttonLoading: false,
            // 遮罩层
            loading: true,
            // 选中数组
            ids: [],
            // 非单个禁用
            single: true,
            // 非多个禁用
            multiple: true,
            // 显示搜索条件
            showSearch: true,
            // 总条数
            total: 0,
            dateRange: [],
            dateRange2: [],
            activeModel: 'flood',
            gaojiSearch: false,
            // 集采库存表格数据
            purchaseInventoryList: [],
            selectedHospital: null, // 临时存储选中的医院对象
            itemform: {
                drugName: null
            }, // 子项数据
            // 弹出层标题
            title: "",
            // 是否显示弹出层
            open: false,
            // 是否显示弹出层
            addOpen: false,
            operationType: '2',
            // 查询参数
            queryParams: {
                pageNum: 1,
                pageSize: 10,
                prescriptionStatus: '1',
                drugCode: undefined,
                drugName: undefined,
                hospitalCode: undefined,
                hospitalName: undefined,
                hospitalCode: undefined,
                beginTime: undefined,
                endTime: undefined,
            },
            drugName: null,
            isAdd: false,
            // 表单参数
            form: {

            },
            // 表单校验
            rules: {
                id: [
                    { required: true, message: "id不能为空", trigger: "blur" }
                ],
                drugCode: [
                    { required: true, message: "药品编码不能为空", trigger: "blur" }
                ],
                drugName: [
                    { required: true, message: "药品名称不能为空", trigger: "blur" }
                ],
                hospitalCode: [
                    { required: true, message: "医院编码不能为空", trigger: "blur" }
                ],
                //         addPeople: [
                // { required: true, message: "添加人不能为空", trigger: "blur" }
                //         ],

                hospitalName: [
                    { required: true, message: "医院名称不能为空", trigger: "blur" }
                ],
                drugAmount: [
                    { required: true, message: "集采库存不能为空", trigger: "blur" }
                ],
                validStartDate: [
                    { required: true, message: "请选择有效期开始日期", trigger: "blur" }
                ],
                validDateRange: [
                    { required: true, message: "请选择有效期日期范围", trigger: "blur" }
                ],
                validEndDate: [
                    { required: true, message: "请选择有效期截止日期", trigger: "blur" },
                    {
                        validator: (rule, value, callback) => {
                            if (this.form.validStartDate && value < this.form.validStartDate) {
                                callback(new Error("截止日期不能早于开始日期"));
                            } else {
                                callback();
                            }
                        },
                        trigger: "blur"
                    }
                ]
            }
        };
    },
    created() {
        this.getList();
    },
    methods: {
        onRadioChange(e) {
            if (this.activeModel === e) {
                this.activeModel = ''
                this.gaojiSearch = true
                return
            } else {
                this.activeModel = e
                this.gaojiSearch = false
            }
        },
        handleEdit(row) {
            console.log(this.queryParams);
            // 方法2：如果是新标签页打开
            this.$router.push({
                path: '/dec/prescriptionDetail',
                query: {
                    hospitalName: row.hospitalName,
                    activeName: 'fifth',
                    prescriptionStatus: 1,
                    prescriptionType: this.queryParams.prescriptionType,
                    beginTime: this.queryParams.beginTime,
                    endTime: this.queryParams.endTime,
                    doctorName: this.queryParams.doctorName
                }
            });
        },
        // 自定义校验规则
        validateAmount(rule, value, callback) {
            if (this.operationType === '2') { // 减库存操作
                if (value > this.form.drugAmount) {
                    callback(new Error('减库存数量不能大于当前库存'));
                } else {
                    callback();
                }
            } else { // 加库存操作，无限制
                callback();
            }
        },
        handleStatusChange(row, num) {
            let that = this;
            let text = row.status == "1" ? "停用" : "启用";

            if (num == 1) {
                return
            }
            that.$modal.confirm('确认要"' + text + '"药品名称为"' + row.drugName + '"的数据吗？').then(function () {
                return updatePurchaseInventory(row);
            }).then(() => {
                that.$modal.msgSuccess(text + "成功");
            }).catch(function () {
                that.$modal.msg('已取消操作');
                row.status = row.status == "1" ? "0" : "1";
            });
        },
        formatNumber(value) {
            return value != null ? Number(value).toFixed(2) : "0.00";
        },
        handleSelectGoodsHospital(hospital) {
            if (hospital) {
                this.form.hospitalName = hospital.label;
                this.form.hospitalCode = hospital.value; // 假设 value 是医院编码
            } else {
                this.form.hospitalName = "";
                this.form.hospitalCode = "";
            }
        },
        handleSelectGoods(item) { // 选择药品
            this.drugName = item.drugName;
            this.form.drugName = item.drugName;
            this.form.drugCode = item.drugCode;
            this.$set(this.form, 'drugName', item.drugName);
            this.$set(this.form, 'drugCode', item.drugCode);
            this.$refs.form.validateField('drugName');

        },
        querySearchGoods(queryString, cb) {
            var data = { pageNum: 1, pageSize: 50, drugName: queryString, status: "0", drugTypes: '5,6' }
            // listDrugInfo(data).then(response => {
            getDrugList(data).then(response => {
                const newData = response.rows.map((item) => {

                    return {
                        value: item['drugName'],
                        id: item['id'],
                        drugName: item['drugName'],
                        drugCode: item['drugCode'],

                    }
                })

                cb(newData)
            });
        },
        /** 查询集采库存列表 */
        getList() {
            this.loading = false;
            financialReconciliation(this.queryParams).then(response => {
                this.purchaseInventoryList = response.rows;
                this.total = response.total;
                this.loading = false;
            })
        },
        // 取消按钮
        cancel() {
            this.open = false;
            this.reset();
        },
        // 取消按钮
        cancelAdd() {
            this.addOpen = false;
            this.reset();
        },
        // 表单重置
        reset() {
            this.selectedHospital = null;
            this.form = {
                id: undefined,
                drugCode: undefined,
                drugName: undefined,
                hospitalCode: undefined,
                hospitalName: undefined,
                drugAmount: 0,
                validStartDate: undefined,
                validEndDate: undefined,
                validDateRange: []
            };
            this.resetForm("form");
        },
        /** 搜索按钮操作 */
        handleQuery() {
            this.queryParams.pageNum = 1;

            if (this.dateRange && this.dateRange.length > 0) {
                this.queryParams.beginTime = this.dateRange[0];
                this.queryParams.endTime = this.dateRange[1];
            } else {
                this.queryParams.beginTime = undefined;
                this.queryParams.endTime = undefined;
            }
            if (this.dateRange2 && this.dateRange2.length > 0) {
                this.queryParams.beginUpdateTime = this.dateRange2[0];
                this.queryParams.endUpdateTime = this.dateRange2[1];
            } else {
                this.queryParams.beginUpdateTime = undefined;
                this.queryParams.endUpdateTime = undefined;
            }
            this.getList();
        },
        /** 重置按钮操作 */
        resetQuery() {
            this.dateRange = [];
            this.dateRange2 = [];
            this.resetForm("queryForm");
            this.handleQuery();
        },
        // 多选框选中数据
        handleSelectionChange(selection) {
            this.ids = selection.map(item => item.id)
            this.single = selection.length !== 1
            this.multiple = !selection.length
        },

        handleSortChange(column) {
            this.queryParams.orderByColumn = column.prop;
            this.queryParams.isAsc = column.order == 'descending' ? 'desc' : 'asc';
            this.getList();
        },
        /** 导出按钮操作 */
        handleExport() {
            this.download('/dec/prescriptionDetail/financialReconciliationExport', {
                ...this.queryParams
            }, `财务对账_${new Date().getTime()}.xlsx`)
        }
    }
};
</script>