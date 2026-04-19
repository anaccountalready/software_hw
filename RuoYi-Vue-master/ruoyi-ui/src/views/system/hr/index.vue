<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="电话号码" prop="hrTel">
        <el-input
          v-model="queryParams.hrTel"
          placeholder="请输入电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="密码" prop="hrPwd">
        <el-input
          v-model="queryParams.hrPwd"
          placeholder="请输入搜索的密码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="姓名" prop="hrName">
        <el-input
          v-model="queryParams.hrName"
          placeholder="请输入搜索的姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所属公司" prop="companyId">
        <el-input
          v-model="queryParams.companyId"
          placeholder="请输入搜索的所属公司"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="担任的职务" prop="hrPos">
        <el-input
          v-model="queryParams.hrPos"
          placeholder="请输入搜索的担任的职务"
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
          v-hasPermi="['system:hr:add']"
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
          v-hasPermi="['system:hr:edit']"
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
          v-hasPermi="['system:hr:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:hr:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="hrList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="hrId" />
      <el-table-column label="电话号码" align="center" prop="hrTel" />
      <el-table-column label="密码" align="center" prop="hrPwd" />
      <el-table-column label="姓名" align="center" prop="hrName" />
      <el-table-column label="所属公司" align="center" prop="companyId" />
      <el-table-column label="担任的职务" align="center" prop="hrPos" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:hr:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:hr:remove']"
          >删除</el-button>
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

    <!-- 添加或修改HR信息管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="电话号码" prop="hrTel">
          <el-input v-model="form.hrTel" placeholder="请输入电话号码" />
        </el-form-item>
        <el-form-item label="密码" prop="hrPwd">
          <el-input v-model="form.hrPwd" placeholder="请输入密码" />
        </el-form-item>
        <el-form-item label="姓名" prop="hrName">
          <el-input v-model="form.hrName" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="所属公司" prop="companyId">
          <el-input v-model="form.companyId" placeholder="请输入所属公司" />
        </el-form-item>
        <el-form-item label="担任的职务" prop="hrPos">
          <el-input v-model="form.hrPos" placeholder="请输入担任的职务" />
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
import { listHr, getHr, delHr, addHr, updateHr } from "@/api/system/hr";

export default {
  name: "Hr",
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
      // HR信息管理表格数据
      hrList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        hrTel: null,
        hrPwd: null,
        hrName: null,
        companyId: null,
        hrPos: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        hrTel: [
          { required: true, message: "电话号码不能为空", trigger: "blur" }
        ],
        hrPwd: [
          { required: true, message: "密码不能为空", trigger: "blur" }
        ],
        hrName: [
          { required: true, message: "姓名不能为空", trigger: "blur" }
        ],
        companyId: [
          { required: true, message: "所属公司不能为空", trigger: "blur" }
        ],
        hrPos: [
          { required: true, message: "担任的职务不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询HR信息管理列表 */
    getList() {
      this.loading = true;
      listHr(this.queryParams).then(response => {
        this.hrList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        hrId: null,
        hrTel: null,
        hrPwd: null,
        hrName: null,
        companyId: null,
        hrPos: null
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
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.hrId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加HR信息管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const hrId = row.hrId || this.ids
      getHr(hrId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改HR信息管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.hrId != null) {
            updateHr(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addHr(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const hrIds = row.hrId || this.ids;
      this.$modal.confirm('是否确认删除HR信息管理编号为"' + hrIds + '"的数据项？').then(function() {
        return delHr(hrIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/hr/export', {
        ...this.queryParams
      }, `hr_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
