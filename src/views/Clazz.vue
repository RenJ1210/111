<template>
  <div class="page-container">
    <el-card class="search-card">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="班级名称">
          <el-input v-model="searchForm.clazzName" placeholder="请输入班级名称" clearable style="width: 200px"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="getList">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
          <el-button type="success" @click="handleAdd">新增班级</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card class="table-card">
      <el-table :data="tableData" border stripe style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" align="center"></el-table-column>
        <el-table-column prop="clazzName" label="班级名称" align="center"></el-table-column>
        <el-table-column prop="clazzCode" label="班级编号" align="center"></el-table-column>
        <el-table-column prop="majorId" label="所属专业ID" align="center"></el-table-column>
        <!-- 年级列 -->
        <el-table-column prop="grade" label="年级" align="center"></el-table-column>
        <el-table-column prop="createTime" label="创建时间" align="center" width="180"></el-table-column>
        <el-table-column label="操作" align="center" width="180" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" text @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" text @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-box">
        <el-pagination
          v-model:current-page="pagination.current"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[5, 10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="getList"
          @current-change="getList"
        />
      </div>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px" destroy-on-close>
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="100px">
        <el-form-item label="班级名称" prop="clazzName">
          <el-input v-model="formData.clazzName" placeholder="请输入班级名称"></el-input>
        </el-form-item>
        <el-form-item label="班级编号" prop="clazzCode">
          <el-input v-model="formData.clazzCode" placeholder="请输入班级编号"></el-input>
        </el-form-item>
        <el-form-item label="所属专业ID" prop="majorId">
          <el-input v-model="formData.majorId" type="number" placeholder="请输入专业ID"></el-input>
        </el-form-item>
        <!-- 年级输入框 -->
        <el-form-item label="年级" prop="grade">
          <el-input v-model="formData.grade" placeholder="请输入年级"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import request from '../utils/request'
import { ElMessage, ElMessageBox } from 'element-plus'

const searchForm = reactive({
  clazzName: ''
})

const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

const tableData = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref(null)

// 新增grade字段
const formData = reactive({
  id: null,
  clazzName: '',
  clazzCode: '',
  majorId: null,
  grade: ''
})

// 新增grade校验
const formRules = {
  clazzName: [{ required: true, message: '请输入班级名称', trigger: 'blur' }],
  clazzCode: [{ required: true, message: '请输入班级编号', trigger: 'blur' }],
  grade: [{ required: true, message: '请输入年级', trigger: 'blur' }]
}

const getList = async () => {
  try {
    const res = await request.get('/api/clazz/page', {
      params: {
        current: pagination.current,
        size: pagination.size,
        clazzName: searchForm.clazzName
      }
    })
    tableData.value = res.data.records
    pagination.total = res.data.total
  } catch (e) {
    console.error(e)
  }
}

const resetSearch = () => {
  searchForm.clazzName = ''
  pagination.current = 1
  getList()
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增班级'
  Object.assign(formData, { id: null, clazzName: '', clazzCode: '', majorId: null, grade: '' })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  dialogTitle.value = '编辑班级'
  Object.assign(formData, row)
  dialogVisible.value = true
}

const submitForm = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (!valid) return
    try {
      if (isEdit.value) {
        await request.put('/api/clazz', formData)
        ElMessage.success('修改成功')
      } else {
        await request.post('/api/clazz', formData)
        ElMessage.success('新增成功')
      }
      dialogVisible.value = false
      getList()
    } catch (e) {
      console.error(e)
    }
  })
}

const handleDelete = (id) => {
  ElMessageBox.confirm('确定要删除该班级吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await request.delete(`/api/clazz/${id}`)
      ElMessage.success('删除成功')
      getList()
    } catch (e) {
      console.error(e)
    }
  }).catch(() => {})
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.page-container {
  display: flex;
  flex-direction: column;
  gap: 16px;
}
.search-card, .table-card {
  padding: 16px;
}
.pagination-box {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}
</style>