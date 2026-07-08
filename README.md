技术栈：SpringBoot2 + MyBatis + Vue3 + Axios + MySQL



\## 项目介绍

基于前后端分离架构的简易学生信息管理平台，实现登录校验、学生新增、学生删除、列表查询功能，前端做表单非空校验、页面美化、退出登录；数据库适配utf8mb4，完整支持中文存储无乱码。



\## 功能模块

1\. 登录模块：账号admin，密码123456，账号密码错误拦截

2\. 学生管理：新增学生、删除学生、实时展示全部学生列表

3\. 前端优化：表单校验、退出登录、圆角卡片布局、操作二次确认

4\. 底层适配：数据库字符集统一utf8mb4，兼容中文、无SQL编码异常



\## 项目目录说明

\- student-server：后端SpringBoot接口服务

&#x20; - controller 控制层、mapper数据库映射、entity实体类、config跨域配置

\- vue3前端：Vue3页面项目

&#x20; - src/App.vue 主页面、src/utils/request.js 请求封装



\## 环境部署步骤

\### 1. 数据库准备

1\. 本地启动MySQL，新建 student\_manage 数据库

2\. 执行库、表字符集修改SQL，执行用户、学生表建表语句

3\. 插入登录账号数据 admin/123456



\### 2. 后端启动

1\. IDEA打开student-server，修改application.yml内MySQL账号密码

2\. 运行 StudentServerApplication，端口8080启动成功



\### 3. 前端启动

1\. 进入vue3前端文件夹，执行 npm install

2\. npm run dev 启动，访问 localhost:5173



\## 数据库关键SQL

```sql

\-- 修改字符集

ALTER DATABASE student\_manage CHARACTER SET utf8mb4 COLLATE utf8mb4\_unicode\_ci;

ALTER TABLE student CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4\_unicode\_ci;

ALTER TABLE sys\_user CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4\_unicode\_ci;

\-- 登录账号

INSERT INTO sys\_user(username,password) VALUES('admin','123456');
## 项目运行截图
### 1. 登录页面
![登录页面](./images/1登录.png)

### 2. 学生管理主页面（表单校验+学生列表）
![学生管理页面](./images/2学生管理.png)

### 3. MySQL数据库中文存储展示
![数据库截图](./images/3数据库.png)
