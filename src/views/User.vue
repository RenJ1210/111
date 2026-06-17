<template>
  <div class="page-container">
    <el-card class="search-card">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="账号">
          <el-input v-model="searchForm.username" placeholder="输入账号搜索" clearable style="width:200px"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="getList">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
          <el-button type="success" @click="handleAdd">新增用户</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card class="table-card">
      <el-table :data="tableData" border stripe style="width:100%">
        <el-table-column prop="id" label="ID" width="70" align="center"/>
        <el-table-column prop="username" label="账号" align="center"/>
        <el-table-column prop="name" label="姓名" align="center"/>
        <el-table-column prop="gender" label="性别" align="center"/>
        <el-table-column prop="phone" label="手机号" align="center"/>
        <el-table-column prop="majorId" label="专业ID" align="center"/>
        <el-table-column prop="clazzId" label="班级ID" align="center"/>
        <el-table-column prop="role" label="角色" align="center"/>
        <el-table-column prop="createTime" label="创建时间" width="180" align="center"/>
        <el-table-column label="操作" width="180" align="center" fixed="right">
          <template #default="{row}">
            <el-button text type="primary" @click="handleEdit(row)">编辑</el-button>
            <el-button text type="danger" @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-box">
        <el-pagination
          v-model:current-page="pagination.current"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[5,10,20]"
          layout="total,sizes,prev,pager,next,jumper"
          @size-change="getList"
          @current-change="getList"
        />
      </div>
    </el-card>

    <!-- 弹窗 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600" destroy-on-close>
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="100px">
        <el-form-item label="账号" prop="username">
          <el-input v-model="formData.username" placeholder="请输入账号"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="formData.password" placeholder="请输入密码" show-password></el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="formData.name" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-select v-model="formData.gender" placeholder="选择性别" style="width:100%">
            <el-option label="男" value="男"/>
            <el-option label="女" value="女"/>
          </el-select>
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="formData.phone" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="所属专业ID" prop="majorId">
          <el-input v-model.number="formData.majorId" placeholder="专业ID"></el-input>
        </el-form-item>
        <el-form-item label="所属班级ID" prop="clazzId">
          <el-input v-model.number="formData.clazzId" placeholder="班级ID"></el-input>
        </el-form-item>
        <el-form-item label="角色" prop="role">
          <el-select v-model="formData.role" placeholder="选择角色" style="width:100%">
            <el-option label="管理员 admin" value="admin"/>
            <el-option label="普通用户 user" value="user"/>
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {ref,reactive,onMounted} from 'vue'
import request from '../utils/request'
import {ElMessage, ElMessageBox} from 'element-plus'

// 搜索
const searchForm = reactive({ username:'' })
// 分页
const pagination = reactive({ current:1, size:10, total:0 })
const tableData = ref([])

// 弹窗
const dialogVisible = ref(false)
const dialogTitle = ref('')
const isEdit = ref(false)
const formRef = ref(null)

// 表单（同步表全部字段）
const formData = reactive({
  id:null,
  username:'',
  password:'',
  name:'',
  gender:'',
  phone:'',
  majorId:null,
  clazzId:null,
  role:''
})
const formRules = {
  username: [{required:true,message:'请输入账号',trigger:'blur'}],
  password: [{required:true,message:'请输入密码',trigger:'blur'}],
  name: [{required:true,message:'请输入姓名',trigger:'blur'}],
  role: [{required:true,message:'请选择角色',trigger:'change'}]
}

// 加载列表
const getList = async ()=>{
  const res = await request.get('/api/user/page',{
    params:{
      current:pagination.current,
      size:pagination.size,
      username:searchForm.username
    }
  })
  tableData.value = res.data.records
  pagination.total = res.data.total
}

// 重置搜索
const resetSearch = ()=>{
  searchForm.username = ''
  pagination.current = 1
  getList()
}

// 新增
const handleAdd = ()=>{
  isEdit.value = false
  dialogTitle.value = '新增用户'
  Object.assign(formData,{
    id:null,username:'',password:'',name:'',gender:'',phone:'',majorId:null,clazzId:null,role:''
  })
  dialogVisible.value = true
}

// 编辑
const handleEdit = (row)=>{
  isEdit.value = true
  dialogTitle.value = '编辑用户'
  Object.assign(formData,row)
  dialogVisible.value = true
}

// 提交
const submitForm = async ()=>{
  await formRef.value.validate(async valid=>{
    if(!valid) return
    if(isEdit.value){
      await request.put('/api/user',formData)
      ElMessage.success('修改成功')
    }else{
      await request.post('/api/user',formData)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    getList()
  })
}

// 删除
const handleDelete = (id)=>{
  ElMessageBox.confirm('确定删除该用户？','提示',{type:'warning'})
  .then(async ()=>{
    await request.delete(`/api/user/${id}`)
    ElMessage.success('删除成功')
    getList()
  })
}

onMounted(()=>getList())
</script>

<style scoped>
.page-container{display:flex;flex-direction:column;gap:16px}
.search-card,.table-card{padding:16px}
.pagination-box{margin-top:16px;display:flex;justify-content:flex-end}
</style>