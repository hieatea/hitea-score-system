<template>
  <el-container style="height:100vh">
    <!-- 统一亮蓝色侧边栏，整套页面视觉统一 -->
    <el-aside width="200px" style="background:#1677ff">
      <el-menu text-color="#f0f8ff" active-text-color="#ffd33d" background-color="#1677ff">
        <el-menu-item index="1">成绩录入</el-menu-item>
        <el-menu-item index="2">我的授课成绩</el-menu-item>
        <el-menu-item index="3" @click="logout">退出登录</el-menu-item>
      </el-menu>
    </el-aside>
    <el-main style="background:#fafafa">
      <h3 style="color:#222; font-weight:600; margin-bottom:12px">教师成绩管理</h3>
      <p style="color:#555">可根据班级查询学生，录入/修改单科成绩</p>
    </el-main>
  </el-container>
</template>
<script setup>
import { getCurrentInstance } from 'vue'
const { proxy } = getCurrentInstance()
const logout = () => {
  localStorage.removeItem('loginUser')
  proxy.$router.push('/login')
}
</script>