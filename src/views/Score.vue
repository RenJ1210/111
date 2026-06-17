<template>
  <div>
    <!-- 搜索区：按学生、课程、班级筛选 -->
    <el-card style="margin-bottom:20px;">
      <el-form inline :model="searchForm">
        <el-form-item label="学生姓名">
          <el-input v-model="searchForm.studentName" placeholder="输入学生姓名"></el-input>
        </el-form-item>
        <el-form-item label="课程">
          <el-select v-model="searchForm.courseId" placeholder="全部课程" clearable>
            <el-option v-for="c in courseList" :key="c.id" :label="c.courseName" :value="c.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="班级">
          <el-select v-model="searchForm.clazzId" placeholder="全部班级" clearable>
            <el-option v-for="cl in clazzList" :key="cl.id" :label="cl.name" :value="cl.id" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="getTableData">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
          <el-button type="success" @click="openAddDialog">录入成绩</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 成绩表格 -->
    <el-card>
      <div style="overflow-x:auto;">
        <el-table :data="tableData" border stripe>
          <el-table-column label="ID" prop="id" width="70" align="center" />
          <el-table-column label="学生姓名" prop="studentName" align="center" />
          <el-table-column label="班级" prop="clazzName" align="center" />
          <el-table-column label="课程" prop="courseName" align="center" />
          <el-table-column label="分数" prop="score" width="80" align="center" />
          <el-table-column label="录入时间" prop="createTime" align="center" />
          <el-table-column label="操作" width="160" align="center">
            <template #default="scope">
              <el-button text type="primary" @click="openEditDialog(scope.row)">修改</el-button>
              <el-button text type="danger" @click="handleDelete(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div style="margin-top:16px;text-align:right;">
        <el-pagination
          v-model:current-page="pageNum"
          v-model:page-size="pageSize"
          :total="total"
          @change="getTableData"
          layout="total,sizes,prev,pager,next,jumper"
        />
      </div>
    </el-card>

    <!-- 新增/编辑成绩弹窗 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="580" destroy-on-close>
      <el-form ref="formRef" :model="form" label-width="100px">
        <el-form-item label="学生" prop="studentId" rules="[{required:true,message:'请选择学生'}]">
          <el-select v-model="form.studentId" placeholder="选择学生">
            <el-option v-for="s in studentList" :key="s.id" :label="s.name" :value="s.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="课程" prop="courseId" rules="[{required:true,message:'请选择课程'}]">
          <el-select v-model="form.courseId" placeholder="选择课程">
            <el-option v-for="c in courseList" :key="c.id" :label="c.courseName" :value="c.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="分数" prop="score" rules="[{required:true,message:'请输入分数'}]">
          <el-input v-model.number="form.score" placeholder="0~100"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="submitForm">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  getScorePage,
  addScore,
  updateScore,
  delScore,
  getAllCourse,
  getAllClazz,
  getAllStudent
} from '@/utils/request'

// 搜索条件
const searchForm = reactive({
  studentName: '',
  courseId: null,
  clazzId: null
})
// 分页
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const tableData = ref([])

// 下拉数据源
const courseList = ref([])
const clazzList = ref([])
const studentList = ref([])

// 弹窗
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
const form = reactive({
  id: null,
  studentId: '',
  courseId: '',
  score: ''
})

// 加载成绩分页列表
const getTableData = async () => {
  const res = await getScorePage({ ...searchForm, pageNum: pageNum.value, pageSize: pageSize.value })
  tableData.value = res.records
  total.value = res.total
}

// 加载下拉数据
const loadCourse = async () => { courseList.value = await getAllCourse() }
const loadClazz = async () => { clazzList.value = await getAllClazz() }
const loadStudent = async () => { studentList.value = await getAllStudent() }

// 重置搜索
const resetSearch = () => {
  searchForm.studentName = ''
  searchForm.courseId = null
  searchForm.clazzId = null
  pageNum.value = 1
  getTableData()
}

// 新增弹窗
const openAddDialog = () => {
  dialogTitle.value = '录入成绩'
  dialogVisible.value = true
  form.id = null
  form.studentId = ''
  form.courseId = ''
  form.score = ''
}

// 编辑弹窗回填
const openEditDialog = (row) => {
  dialogTitle.value = '修改成绩'
  dialogVisible.value = true
  form.id = row.id
  form.studentId = row.studentId
  form.courseId = row.courseId
  form.score = row.score
}

// 提交表单
const submitForm = async () => {
  await formRef.value.validate()
  if (form.id) {
    await updateScore(form)
    ElMessage.success('成绩修改成功')
  } else {
    await addScore(form)
    ElMessage.success('成绩录入成功')
  }
  dialogVisible.value = false
  getTableData()
}

// 删除成绩
const handleDelete = (row) => {
  ElMessageBox.confirm('确定删除这条成绩记录？', '提示', { type: 'warning' })
    .then(async () => {
      await delScore(row.id)
      ElMessage.success('删除成功')
      getTableData()
    })
}

onMounted(() => {
  getTableData()
  loadCourse()
  loadClazz()
  loadStudent()
})
</script>