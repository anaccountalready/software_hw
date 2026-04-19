<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="seeker的id" prop="seekerId">
        <el-input
          v-model="queryParams.seekerId"
          placeholder="请输入seeker的id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="上传的简历在upfile表中的id" prop="pdfId">
        <el-input
          v-model="queryParams.pdfId"
          placeholder="请输入上传的简历在upfile表中的id"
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
          v-hasPermi="['system:seeker_pdf:add']"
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
          v-hasPermi="['system:seeker_pdf:edit']"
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
          v-hasPermi="['system:seeker_pdf:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:seeker_pdf:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="seeker_pdfList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="seeker的id" align="center" prop="seekerId" />
      <el-table-column label="上传的简历在upfile表中的id" align="center" prop="pdfId" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:seeker_pdf:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:seeker_pdf:remove']"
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

    <!-- 添加或修改求职者pdf简历信息管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="上传的简历在upfile表中的id" prop="pdfId">
          <el-input v-model="form.pdfId" placeholder="请输入上传的简历在upfile表中的id" />
        </el-form-item>
        <el-form-item label="上传简历的seekerid" prop="seekerId">
         <el-input v-model="form.seekerId" placeholder="请输入上传简历的seekerid" />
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
import { listSeeker_pdf, getSeeker_pdf, delSeeker_pdf, addSeeker_pdf, updateSeeker_pdf } from "@/api/system/seeker_pdf";

export default {
  name: "Seeker_pdf",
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
      // 求职者pdf简历信息管理表格数据
      seeker_pdfList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      //判断是增加还是修改
      isAdd: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        seekerId: null,
        pdfId: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        seekerId: [
          { required: true, message: "seeker的id不能为空", trigger: "blur" }
        ],
        pdfId: [
          { required: true, message: "上传的简历在upfile表中的id不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询求职者pdf简历信息管理列表 */
    getList() {
      this.loading = true;
      listSeeker_pdf(this.queryParams).then(response => {
        this.seeker_pdfList = response.rows;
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
        seekerId: null,
        pdfId: null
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
      this.ids = selection.map(item => item.seekerId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.isAdd = true; // 设置为新增操作
      this.title = "添加求职者pdf简历信息管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
    this.isAdd = false; // 设置为更新操作
      this.reset();
      const seekerId = row.seekerId || this.ids
      getSeeker_pdf(seekerId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改求职者pdf简历信息管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (!this.isAdd) {
            updateSeeker_pdf(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSeeker_pdf(this.form).then(response => {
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
      const seekerIds = row.seekerId || this.ids;
      this.$modal.confirm('是否确认删除求职者pdf简历信息管理编号为"' + seekerIds + '"的数据项？').then(function() {
        return delSeeker_pdf(seekerIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/seeker_pdf/export', {
        ...this.queryParams
      }, `seeker_pdf_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
