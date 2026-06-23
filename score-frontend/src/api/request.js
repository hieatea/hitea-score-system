import axios from 'axios'

const service = axios.create({
    baseURL: '/api',
    timeout: 10000
})

// 请求拦截器
service.interceptors.request.use(config => {
    return config
})

// 响应拦截器
service.interceptors.response.use(res => {
    return res.data
}, err => {
    alert('接口请求失败')
    return Promise.reject(err)
})

export default service