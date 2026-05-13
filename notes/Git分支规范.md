### notes/Git分支规范.md

```markdown
# Git 功能分支开发规范

## 一、分支模型
main/master ← 生产环境，稳定版本
↑
develop ← 集成环境，迭代版本
↑
feature/* ← 开发者独立开发

## 二、标准开发流程

```bash
# 1. 同步最新代码
git checkout develop
git pull origin develop

# 2. 创建功能分支
git checkout -b feature/user-module

# 3. 开发并提交
git add .
git commit -m "feat: 添加用户模块"

# 4. 推送远程
git push origin feature/user-module

# 5. 创建Pull Request/Merge Request
# 在GitLab/GitHub上操作

# 6. 合并到develop（审核通过后）
git checkout develop
git merge feature/user-module
git push origin develop

# 7. 删除功能分支
git branch -d feature/user-module
git push origin --delete feature/user-module
三、分支命名规范
分支类型	命名格式	          示例
功能分支	feature/功能描述	 feature/user-login
修复分支	fix/问题描述	     fix/null-pointer
热修复分支	hotfix/版本号-描述	  hotfix/1.2.1-login-bug
发布分支	release/版本号	     release/1.2.0

四、Commit Message规范
<type>(<scope>): <subject>

type:
  feat     - 新功能
  fix      - Bug修复
  docs     - 文档
  style    - 格式
  refactor - 重构
  test     - 测试
  chore    - 构建/工具

示例：
feat(user): 添加用户登录接口
fix(redis): 修复缓存穿透问题
docs(readme): 更新部署文档

五、常见问题处理
解决冲突
# 1. 拉取最新develop
git checkout develop
git pull origin develop

# 2. 切回功能分支，合并develop
git checkout feature/user-module
git merge develop

# 3. 手动解决冲突后
git add .
git commit -m "merge: 合并develop解决冲突"

# 4. 推送
git push origin feature/user-module

撤销提交
# 撤销最后一次commit，保留修改
git reset --soft HEAD~1

# 撤销所有本地修改
git checkout -- .

# 回退到指定commit
git reset --hard <commit-hash>

六、保护分支
受保护分支（main/develop）禁止：

直接push

强制推送（--force）

必须通过：

Pull Request/Merge Request

代码审核

CI检查通过
