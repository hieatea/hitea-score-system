import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import AdminHome from '../views/AdminHome.vue'
import TeacherHome from '../views/TeacherHome.vue'
import StudentHome from '../views/StudentHome.vue'

const routes = [
    {
        path: '/',
        redirect: '/login'
    },
    {
        path: '/login',
        component: Login
    },
    {
        path: '/admin',
        component: AdminHome,
        meta: { role: 0 }
    },
    {
        path: '/teacher',
        component: TeacherHome,
        meta: { role: 1 }
    },
    {
        path: '/student',
        component: StudentHome,
        meta: { role: 2 }
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

// 路由守卫：未登录拦截
router.beforeEach((to, from, next) => {
    const user = localStorage.getItem('loginUser')
    if (to.path !== '/login') {
        if (!user) {
            next('/login')
        } else {
            const userInfo = JSON.parse(user)
            // 校验角色匹配页面
            if (to.meta.role !== userInfo.role) {
                alert('无权限访问该页面')
                next('/login')
            } else {
                next()
            }
        }
    } else {
        next()
    }
})

export default router