<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="HRID" prop="hrId">
        <el-input
          v-model="queryParams.hrId"
          placeholder="请输入HRID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="职位名称" prop="jobName">
        <el-input
          v-model="queryParams.jobName"
          placeholder="请输入职位名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="职位类别" prop="jobKind">
        <el-input
          v-model="queryParams.jobKind"
          placeholder="请输入职位类别"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工作地址" prop="jobWorkaddr">
        <el-input
          v-model="queryParams.jobWorkaddr"
          placeholder="请输入工作地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="薪资范围" prop="jobSalrange">
        <el-input
          v-model="queryParams.jobSalrange"
          placeholder="请输入薪资范围"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工作经验" prop="jobWorkexp">
        <el-input
          v-model="queryParams.jobWorkexp"
          placeholder="请输入工作经验"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="学历要求" prop="jobEdureq">
        <el-input
          v-model="queryParams.jobEdureq"
          placeholder="请输入学历要求"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="职场描述" prop="jobDesc">
        <el-input
          v-model="queryParams.jobDesc"
          placeholder="请输入职场描述"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="职位发布状态" prop="jobPoststat">
        <el-input
          v-model="queryParams.jobPoststat"
          placeholder="请输入职位发布状态"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="职位招聘状态" prop="jobRecruitstat">
        <el-input
          v-model="queryParams.jobRecruitstat"
          placeholder="请输入职位招聘状态"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="职位信息更新时间" prop="jobInfoupdatetime">
        <el-input
          v-model="queryParams.jobInfoupdatetime"
          placeholder="请输入职位信息更新时间"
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
          v-hasPermi="['system:job:add']"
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
          v-hasPermi="['system:job:edit']"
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
          v-hasPermi="['system:job:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:job:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="jobList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="职位ID" align="center" prop="jobId" />
      <el-table-column label="HRID" align="center" prop="hrId" />
      <el-table-column label="职位名称" align="center" prop="jobName" />
      <el-table-column label="职位类别" align="center" prop="jobKind" />
      <el-table-column label="工作地址" align="center" prop="jobWorkaddr" />
      <el-table-column label="薪资范围" align="center" prop="jobSalrange" />
      <el-table-column label="工作经验" align="center" prop="jobWorkexp" />
      <el-table-column label="学历要求" align="center" prop="jobEdureq" />
      <el-table-column label="职场描述" align="center" prop="jobDesc" />
      <el-table-column label="职位发布状态" align="center" prop="jobPoststat" />
      <el-table-column label="职位招聘状态" align="center" prop="jobRecruitstat" />
      <el-table-column label="职位信息更新时间" align="center" prop="jobInfoupdatetime" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:job:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:job:remove']"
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

    <!-- 添加或修改职位信息管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="HRID" prop="hrId">
          <el-input v-model="form.hrId" placeholder="请输入HRID" />
        </el-form-item>
        <el-form-item label="职位名称" prop="jobName">
          <el-input v-model="form.jobName" placeholder="请输入职位名称" />
        </el-form-item>
        <el-form-item label="职位类别" prop="jobKind">
          <el-input v-model="form.jobKind" placeholder="请输入职位类别" />
        </el-form-item>
        <el-form-item label="工作地址" prop="jobWorkaddr">
          <el-input v-model="form.jobWorkaddr" placeholder="请输入工作地址" />
        </el-form-item>
        <el-form-item label="薪资范围" prop="jobSalrange">
          <el-input v-model="form.jobSalrange" placeholder="请输入薪资范围" />
        </el-form-item>
        <el-form-item label="工作经验" prop="jobWorkexp">
          <el-input v-model="form.jobWorkexp" placeholder="请输入工作经验" />
        </el-form-item>
        <el-form-item label="学历要求" prop="jobEdureq">
          <el-input v-model="form.jobEdureq" placeholder="请输入学历要求" />
        </el-form-item>
        <el-form-item label="职场描述" prop="jobDesc">
          <el-input v-model="form.jobDesc" placeholder="请输入职场描述" />
        </el-form-item>
        <el-form-item label="职位发布状态" prop="jobPoststat">
          <el-input v-model="form.jobPoststat" placeholder="请输入职位发布状态" />
        </el-form-item>
        <el-form-item label="职位招聘状态" prop="jobRecruitstat">
          <el-input v-model="form.jobRecruitstat" placeholder="请输入职位招聘状态" />
        </el-form-item>
        <el-form-item label="职位信息更新时间" prop="jobInfoupdatetime">
          <el-input v-model="form.jobInfoupdatetime" placeholder="请输入职位信息更新时间" />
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
import { listJob, getJob, delJob, addJob, updateJob } from "@/api/system/job";

export default {
  name: "Job",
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
      // 职位信息管理表格数据
      jobList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        hrId: null,
        jobName: null,
        jobKind: null,
        jobWorkaddr: null,
        jobSalrange: null,
        jobWorkexp: null,
        jobEdureq: null,
        jobDesc: null,
        jobPoststat: null,
        jobRecruitstat: null,
        jobInfoupdatetime: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询职位信息管理列表 */
    getList() {
      this.loading = true;
      listJob(this.queryParams).then(response => {
        this.jobList = response.rows;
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
        jobId: null,
        hrId: null,
        jobName: null,
        jobKind: null,
        jobWorkaddr: null,
        jobSalrange: null,
        jobWorkexp: null,
        jobEdureq: null,
        jobDesc: null,
        jobPoststat: null,
        jobRecruitstat: null,
        jobInfoupdatetime: null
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
      this.ids = selection.map(item => item.jobId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加职位信息管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const jobId = row.jobId || this.ids
      getJob(jobId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改职位信息管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.jobId != null) {
            updateJob(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addJob(this.form).then(response => {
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
      const jobIds = row.jobId || this.ids;
      this.$modal.confirm('是否确认删除职位信息管理编号为"' + jobIds + '"的数据项？').then(function() {
        return delJob(jobIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/job/export', {
        ...this.queryParams
      }, `job_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
