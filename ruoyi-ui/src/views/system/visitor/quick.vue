<template>
  <div class="app-container">
    <el-card class="box-card" style="width: 600px; margin: 20px auto;">
      <div slot="header" class="clearfix">
        <span><i class="el-icon-timer"></i> 访客快速登记入场</span>
      </div>
      
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="访客手机" prop="visitorPhone">
          <el-input 
            v-model="form.visitorPhone" 
            placeholder="输入手机号后回车" 
            @keyup.enter.native="handleSearchPhone"
            clearable
          >
            <el-button slot="append" icon="el-icon-search" @click="handleSearchPhone"></el-button>
          </el-input>
        </el-form-item>

        <el-form-item label="访客姓名" prop="visitorName">
          <el-input 
            v-model="form.visitorName" 
            placeholder="老访客自动回显，新访客请填写" 
            :disabled="isOldVisitor"
          />
        </el-form-item>
        
        <el-divider content-position="center">访问详情</el-divider>

        <el-form-item label="被访人" prop="hostName">
          <el-input v-model="form.hostName" placeholder="被访人姓名" />
        </el-form-item>
        
        <el-form-item label="访问事由" prop="reason">
          <el-input v-model="form.reason" placeholder="例如：面试、送货" />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" style="width: 100%" @click="submitForm" :loading="loading">确认入场</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
// 注意路径：根据你实际存放 visitor.js 和 record.js 的位置调整
import { getVisitorByPhone, addVisitor } from "@/api/visitor/visitor";
import { addRecord } from "@/api/visitor/record";

export default {
  name: "QuickRegister",
  data() {
    return {
      loading: false,
      isOldVisitor: false,
      form: {
        visitorId: null,
        visitorPhone: "",
        visitorName: "",
        hostName: "",
        reason: ""
      },
      rules: {
        visitorPhone: [
          { required: true, message: "手机号不能为空", trigger: "blur" },
          { min: 11, max: 11, message: "手机号格式不正确", trigger: "blur" }
        ],
        visitorName: [
          { required: true, message: "姓名不能为空", trigger: "blur" }
        ],
        hostName: [
          { required: true, message: "被访人不能为空", trigger: "blur" }
        ]
      }
    };
  },
  methods: {
    // 1. 查手机号
    handleSearchPhone() {
      if (!this.form.visitorPhone || this.form.visitorPhone.length !== 11) {
        this.$modal.msgError("请输入11位手机号");
        return;
      }
      const loading = this.$loading({ text: "正在查询..." });
      getVisitorByPhone(this.form.visitorPhone).then(response => {
        loading.close();
        if (response.data) {
          // 找到了：老访客
          this.isOldVisitor = true;
          this.form.visitorId = response.data.visitorId;
          this.form.visitorName = response.data.name;
          this.$modal.msgSuccess("欢迎回来，" + response.data.name);
        } else {
          // 没找到：新访客
          this.isOldVisitor = false;
          this.form.visitorId = null;
          this.form.visitorName = "";
          this.$modal.msgInfo("新访客，请填写姓名");
        }
      });
    },

    // 2. 提交逻辑
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.loading = true;
          if (this.isOldVisitor && this.form.visitorId) {
            // A情况：老访客，直接登记记录
            this.doAddRecord(this.form.visitorId);
          } else {
            // B情况：新访客，先注册人，再登记记录
            this.doRegisterVisitor();
          }
        }
      });
    },

    // 注册新访客
    doRegisterVisitor() {
      addVisitor({
        name: this.form.visitorName,
        phone: this.form.visitorPhone
      }).then(response => {
        // 后端返回的 AjaxResult.data 应该是新创建的 visitor 对象
        const newId = response.data.visitorId;
        if (newId) {
          this.doAddRecord(newId);
        } else {
          this.$modal.msgError("注册失败：未获取到ID");
          this.loading = false;
        }
      }).catch(() => {
        this.loading = false;
      });
    },

    // 登记记录 (最后一步)
    doAddRecord(visitorId) {
      addRecord({
        visitorId: visitorId,
        hostName: this.form.hostName,
        reason: this.form.reason,
        status: "0", // 0=在场
        checkInTime: new Date()
      }).then(() => {
        this.$modal.msgSuccess("入场登记成功！");
        this.resetForm();
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },

    resetForm() {
      this.form = { visitorPhone: "", visitorName: "", hostName: "", reason: "", visitorId: null };
      this.isOldVisitor = false;
    }
  }
};
</script>