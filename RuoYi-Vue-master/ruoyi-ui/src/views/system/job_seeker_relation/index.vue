<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="职位ID" prop="jobId">
        <el-input
          v-model="queryParams.jobId"
          placeholder="请输入职位ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="hr的ID" prop="hrId">
        <el-input
          v-model="queryParams.hrId"
          placeholder="请输入hr的ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="求职者ID" prop="seekerId">
        <el-input
          v-model="queryParams.seekerId"
          placeholder="请输入求职者ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="简历投递结果" prop="cvResult">
        <el-select v-model="queryParams.cvResult" placeholder="请选择简历投递结果" clearable>
          <el-option
            v-for="dict in dict.type.resume_opstatus"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
          v-hasPermi="['system:job_seeker_relation:add']"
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
          v-hasPermi="['system:job_seeker_relation:edit']"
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
          v-hasPermi="['system:job_seeker_relation:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:job_seeker_relation:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="job_seeker_relationList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="投递对应关系ID" align="center" prop="relationId" />
      <el-table-column label="职位ID" align="center" prop="jobId" />
      <el-table-column label="hr的ID" align="center" prop="hrId" />
      <el-table-column label="求职者ID" align="center" prop="seekerId" />
      <el-table-column label="简历投递结果" align="center" prop="cvResult">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.resume_opstatus" :value="scope.row.cvResult"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:job_seeker_relation:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:job_seeker_relation:remove']"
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

    <!-- 添加或修改简历投递状态管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="职位ID" prop="jobId">
          <el-input v-model="form.jobId" placeholder="请输入职位ID" />
        </el-form-item>
        <el-form-item label="hr的ID" prop="hrId">
          <el-input v-model="form.hrId" placeholder="请输入hr的ID" />
        </el-form-item>
        <el-form-item label="求职者ID" prop="seekerId">
          <el-input v-model="form.seekerId" placeholder="请输入求职者ID" />
        </el-form-item>
        <el-form-item label="简历投递结果" prop="cvResult">
          <el-radio-group v-model="form.cvResult">
            <el-radio
              v-for="dict in dict.type.resume_opstatus"
              :key="dict.value"
              :label="dict.value"
            >{{dict.label}}</el-radio>
          </el-radio-group>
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
import { listJob_seeker_relation, getJob_seeker_relation, delJob_seeker_relation, addJob_seeker_relation, updateJob_seeker_relation } from "@/api/system/job_seeker_relation";

export default {
  name: "Job_seeker_relation",
  dicts: ['resume_opstatus'],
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
      // 简历投递状态管理表格数据
      job_seeker_relationList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        jobId: null,
        hrId: null,
        seekerId: null,
        cvResult: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        jobId: [
          { required: true, message: "职位ID不能为空", trigger: "blur" }
        ],
        hrId: [
          { required: true, message: "hr的ID不能为空", trigger: "blur" }
        ],
        seekerId: [
          { required: true, message: "求职者ID不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询简历投递状态管理列表 */
    getList() {
      this.loading = true;
      listJob_seeker_relation(this.queryParams).then(response => {
        this.job_seeker_relationList = response.rows;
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
        relationId: null,
        jobId: null,
        hrId: null,
        seekerId: null,
        cvResult: null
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
      this.ids = selection.map(item => item.relationId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加简历投递状态管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const relationId = row.relationId || this.ids
      getJob_seeker_relation(relationId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改简历投递状态管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.relationId != null) {
            updateJob_seeker_relation(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addJob_seeker_relation(this.form).then(response => {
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
      const relationIds = row.relationId || this.ids;
      this.$modal.confirm('是否确认删除简历投递状态管理编号为"' + relationIds + '"的数据项？').then(function() {
        return delJob_seeker_relation(relationIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/job_seeker_relation/export', {
        ...this.queryParams
      }, `job_seeker_relation_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
