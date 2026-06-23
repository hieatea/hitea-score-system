\# 大学成绩管理系统

开发技术：SpringBoot4 + Vue3 + MySQL8 + Docker



\## 开发环境

\- JDK：21

\- Maven：3.9.16

\- Node：v24.16.0

\- MySQL：8.0.36

\- Docker：29.5.3

\- Git：2.54.0



\## 项目结构

\- score-backend：SpringBoot后端接口服务

\- score-frontend：Vite+Vue3前端页面

\- docker-compose.yml：容器一键部署配置



\## 角色说明

1\. 管理员：管理专业、班级、课程、账号

2\. 教师：录入、修改学生成绩

3\. 学生：查询个人成绩



\## 本地运行步骤

1\. 执行SQL脚本初始化数据库与测试数据

2\. 启动后端SpringBoot服务

3\. 启动Vue前端

4\. 浏览器访问前端页面登录



\## Docker部署运行

```bash

docker compose up -d


