<template>
  <div>
    <!-- 搜索区 -->
    <el-card style="margin-bottom:20px;">
      <el-form inline :model="searchForm">
        <el-form-item label="课程名称">
          <el-input v-model="searchForm.name" placeholder="请输入课程名"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="getTableData">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
          <el-button type="success" @click="openAddDialog">新增课程</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 表格分页 -->
    <el-card>
      <div style="overflow-x:auto;">
        <el-table :data="tableData" border stripe>
          <el-table-column label="ID" prop="id" width="70" align="center" />
          <el-table-column label="课程名称" prop="courseName" align="center" />
          <el-table-column label="学分" prop="credit" width="80" align="center" />
          <el-table-column label="课时" prop="hour" width="80" align="center" />
          <el-table-column label="授课教师" prop="teacherName" align="center" />
          <el-table-column label="授课班级" prop="clazzName" align="center" />
          <el-table-column label="操作" width="180" align="center">
            <template #default="scope">
              <el-button text type="primary" @click="openEditDialog(scope.row)">编辑</el-button>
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

    <!-- 新增/编辑弹窗 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="620" destroy-on-close>
      <el-form ref="formRef" :model="form" label-width="100px">
        <el-form-item label="课程名称" prop="courseName" rules="[{required:true,message:'请填写课程名称'}]">
          <el-input v-model="form.courseName"></el-input>
        </el-form-item>
        <el-form-item label="学分" prop="credit" rules="[{required:true,message:'请填写学分'}]">
          <el-input v-model.number="form.credit"></el-input>
        </el-form-item>
        <el-form-item label="课时" prop="hour" rules="[{required:true,message:'请填写课时'}]">
          <el-input v-model.number="form.hour"></el-input>
        </el-form-item>
        <el-form-item label="授课教师" prop="teacherId" rules="[{required:true,message:'请选择教师'}]">
          <el-select v-model="form.teacherId" placeholder="选择教师">
            <el-option v-for="t in teacherList" :key="t.id" :label="t.name" :value="t.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="授课班级" prop="clazzId" rules="[{required:true,message:'请选择班级'}]">
          <el-select v-model="form.clazzId" placeholder="选择班级">
            <el-option v-for="c in clazzList" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
// 改用相对路径，去掉@
import {
  getCoursePage,
  addCourse,
  updateCourse,
  delCourse,
  getAllTeacher,
  getAllClazz
} from '../utils/request'

// 搜索条件
const searchForm = reactive({ courseName: '' })
// 分页参数
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
// 表格数据
const tableData = ref([])
// 下拉数据源
const teacherList = ref([])
const clazzList = ref([])

// 弹窗控制
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
// 表单绑定数据
const form = reactive({
  id: null,
  courseName: '',
  credit: '',
  hour: '',
  teacherId: '',
  clazzId: ''
})

// 加载课程分页列表
const getTableData = async () => {
  const res = await getCoursePage({ ...searchForm, pageNum: pageNum.value, pageSize: pageSize.value })
  tableData.value = res.records
  total.value = res.total
}

// 加载教师下拉全部数据
const loadTeacher = async () => {
  teacherList.value = await getAllTeacher()
}
// 加载班级下拉全部数据
const loadClazz = async () => {
  clazzList.value = await getAllClazz()
}

// 重置搜索
const resetSearch = () => {
  searchForm.courseName = ''
  pageNum.value = 1
  getTableData()
}

// 打开新增弹窗
const openAddDialog = () => {
  dialogTitle.value = '新增课程'
  dialogVisible.value = true
  form.id = null
  form.courseName = ''
  form.credit = ''
  form.hour = ''
  form.teacherId = ''
  form.clazzId = ''
}

// 打开编辑弹窗，回填数据
const openEditDialog = (row) => {
  dialogTitle.value = '编辑课程'
  dialogVisible.value = true
  form.id = row.id
  form.courseName = row.courseName
  form.credit = row.credit
  form.hour = row.hour
  form.teacherId = row.teacherId
  form.clazzId = row.clazzId
}

// 提交新增/编辑表单
const submitForm = async () => {
  await formRef.value.validate()
  if (form.id) {
    await updateCourse(form)
    ElMessage.success('课程修改成功')
  } else {
    await addCourse(form)
    ElMessage.success('课程新增成功')
  }
  dialogVisible.value = false
  getTableData()
}

// 删除课程
const handleDelete = (row) => {
  ElMessageBox.confirm('确认删除该课程？删除后相关成绩数据会受影响', '警告', { type: 'warning' })
    .then(async () => {
      await delCourse(row.id)
      ElMessage.success('删除成功')
      getTableData()
    })
}

// 页面加载自动执行
onMounted(() => {
  getTableData()
  loadTeacher()
  loadClazz()
})
</script>