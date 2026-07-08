<template>
  <div class="container">
    <!-- 登录面板 -->
    <div v-if="!isLogin" class="login-box">
      <h2 class="title">学生管理系统</h2>
      <div class="form-item">
        <label>账号</label>
        <input v-model="username" placeholder="请输入账号" class="input"/>
      </div>
      <div class="form-item">
        <label>密码</label>
        <input v-model="password" type="password" placeholder="请输入密码" class="input"/>
      </div>
      <button @click="doLogin" class="btn login-btn">登录</button>
    </div>

    <!-- 主页面 -->
    <div v-else>
      <div class="header">
        <h2>学生管理系统</h2>
        <button @click="logout" class="btn logout-btn">退出登录</button>
      </div>

      <!-- 学生表单 + 校验提示 -->
      <div class="add-form">
        <h3>新增学生</h3>
        <div class="row">
          <div class="form-item">
            <label>姓名</label>
            <input v-model="stu.name" placeholder="请输入姓名" class="input"/>
            <span class="tip" v-if="tip.name">{{ tip.name }}</span>
          </div>
          <div class="form-item">
            <label>年龄</label>
            <input v-model.number="stu.age" placeholder="请输入数字年龄" class="input"/>
            <span class="tip" v-if="tip.age">{{ tip.age }}</span>
          </div>
          <div class="form-item">
            <label>专业</label>
            <input v-model="stu.major" placeholder="请输入专业" class="input"/>
            <span class="tip" v-if="tip.major">{{ tip.major }}</span>
          </div>
          <button @click="addStudent" class="btn add-btn">新增学生</button>
        </div>
      </div>

      <!-- 学生列表 -->
      <div class="list-box">
        <h3>学生列表</h3>
        <table class="table">
          <thead>
            <tr>
              <th>编号</th>
              <th>姓名</th>
              <th>年龄</th>
              <th>专业</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="s in studentList" :key="s.id">
              <td>{{ s.id }}</td>
              <td>{{ s.name }}</td>
              <td>{{ s.age }}</td>
              <td>{{ s.major }}</td>
              <td>
                <button @click="del(s.id)" class="btn del-btn">删除</button>
              </td>
            </tr>
            <tr v-if="studentList.length === 0">
              <td colspan="5" class="empty">暂无学生数据</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import request from './utils/request'

const isLogin = ref(false)
const username = ref('admin')
const password = ref('123456')
const studentList = ref([])
// 学生表单数据
const stu = reactive({ name: '', age: 0, major: '' })
// 表单校验提示文字
const tip = reactive({ name: '', age: '', major: '' })

// 登录
const doLogin = async () => {
  const res = await request.post('/user/login', {
    username: username.value,
    password: password.value
  })
  if (res.data.code === 200) {
    isLogin.value = true
    loadStudent()
  } else {
    alert(res.data.msg)
  }
}

// 退出登录
const logout = () => {
  isLogin.value = false
  // 清空表单与列表
  studentList.value = []
  stu.name = ''
  stu.age = 0
  stu.major = ''
}

// 加载全部学生
const loadStudent = async () => {
  const res = await request.get('/student/list')
  studentList.value = res.data.data
}

// 表单校验
const validate = () => {
  let flag = true
  // 清空提示
  tip.name = ''
  tip.age = ''
  tip.major = ''

  if (!stu.name.trim()) {
    tip.name = '姓名不能为空'
    flag = false
  }
  if (!stu.age || stu.age <= 0) {
    tip.age = '请输入合法年龄'
    flag = false
  }
  if (!stu.major.trim()) {
    tip.major = '专业不能为空'
    flag = false
  }
  return flag
}

// 新增学生（先校验再提交）
const addStudent = async () => {
  if (!validate()) return
  await request.post('/student/add', stu)
  loadStudent()
  // 清空输入框
  stu.name = ''
  stu.age = 0
  stu.major = ''
}

// 删除学生
const del = async (id) => {
  if (!confirm('确定删除这条学生数据？')) return
  await request.delete(`/student/${id}`)
  loadStudent()
}
</script>

<style scoped>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft Yahei", sans-serif;
}
.container {
  max-width: 1100px;
  margin: 30px auto;
  padding: 0 20px;
}
.login-box {
  width: 420px;
  margin: 100px auto;
  padding: 35px;
  border-radius: 12px;
  box-shadow: 0 2px 12px #eee;
}
.title {
  text-align: center;
  margin-bottom: 30px;
  color: #333;
}
.form-item {
  margin-bottom: 20px;
}
.form-item label {
  display: block;
  margin-bottom: 8px;
  color: #555;
}
.input {
  width: 100%;
  padding: 10px 14px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 15px;
}
.input:focus {
  outline: none;
  border-color: #409eff;
}
.tip {
  font-size: 13px;
  color: #f56c6c;
  margin-top: 4px;
  display: inline-block;
}
.btn {
  padding: 10px 18px;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 15px;
}
.login-btn {
  width: 100%;
  background: #409eff;
  color: #fff;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 25px;
  padding-bottom: 12px;
  border-bottom: 1px solid #eee;
}
.logout-btn {
  background: #f56c6c;
  color: #fff;
}

.add-form {
  padding: 20px;
  background: #f8f9fa;
  border-radius: 10px;
  margin-bottom: 30px;
}
.add-form h3 {
  margin-bottom: 18px;
  color: #333;
}
.row {
  display: flex;
  gap: 16px;
  align-items: end;
}
.add-btn {
  background: #67c23a;
  color: #fff;
}

/* 表格列表 */
.list-box h3 {
  margin-bottom: 15px;
  color: #333;
}
.table {
  width: 100%;
  border-collapse: collapse;
}
.table th,
.table td {
  border: 1px solid #eee;
  padding: 12px;
  text-align: center;
}
.table th {
  background: #f2f3f5;
}
.del-btn {
  background: #f56c6c;
  color: #fff;
  padding: 6px 12px;
}
.empty {
  color: #999;
  padding: 30px;
}
</style>