# 企业进销存管理系统

面向采购、仓库和销售人员的业务管理系统。采购申请通过后生成待入库订单，仓库验收入库后增加库存，销售人员确认订单后扣减库存。采购退货和销售退货分别记录，便于核对每次库存变化的原因。

## 核心功能

| 模块 | 主要操作 |
| --- | --- |
| 基础资料 | 维护商品信息、供应商和客户档案，查询商品库存 |
| 采购管理 | 提交采购申请、审批或驳回，处理采购订单、验收入库和采购退货 |
| 销售管理 | 创建和维护销售订单、确认销售、提交退货申请并审批 |
| 经营报表 | 按采购订单、销售商品和销售人员查询统计结果，导出 Excel 报表 |
| 首页看板 | 查看经营汇总、热销商品、销售排行和系统公告 |
| 系统管理 | 管理用户、角色、菜单权限和公告 |

## 单据与库存的关系

| 业务动作 | 单据处理 | 商品库存变化 |
| --- | --- | --- |
| 采购审批通过 | 生成待入库的采购订单 | 不变 |
| 采购验收入库 | 记录批号、验货人，更新订单状态 | 增加本次入库数量 |
| 采购退货 | 创建采购退货记录 | 已入库时扣减退货数量，未入库时不扣减 |
| 确认销售订单 | 更新销售订单状态 | 扣减本次销售数量 |
| 销售退货审批通过 | 更新退货单状态 | 加回本次退货数量 |

例如，某商品原有 20 件，采购 10 件获批后仍为 20 件。验收入库后变为 30 件，确认销售 8 件后剩余 22 件，随后有 2 件销售退货获批，最终库存为 **24 件**。

[采购订单服务](inventory-system-parent/inventory-system-web/src/main/java/com/ychs/web/purchase_order/service/Impl/PurchaseOrderServiceImpl.java) 和 [销售订单服务](inventory-system-parent/inventory-system-web/src/main/java/com/ychs/web/sale_order/service/Impl/SaleOrderServiceImpl.java) 使用 Spring 事务，将入库、采购退货或销售确认时的单据更新与库存变动放在同一事务中。

## 技术栈

| 层次 | 技术与用途 |
| --- | --- |
| 前端 | Vue 3、TypeScript、Vite 8、Element Plus，构建单据表单与管理页面 |
| 路由与数据 | Vue Router 5、Pinia、Axios，管理页面导航、登录状态与接口请求 |
| 后端 | Java 17、Spring Boot 3.1.0、Maven，组织业务接口和事务处理 |
| 身份认证 | Spring Security、JWT、Kaptcha，处理身份认证、令牌和图形验证码 |
| 数据访问 | MySQL、MyBatis-Plus 3.5.3.1、Druid，处理单据、库存与汇总查询 |
| 数据展示与导出 | ECharts 展示经营数据，EasyPOI 生成 Excel 报表 |

## 目录导航

- [inventory-system-parent](inventory-system-parent/) 为 Maven 父工程，包含公共模块 `inventory-system-common` 和后端服务 `inventory-system-web`。
- [inventory-system-web](inventory-system-web/) 为独立的 Vue 前端。[业务页面](inventory-system-web/src/views/) 包括采购、销售、报表和首页看板。

## 本地运行

需要 JDK 17、Maven、MySQL 和 Node.js。根据 [前端依赖配置](inventory-system-web/package.json)，Node.js 版本须满足 `^22.18.0 || >=24.12.0`。当前源码目录未附建库脚本，启动前需准备匹配的表结构、用户及角色菜单数据。

### 首次配置

将后端服务的 [配置模板](inventory-system-parent/inventory-system-web/src/main/resources/application-test.yml.example) 复制到同目录并命名为 `application-test.yml`。已有本地配置时请保留原文件。设置以下环境变量，或在本地配置中替换对应占位符。

| 变量 | 用途 |
| --- | --- |
| `DB_URL` | MySQL JDBC 连接地址，包含数据库名 |
| `DB_USERNAME`、`DB_PASSWORD` | 数据库用户名和密码 |
| `JWT_SECRET` | 用于签发和验证令牌的私密随机值 |
| `RESET_PASSWORD` | 管理员执行密码重置时使用的初始密码，请单独设置 |

确保 `web.uploadpath` 和 `web.load-path` 指向同一个可写目录。真实配置和本地数据库代码生成器不会提交到 Git。两个项目同时运行时，请为其中一个后端更换端口并同步修改前端接口地址。

### 启动步骤

1. 在 IDE 中导入 [后端父工程](inventory-system-parent/pom.xml)。默认启用 `test` 配置，在后端服务的 `src/main/resources/application-test.yml` 或本地外部配置中设置数据源、JWT 密钥和文件上传目录。请勿提交真实凭据。
2. 运行后端启动类 `com.ychs.YchsBaseWebApplication`，默认监听 `8089` 端口。
3. 从项目根目录执行以下命令，启动前端。

```powershell
Set-Location .\inventory-system-web
npm ci
npm run dev
```

访问 [本地前端](http://localhost:8080)。如需修改后端端口，请同步调整 [Axios 配置](inventory-system-web/src/http/index.ts) 中的 `baseURL`。
