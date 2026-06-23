<template>
  <el-container style="height:100vh">
    <!-- 顶部全局头部 -->
    <el-header style="height:60px; background:#e8f3ff; display:flex; justify-content:space-between; align-items:center; padding:0 24px; border-bottom:1px solid #d0e2ff">
      <div style="font-size:20px; font-weight:bold; color:#1677ff;">hitea-score-system 成绩管理系统</div>
      <div style="display:flex; align-items:center; gap:16px">
        <span style="color:#333">欢迎，<span style="color:#ff9500; font-weight:bold">{{ userInfo.realName }}</span>
          <el-tag size="small" type="warning">
            {{ userInfo.role === 0 ? '管理员' : userInfo.role ===1 ? '教师' : '学生' }}
          </el-tag>
        </span>
      </div>
    </el-header>

    <el-container>
      <!-- 侧边栏：亮蓝色侧边，明亮清爽 -->
      <el-aside width="200px" style="background:#1677ff">
        <el-menu text-color="#f0f8ff" active-text-color="#ffd33d" background-color="#1677ff">
          <el-menu-item index="1" @click="tab='major'">专业管理</el-menu-item>
          <el-menu-item index="2" @click="tab='clazz'">班级管理</el-menu-item>
          <el-menu-item index="3" @click="tab='course'">课程管理</el-menu-item>
          <el-menu-item index="4" @click="tab='user'">账号管理</el-menu-item>
          <el-menu-item index="5" @click="logout">退出登录</el-menu-item>
        </el-menu>
      </el-aside>
     <el-main style="background:#fafafa">
       <!-- 专业管理 -->
       <div v-if="tab === 'major'">
         <h3 style="color:#222; font-weight:600; margin-bottom:16px">专业管理</h3>
         <el-button type="primary" style="background:#1677ff" @click="openDialog('major')">新增专业</el-button>
         <el-table :data="majorList" border style="margin-top:12px; background:#fff" stripe>
           <el-table-column prop="id" label="ID" align="center" width="80"></el-table-column>
           <el-table-column prop="majorName" label="专业名称" align="center">
             <template #default="scope">
               {{ scope.row.majorName || '暂无名称' }}
             </template>
           </el-table-column>
           <el-table-column label="操作" align="center" width="180">
             <template #default="scope">
               <el-button type="warning" size="small" @click="editMajor(scope.row)">编辑</el-button>
               <el-button type="danger" size="small" @click="delMajor(scope.row.id)">删除</el-button>
             </template>
           </el-table-column>
         </el-table>
       </div>

       <!-- 班级管理 -->
       <div v-if="tab === 'clazz'">
         <h3 style="color:#222; font-weight:600; margin-bottom:16px">班级管理</h3>
         <el-button type="primary" style="background:#1677ff" @click="openClazzDialog">新增班级</el-button>
         <el-table :data="clazzList" border style="margin-top:12px; background:#fff" stripe>
           <el-table-column prop="id" label="ID" align="center" width="80"></el-table-column>
           <el-table-column prop="majorId" label="所属专业ID" align="center"></el-table-column>
           <el-table-column prop="className" label="班级名称" align="center">
             <template #default="scope">
               {{ scope.row.className || '暂无名称' }}
             </template>
           </el-table-column>
           <el-table-column label="操作" align="center" width="180">
             <template #default="scope">
               <el-button type="warning" size="small" @click="editClazz(scope.row)">编辑</el-button>
               <el-button type="danger" size="small" @click="delClazz(scope.row.id)">删除</el-button>
             </template>
           </el-table-column>
         </el-table>
       </div>

       <!-- 课程管理 -->
       <div v-if="tab === 'course'">
         <h3 style="color:#222; font-weight:600; margin-bottom:16px">课程管理</h3>
         <el-button type="primary" style="background:#1677ff" @click="openCourseDialog">新增课程</el-button>
         <el-table :data="courseList" border style="margin-top:12px; background:#fff" stripe>
           <el-table-column prop="id" label="ID" align="center" width="80"></el-table-column>
           <el-table-column prop="courseName" label="课程名称" align="center">
             <template #default="scope">
               {{ scope.row.courseName || '暂无名称' }}
             </template>
           </el-table-column>
           <el-table-column prop="credit" label="学分" align="center"></el-table-column>
           <el-table-column label="操作" align="center" width="180">
             <template #default="scope">
               <el-button type="warning" size="small" @click="editCourse(scope.row)">编辑</el-button>
               <el-button type="danger" size="small" @click="delCourse(scope.row.id)">删除</el-button>
             </template>
           </el-table-column>
         </el-table>
       </div>

       <!-- 账号管理 -->
       <div v-if="tab === 'user'">
         <h3 style="color:#222; font-weight:600; margin-bottom:16px">账号管理</h3>
         <el-button type="primary" style="background:#1677ff" @click="openUserDialog">新增账号</el-button>
         <el-table :data="userList" border style="margin-top:12px; background:#fff" stripe>
           <el-table-column prop="id" label="ID" align="center" width="80"></el-table-column>
           <el-table-column prop="username" label="账号" align="center"></el-table-column>
           <el-table-column prop="realName" label="姓名" align="center"></el-table-column>
           <el-table-column prop="role" label="角色" align="center">
             <template #default="scope">
               {{ scope.row.role === 0 ? '管理员' : scope.row.role === 1 ? '教师' : '学生' }}
             </template>
           </el-table-column>
           <el-table-column label="操作" align="center" width="180">
             <template #default="scope">
               <el-button type="warning" size="small" @click="editUser(scope.row)">编辑</el-button>
               <el-button type="danger" size="small" @click="delUser(scope.row.id)">删除</el-button>
             </template>
           </el-table-column>
         </el-table>
       </div>
     </el-main>
    </el-container>

    <!-- 新增/编辑弹窗 -->
    <el-dialog v-model="dialogVisible" title="专业信息" header-style="background:#f0f7ff; color:#1677ff">
      <el-input v-model="editForm.majorName" placeholder="输入专业名称"></el-input>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" style="background:#1677ff" @click="saveMajor">确定</el-button>
      </template>
    </el-dialog>
  </el-container>
</template>

<script setup>
import { ref, getCurrentInstance, onMounted } from 'vue'
const { proxy } = getCurrentInstance()
const tab = ref('major')
const majorList = ref([])
const dialogVisible = ref(false)
const editForm = ref({ id: null, majorName: '' })
// 获取登录用户信息
const userInfo = ref(JSON.parse(localStorage.getItem('loginUser')))

// 加载专业列表
const loadMajor = async () => {
  const res = await proxy.$axios.get('/admin/major/list')
  majorList.value = res.data
  console.log("专业数据", res.data) // F12控制台打印数据，排查空白问题
}
onMounted(() => loadMajor())

// 弹窗
const openDialog = () => {
  editForm.value = { id: null, majorName: '' }
  dialogVisible.value = true
}
const editMajor = (row) => {
  editForm.value = { ...row }
  dialogVisible.value = true
}
// 保存
const saveMajor = async () => {
  if (editForm.value.id) {
    await proxy.$axios.put('/admin/major/update', editForm.value)
  } else {
    await proxy.$axios.post('/admin/major/add', editForm.value)
  }
  dialogVisible.value = false
  loadMajor()
}
// 删除
const delMajor = async (id) => {
  await proxy.$axios.delete(`/admin/major/del/${id}`)
  loadMajor()
}
// 退出登录
const logout = () => {
  localStorage.removeItem('loginUser')
  proxy.$router.push('/login')
}
</script>