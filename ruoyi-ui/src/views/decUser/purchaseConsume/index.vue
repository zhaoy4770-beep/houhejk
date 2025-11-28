<template>
    <div class="app-container">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"
            label-width="68px">

            <el-form-item label="检索" prop="drugName">
                <el-input v-model="queryParams.drugName" placeholder="请输入药品名称或编码" clearable
                    @keyup.enter.native="handleQuery" />
            </el-form-item>
            <el-form-item label="医院名称" prop="hospitalName">
                <el-select v-model="queryParams.hospitalName" placeholder="请选择医院名称" clearable filterable
                    style="width: 140px;" @change="handleQuery">
                    <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
                        :value="dict.label"></el-option>
                </el-select>
            </el-form-item>
            <el-form-item>
                <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
                <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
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
            <el-table-column label="药品编码" align="center" prop="drug_code" />
            <el-table-column label="药品名称" align="center" prop="drug_name" />
            <!-- <el-table-column label="医院编码" align="center" prop="hospitalCode" /> -->
            <el-table-column label="医院名称" align="center" prop="hospital_name" />
            <!-- <el-table-column label="共使用数量" align="center" prop="drugAmount" /> -->
            <el-table-column label="本期使用数量" align="center" prop="total_consumed" sortable="custom"
                :sort-orders="['descending', 'ascending']" />
            <el-table-column label="本期剩余数量" align="center" prop="current_inventory" sortable="custom"
                :sort-orders="['descending', 'ascending']" />
            <el-table-column label="本期总量" align="center" prop="remaining_inventory" sortable="custom"
                :sort-orders="['descending', 'ascending']" />

            <el-table-column label="有效期开始" align="center" prop="valid_start_date" :show-overflow-tooltip="true"
                width="180" />
            <el-table-column label="有效期截止" align="center" prop="valid_end_date" :show-overflow-tooltip="true"
                width="180" />
            <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180px">
                <template slot-scope="scope">
                    <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
                        v-hasPermi="['decUser:purchaseInventory:edit']">查看</el-button>
                </template>
