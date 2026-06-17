import axios from 'axios'
import { ElMessage } from 'element-plus'

// 课程管理接口
export const getCoursePage = (params) => request({ url: '/course/page', method: 'get', params })
export const addCourse = (data) => request({ url: '/course/add', method: 'post', data })
export const updateCourse = (data) => request({ url: '/course/update', method: 'put', data })
export const delCourse = (id) => request({ url: `/course/${id}`, method: 'delete' })
export const getAllTeacher = () => request({ url: '/teacher/all', method: 'get' })
export const getAllClazz = () => request({ url: '/clazz/all', method: 'get' })

// 成绩管理接口
export const getScorePage = (params) => request({ url: '/score/page', method: 'get', params })
export const addScore = (data) => request({ url: '/score/add', method: 'post', data })
export const updateScore = (data) => request({ url: '/score/update', method: 'put', data })
export const delScore = (id) => request({ url: `/score/${id}`, method: 'delete' })
export const getAllCourse = () => request({ url: '/course/all', method: 'get' })
export const getAllStudent = () => request({ url: '/student/all', method: 'get' })

const request = axios.create({
  baseURL: 'http://localhost:8080/api', // 此处新增/api前缀，全局生效
  timeout: 10000
})

// 请求拦截器
request.interceptors.request.use(config => {
  return config
}, error => {
  return Promise.reject(error)
})

// 响应拦截器
request.interceptors.response.use(response => {
  const res = response.data
  if (res.code !== 200) {
    ElMessage.error(res.msg || '请求失败')
    return Promise.reject(new Error(res.msg || '请求失败'))
  }
  return res
}, error => {
  ElMessage.error(error.message || '网络异常')
  return Promise.reject(error)
})

export default request