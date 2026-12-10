login-mvp —— 用户登录验证（V1.0 → V1.1 防爆破）
==================================================

一、环境
- JDK 11+（本机为 JDK 21，pom 中 source/target=11，可直接编译）
- Maven 3.6+（IDEA 自带即可）
- JUnit 5.10.0 + maven-surefire-plugin 3.1.2

二、目录
src/main/java/com/demo/LoginService.java        业务代码（V1.1）
src/test/java/com/demo/LoginServiceTest.java    JUnit5 用例（AC-1~AC-6）

三、需求与验收标准
V1.0 Story：作为系统用户，我希望通过账号密码进行验证，以便获取访问凭证。
  AC-1 正确用户名 + 正确密码        → 返回非空 Token 字符串
  AC-2 正确用户名 + 错误密码        → 返回 null
  AC-3 用户名或密码为空（null / ""） → 返回 null
  AC-4 用户名不存在                 → 返回 null

V1.1 Story（变更）：登录防爆破保护
  AC-5 同一用户名连续 5 次密码错误后，第 6 次即使密码正确也返回 null（锁定）
  AC-6 连续失败未达 5 次时成功登录，失败计数清零，不被误锁

四、运行
mvn test
或在 IDEA 中打开 LoginServiceTest.java，点击类左侧绿色箭头运行，应显示 6 个用例全部通过。

五、V1.0 / V1.1 代码位置
V1.0 快照：.gitflow/v1.0/（4 个用例，仅 && 判断）
V1.1 快照：.gitflow/v1.1/（6 个用例，新增 static Map 失败计数与锁定）
（.gitflow 已写入 .gitignore，不进入版本库，仅用于重建提交历史）