</el-table-column> -->
        </el-table>

        <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
            :limit.sync="queryParams.pageSize" @pagination="getList" />

        <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
            <el-form ref="form" :model="form" :rules="rules" label-width="100px">
                <!-- 药材名称（新增模式） -->
                <el-form-item label="药材名称" prop="drugName" v-if="isAdd">
                    <el-autocomplete class="inline-input" v-model="form.drugName" :fetch-suggestions="querySearchGoods"
                        @select="handleSelectGoods" placeholder="请输入药材名称" clearable style="width: 220px" />
                </el-form-item>

                <!-- 药品编码 + 名称（编辑模式） -->
                <template v-else>
                    <el-form-item label="药品编码" prop="drugCode">
                        <el-input v-model="form.drugCode" placeholder="请输入药品编码" disabled />
                    </el-form-item>
                    <el-form-item label="药品名称" prop="drugName">
                        <el-input v-model="form.drugName" placeholder="请输入药品名称" disabled />
                    </el-form-item>
                </template>

                <!-- 医院名称（新增模式） -->
                <el-form-item label="医院名称" prop="hospitalName" v-if="isAdd">
                    <el-select v-model="selectedHospital" placeholder="请选择医院名称" clearable filterable
                        @change="handleSelectGoodsHospital" :disabled="!isAdd">
                        <el-option v-for="dict in dict.type.hospital_dict" :key="dict.value" :label="dict.label"
                            :value="dict" />
                    </el-select>
                </el-form-item>

                <!-- 医院名称（编辑模式） -->
                <el-form-item label="医院名称" prop="hospitalName" v-else>
                    <el-input v-model="form.hospitalName" placeholder="医院名称" disabled />
                </el-form-item>

                <!-- 集采库存 -->
                <el-form-item label="集采库存" prop="drugAmount" :style="{ width: '160px' }">
                    <el-input-number v-model="form.drugAmount" :min="0" :precision="2" style="width: 140px"
                        :disabled="!isAdd" />
                </el-form-item>

                <!-- 有效期起止（日期范围选择器） -->
                <el-form-item label="有效期" prop="validDateRange">
                    <el-date-picker v-model="form.validDateRange" type="daterange" range-separator="至"
                        start-placeholder="开始日期" end-placeholder="截止日期" value-format="yyyy-MM-dd" style="width: 220px"
                        :disabled="!isAdd" />
                </el-form-item>

                <!-- 状态（仅编辑模式） -->
                <el-form-item label="状态" prop="status" v-if="!isAdd">
                    <el-switch v-model="form.status" active-value="0" inactive-value="1"
                        @change="handleStatusChange(form, 1)"></el-switch>
                </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
                <el-button @click="cancel">取 消</el-button>
            </div>
        </el-dialog>

        <!-- 加/减集采库存对话框 -->
        <el-dialog :title="title" :visible.sync="addOpen" width="500px" append-to-body>
            <el-form ref="form" :model="form" :rules="rules" label-width="80px">
                <el-form-item label="药品编码" prop="drugCode">
                    <el-input v-model="form.drugCode" placeholder="请输入药品编码" disabled />
                </el-form-item>
                <el-form-item label="药品名称" prop="drugName">
                    <el-input v-model="form.drugName" placeholder="请输入药品名称" disabled />
                </el-form-item>

                <el-form-item label="医院名称" prop="hospitalName">
                    <el-input v-model="form.hospitalName" placeholder="医院名称" disabled />
                </el-form-item>

                <el-form-item label="当前库存" prop="drugAmount" :style="{ width: '160px' }">
                    <el-input-number v-model="form.drugAmount" :min="0" :precision="2" style="width: 140px"
                        :disabled="!isAdd" />
                </el-form-item>

                <el-form-item label="操作类型" prop="operationType">
                    <el-radio-group v-model="operationType">
                        <el-radio label="1">加</el-radio>
                        <el-radio label="2">减</el-radio>
                    </el-radio-group>
                </el-form-item>
                <el-form-item label="数量" prop="amount" :style="{ width: '250px' }" :rules="[
                    { required: true, message: '数量不能为空', trigger: 'blur' },
                    { validator: validateAmount, trigger: 'blur' }
                ]">
                    <el-input-number v-model="form.amount" :min="0" :precision="2" style="width: 140px" />
                </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
                <el-button @click="cancelAdd">取 消</el-button>
            </div>
        </el-dialog>
    </div>
</template>

