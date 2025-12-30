<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="访客ID" prop="visitorId">
        <el-input
          v-model="queryParams.visitorId"
          placeholder="请输入访客ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="入场时间" prop="checkInTime">
        <el-date-picker clearable
          v-model="queryParams.checkInTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择入场时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="离场时间" prop="checkOutTime">
        <el-date-picker clearable
          v-model="queryParams.checkOutTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择离场时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="被访人姓名" prop="hostName">
        <el-input
          v-model="queryParams.hostName"
          placeholder="请输入被访人姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="被访人电话" prop="hostPhone">
        <el-input
          v-model="queryParams.hostPhone"
          placeholder="请输入被访人电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="被访单位/部门" prop="hostUnit">
        <el-input
          v-model="queryParams.hostUnit"
          placeholder="请输入被访单位/部门"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="访问事由" prop="reason">
        <el-input
          v-model="queryParams.reason"
          placeholder="请输入访问事由"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="事由详情" prop="reasonDetail">
        <el-input
          v-model="queryParams.reasonDetail"
          placeholder="请输入事由详情"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="二维码路径" prop="qrCode">
        <el-input
          v-model="queryParams.qrCode"
          placeholder="请输入二维码路径"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['visitor:record:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['visitor:record:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['visitor:record:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['visitor:record:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="recordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="记录ID" align="center" prop="recordId" />
      <el-table-column label="访客ID" align="center" prop="visitorId" />
      <el-table-column label="入场时间" align="center" prop="checkInTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.checkInTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="离场时间" align="center" prop="checkOutTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.checkOutTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" />
      <el-table-column label="被访人姓名" align="center" prop="hostName" />
      <el-table-column label="被访人电话" align="center" prop="hostPhone" />
      <el-table-column label="被访单位/部门" align="center" prop="hostUnit" />
      <el-table-column label="访问事由" align="center" prop="reason" />
      <el-table-column label="事由详情" align="center" prop="reasonDetail" />
      <el-table-column label="二维码路径" align="center" prop="qrCode" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['visitor:record:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['visitor:record:remove']"
          >删除</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-switch-button"
            @click="handleCheckout(scope.row)"
            v-if="scope.row.status == '0'"
          >签退</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改访客进出记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="访客ID" prop="visitorId">
          <el-input v-model="form.visitorId" placeholder="请输入访客ID" />
        </el-form-item>
        <el-form-item label="入场时间" prop="checkInTime">
          <el-date-picker clearable
            v-model="form.checkInTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择入场时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="离场时间" prop="checkOutTime">
          <el-date-picker clearable
            v-model="form.checkOutTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择离场时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="被访人姓名" prop="hostName">
          <el-input v-model="form.hostName" placeholder="请输入被访人姓名" />
        </el-form-item>
        <el-form-item label="被访人电话" prop="hostPhone">
          <el-input v-model="form.hostPhone" placeholder="请输入被访人电话" />
        </el-form-item>
        <el-form-item label="被访单位/部门" prop="hostUnit">
          <el-input v-model="form.hostUnit" placeholder="请输入被访单位/部门" />
        </el-form-item>
        <el-form-item label="访问事由" prop="reason">
          <el-input v-model="form.reason" placeholder="请输入访问事由" />
        </el-form-item>
        <el-form-item label="事由详情" prop="reasonDetail">
          <el-input v-model="form.reasonDetail" placeholder="请输入事由详情" />
        </el-form-item>
        <el-form-item label="二维码路径" prop="qrCode">
          <el-input v-model="form.qrCode" placeholder="请输入二维码路径" />
        </el-form-item>
        <el-form-item label="删除标志" prop="delFlag">
          <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listRecord, getRecord, delRecord, addRecord, updateRecord, checkoutVisitRecord } from "@/api/visitor/record";
export default {
  name: "Record",
  data() {
    return {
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
      // 访客进出记录表格数据
      recordList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        visitorId: null,
        checkInTime: null,
        checkOutTime: null,
        status: null,
        hostName: null,
        hostPhone: null,
        hostUnit: null,
        reason: null,
        reasonDetail: null,
        qrCode: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        visitorId: [
          { required: true, message: "访客ID不能为空", trigger: "blur" }
        ],
        checkInTime: [
          { required: true, message: "入场时间不能为空", trigger: "blur" }
        ],
        hostName: [
          { required: true, message: "被访人姓名不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询访客进出记录列表 */
    getList() {
      this.loading = true
      listRecord(this.queryParams).then(response => {
        this.recordList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        recordId: null,
        visitorId: null,
        checkInTime: null,
        checkOutTime: null,
        status: null,
        hostName: null,
        hostPhone: null,
        hostUnit: null,
        reason: null,
        reasonDetail: null,
        qrCode: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.recordId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加访客进出记录"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const recordId = row.recordId || this.ids
      getRecord(recordId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改访客进出记录"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.recordId != null) {
            updateRecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addRecord(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const recordIds = row.recordId || this.ids
      this.$modal.confirm('是否确认删除访客进出记录编号为"' + recordIds + '"的数据项？').then(function() {
        return delRecord(recordIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('visitor/record/export', {
        ...this.queryParams
      }, `record_${new Date().getTime()}.xlsx`)
    },

    /** 签退按钮操作 */
    handleCheckout(row) {
      const recordId = row.recordId || this.ids;
      this.$modal.confirm('是否确认签退访客 "' + row.hostName + '" 的访问记录？').then(function() {
        return checkoutVisitRecord({ recordId: recordId });
      }).then(() => {
        this.getList(); // 刷新列表
        this.$modal.msgSuccess("签退成功");
      }).catch(() => {});
    }
  }
}
</script>
