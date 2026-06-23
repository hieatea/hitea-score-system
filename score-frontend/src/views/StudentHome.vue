<template>
  <el-container style="height:100vh">
    <!-- 顶部全局头部 -->
    <el-header style="height:60px; background:#e8f3ff; display:flex; justify-content:space-between; align-items:center; padding:0 24px; border-bottom:1px solid #d0e2ff">
      <div style="font-size:20px; font-weight:bold; color:#1677ff;">hitea-score-system 成绩管理系统</div>
      <div style="display:flex; align-items:center; gap:16px">
        <span style="color:#333">欢迎，<span style="color:#ff9500; font-weight:bold">{{ userInfo.realName }}</span>
          <el-tag size="small" type="success">学生</el-tag>
        </span>
      </div>
    </el-header>

    <el-container>
      <!-- 侧边统一亮蓝色 -->
      <el-aside width="200px" style="background:#1677ff">
        <el-menu text-color="#f0f8ff" active-text-color="#ffd33d" background-color="#1677ff">
          <el-menu-item index="1">我的成绩单</el-menu-item>
          <el-menu-item index="2" @click="logout">退出登录</el-menu-item>
        </el-menu>
      </el-aside>
      <el-main style="background:#fafafa">
        <h3 style="color:#222; font-weight:600; margin-bottom:16px">个人成绩单</h3>
        <el-table :data="scoreList" border stripe style="background:#fff">
          <el-table-column prop="courseId" label="课程ID" align="center"></el-table-column>
          <el-table-column prop="score" label="分数" align="center"></el-table-column>
        </el-table>
      </el-main>
    </el-container>
  </el-container>
</template>
<script setup>
import { ref, getCurrentInstance, onMounted } from 'vue'
const { proxy } = getCurrentInstance()
const scoreList = ref([])
const userInfo = ref(JSON.parse(localStorage.getItem('loginUser')))

const loadScore = async () => {
  const res = await proxy.$axios.get(`/student/score/${userInfo.id}`)
  scoreList.value = res.data
}
onMounted(() => loadScore())

const logout = () => {
  localStorage.removeItem('loginUser')
  proxy.$router.push('/login')
}
</script>