<script>
import { listPurchaseInventory, getPurchaseInventory, delPurchaseInventory, addPurchaseInventory, updatePurchaseInventory, getPurchaseConsume } from "@/api/decUser/purchaseInventory";
import { listDrugInfo, getDrugList } from "@/api/decUser/drugInfo"; // 药品列表
export default {
    name: "PurchaseInventory",
    dicts: ["hospital_dict"],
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
                drugCode: undefined,
                drugName: undefined,
                hospitalCode: undefined,
                hospitalName: undefined,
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
            this.loading = true;
            getPurchaseConsume(this.queryParams).then(response => {
                this.purchaseInventoryList = response.rows;
                this.total = response.total;
                this.loading = false;
            });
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
            this.getList();
        },
        /** 重置按钮操作 */
        resetQuery() {
            this.resetForm("queryForm");
            // 重置排序参数
            this.queryParams.orderByColumn = undefined;
            this.queryParams.isAsc = undefined;
            this.handleQuery();
        },
        // 多选框选中数据
        handleSelectionChange(selection) {
            this.ids = selection.map(item => item.id)
            this.single = selection.length !== 1
            this.multiple = !selection.length
        },
        /** 新增按钮操作 */
        handleAdd() {
            this.reset();
            this.isAdd = true;
            this.open = true;
            this.title = "添加集采库存";
            // 查询集采药材

        },
        handleSortChange(column) {

            if (column.prop && column.order) {
                this.queryParams.orderByColumn = column.prop;
                this.queryParams.isAsc = column.order === 'ascending' ? 'asc' : 'desc';
            } else {
                // 如果排序被清除，重置排序参数
                this.queryParams.orderByColumn = undefined;
                this.queryParams.isAsc = undefined;
            }
            this.getList();
        },
        /** 修改按钮操作 */
        handleUpdate(row) {
            this.isAdd = false;
            this.loading = true;
            this.reset();
            const id = row.id || this.ids
            getPurchaseInventory(id).then(response => {
                this.loading = false;
                this.drugName = response.data.drugName;
                this.form = response.data;
                this.form.validDateRange = [
                    this.form.validStartDate,
                    this.form.validEndDate
                ];
                this.open = true;
                this.title = "修改集采库存";
            });
        },
        /** 加/减库存 */
        handleUpdateAdd(row) {
            this.operationType = '2';
            this.isAdd = false;
            this.loading = true;
            this.reset();
            const id = row.id || this.ids
            getPurchaseInventory(id).then(response => {
                this.loading = false;
                this.drugName = response.data.drugName;
                this.form = response.data;
                this.addOpen = true;
                this.title = "加/减库存";
            });
        },
        /** 提交按钮 */
        async submitForm() {
            const valid = await this.$refs["form"].validate();
            if (!valid) return;
            try {
                if (this.drugName != this.form.drugName) {
                    this.$modal.msgError("药品名称错误！！！");
                    return;
                }

                this.buttonLoading = true;

                // 存在 ID 时直接更新
                if (this.form.id != null) {
                    await this.updatePurchaseInventory();
                    return;
                }

                this.form.validStartDate = this.form.validDateRange[0];
                this.form.validEndDate = this.form.validDateRange[1];
                // 检查药品是否已存在
                const { rows: existingItems } = await listPurchaseInventory({
                    drugCode: this.form.drugCode,
                    hospitalCode: this.form.hospitalCode,
                    validStartDate: this.form.validStartDate,
                    validEndDate: this.form.validEndDate,
                    addType: '1'
                });

                if (Number(this.form.drugAmount) <= 0) {
                    this.$modal.msgError("集采库存数量大于必须大于0！！");
                    return;
                }


                if (existingItems.length > 0) {
                    this.$message.error("该日期范围已存在，请修改！");
                    return;
                }
                // 新增药品
                await this.addPurchaseInventory();
                // if (existingItems.length > 0) {
                //   // 提示用户确认
                //   const confirmed = await this.$confirm(
                //     `该药品在该医院已存在（当前库存：${existingItems[0].drugAmount}），是否合并库存？`,
                //     "提示",
                //     { type: "warning" }
                //   );
                //   if (!confirmed) {
                //     this.buttonLoading = false;
                //     return;
                //   }
                //   // 合并库存并更新
                //   this.form.id = existingItems[0].id;
                //   this.form.drugAmount += Number(existingItems[0].drugAmount);
                //   await this.updatePurchaseInventory();
                // } else {
                //   // 新增药品
                //   await this.addPurchaseInventory();
                // }
            } catch (error) {
                this.$modal.msgError(error.message || "操作失败");
            } finally {
                this.buttonLoading = false;
            }
        },

        /** 通用提交方法 */
        async submitOperation(apiFn, successMsg) {
            try {
                this.form.operationType = this.operationType;
                await apiFn(this.form);
                this.$modal.msgSuccess(successMsg);
                this.open = false;
                this.addOpen = false;

                this.getList();
            } catch (error) {
                throw error; // 抛出错误给上层捕获
            }
        },

        /** 添加库存 */
        addPurchaseInventory() {
            return this.submitOperation(addPurchaseInventory, "添加成功");
        },

        /** 更新库存 */
        updatePurchaseInventory() {
            return this.submitOperation(updatePurchaseInventory, "修改成功");
        },
        /** 删除按钮操作 */
        handleDelete(row) {
            const ids = row.id || this.ids;
            this.$modal.confirm('是否确认删除集采库存编号为"' + ids + '"的数据项？').then(() => {
                this.loading = true;
                return delPurchaseInventory(ids);
            }).then(() => {
                this.loading = false;
                this.getList();
                this.$modal.msgSuccess("删除成功");
            }).catch(() => {
            }).finally(() => {
                this.loading = false;
            });
        },
        /** 导出按钮操作 */
        handleExport() {
            this.download('decUser/purchaseInventory/purchaseConsumeExport', {
                ...this.queryParams
            }, `集采消耗统计_${new Date().getTime()}.xlsx`)
        }
    }
};
</script>