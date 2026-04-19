<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="博客标签" prop="blogTag">
        <el-input
          v-model="queryParams.blogTag"
          placeholder="请输入博客标签"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="博客标题" prop="blogTitle">
        <el-input
          v-model="queryParams.blogTitle"
          placeholder="请输入博客标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="博客发表时间" prop="blogDate">
        <el-date-picker clearable
          v-model="queryParams.blogDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择博客发表时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="博客浏览量" prop="blogViews">
        <el-input
          v-model="queryParams.blogViews"
          placeholder="请输入博客浏览量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="博客评论数" prop="blogCommentsNum">
        <el-input
          v-model="queryParams.blogCommentsNum"
          placeholder="请输入博客评论数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="作者id" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入作者id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="作者身份notoken,hrlogin,seekerlogin" prop="userRole">
        <el-input
          v-model="queryParams.userRole"
          placeholder="请输入作者身份notoken,hrlogin,seekerlogin"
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
          v-hasPermi="['system:details:add']"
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
          v-hasPermi="['system:details:edit']"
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
          v-hasPermi="['system:details:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:details:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="detailsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="博客id" align="center" prop="blogId" />
      <el-table-column label="博客标签" align="center" prop="blogTag" />
      <el-table-column label="博客标题" align="center" prop="blogTitle" />
      <el-table-column label="博客内容" align="center" prop="blogContent" />
      <el-table-column label="博客发表时间" align="center" prop="blogDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.blogDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="博客浏览量" align="center" prop="blogViews" />
      <el-table-column label="博客评论数" align="center" prop="blogCommentsNum" />
      <el-table-column label="作者id" align="center" prop="userId" />
      <el-table-column label="作者身份notoken,hrlogin,seekerlogin" align="center" prop="userRole" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:details:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:details:remove']"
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

    <!-- 添加或修改文章管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="博客标签" prop="blogTag">
          <el-input v-model="form.blogTag" placeholder="请输入博客标签" />
        </el-form-item>
        <el-form-item label="博客标题" prop="blogTitle">
          <el-input v-model="form.blogTitle" placeholder="请输入博客标题" />
        </el-form-item>
        <el-form-item label="博客内容">
          <editor v-model="form.blogContent" :min-height="192"/>
        </el-form-item>
        <el-form-item label="博客发表时间" prop="blogDate">
          <el-date-picker clearable
            v-model="form.blogDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择博客发表时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="博客浏览量" prop="blogViews">
          <el-input v-model="form.blogViews" placeholder="请输入博客浏览量" />
        </el-form-item>
        <el-form-item label="博客评论数" prop="blogCommentsNum">
          <el-input v-model="form.blogCommentsNum" placeholder="请输入博客评论数" />
        </el-form-item>
        <el-form-item label="作者id" prop="userId">
          <el-input v-model="form.userId" placeholder="请输入作者id" />
        </el-form-item>
        <el-form-item label="作者身份notoken,hrlogin,seekerlogin" prop="userRole">
          <el-input v-model="form.userRole" placeholder="请输入作者身份notoken,hrlogin,seekerlogin" />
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
import { listDetails, getDetails, delDetails, addDetails, updateDetails } from "@/api/system/details";

export default {
  name: "Details",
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
      // 文章管理表格数据
      detailsList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        blogTag: null,
        blogTitle: null,
        blogContent: null,
        blogDate: null,
        blogViews: null,
        blogCommentsNum: null,
        userId: null,
        userRole: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        blogTitle: [
          { required: true, message: "博客标题不能为空", trigger: "blur" }
        ],
        blogContent: [
          { required: true, message: "博客内容不能为空", trigger: "blur" }
        ],
        blogDate: [
          { required: true, message: "博客发表时间不能为空", trigger: "blur" }
        ],
        blogViews: [
          { required: true, message: "博客浏览量不能为空", trigger: "blur" }
        ],
        blogCommentsNum: [
          { required: true, message: "博客评论数不能为空", trigger: "blur" }
        ],
        userRole: [
          { required: true, message: "作者身份notoken,hrlogin,seekerlogin不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询文章管理列表 */
    getList() {
      this.loading = true;
      listDetails(this.queryParams).then(response => {
        this.detailsList = response.rows;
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
        blogId: null,
        blogTag: null,
        blogTitle: null,
        blogContent: null,
        blogDate: null,
        blogViews: null,
        blogCommentsNum: null,
        userId: null,
        userRole: null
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
      this.ids = selection.map(item => item.blogId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加文章管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const blogId = row.blogId || this.ids
      getDetails(blogId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改文章管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.blogId != null) {
            updateDetails(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDetails(this.form).then(response => {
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
      const blogIds = row.blogId || this.ids;
      this.$modal.confirm('是否确认删除文章管理编号为"' + blogIds + '"的数据项？').then(function() {
        return delDetails(blogIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/details/export', {
        ...this.queryParams
      }, `details_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
