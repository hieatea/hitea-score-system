<template>
  <div class="login-box">
    <el-card style="width: 400px;margin: 150px auto;padding:30px">
      <h2 style="text-align:center;margin-bottom:20px">大学成绩管理系统</h2>
      <el-form ref="formRef" :model="form">
        <el-form-item label="账号">
          <el-input v-model="form.username"></el-input>
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" show-password></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="login" style="width:100%">登录</el-button>
        </el-form-item>
      </el-form>
      <div style="margin-top:10px;color:#999;font-size:13px">
        测试账号：admin1/tea01/stu001 密码统一 123456
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, getCurrentInstance } from 'vue'
const { proxy } = getCurrentInstance()
const form = ref({
  username: '',
  password: ''
})

const login = async () => {
  try {
    const res = await proxy.$axios({
      url: "/login",
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      data: form.value
    })
    if (res.code === 200) {
      localStorage.setItem('loginUser', JSON.stringify(res.data))
      if (res.data.role === 0) {
        proxy.$router.push("/admin")
      } else if (res.data.role === 1) {
        proxy.$router.push("/teacher")
      } else {
        proxy.$router.push("/student")
      }
    } else {
      alert(res.msg)
    }
  } catch (error) {
    console.log("请求错误详情：", error)
    alert("接口请求失败，请按F12打开控制台查看Network报错")
  }
}
</script>