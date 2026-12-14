# 一建真题练习 · Android APK 构建说明

本目录是一个完整的 Capacitor + Android 工程，已内置 4176 道真题、286 张本地图片、章节标签、2026 红色年份标记与每题笔记功能。题库全部打包在 APK 内，**离线可用，无需联网，也无需魔考账号**。

本机没有 Java/Android 编译环境，因此采用 **GitHub Actions 云端构建**：你把工程传到 GitHub，云端自动编译出 APK，下载到手机安装即可。整个过程约 5–10 分钟。

---

## 一、准备工作

1. 注册/登录 GitHub 账号：<https://github.com/signup>
2. 安装 Git（电脑端）：<https://git-scm.com/download>
   - 如果你不方便装 Git，也可用 GitHub 网页上传（见下方"方式二"）。

---

## 二、方式一：用 Git 上传（推荐）

在电脑上打开终端，依次执行：

```bash
# 1. 进入工程目录（改成你的实际路径）
cd qualification-exam-app/apk-build

# 2. 初始化仓库
git init
git add .
git commit -m "一建真题练习 APP"

# 3. 在 GitHub 网页上先创建一个空仓库（不要勾选初始化 README）
#    假设仓库地址是 https://github.com/你的用户名/jzs1-practice.git
git remote add origin https://github.com/你的用户名/jzs1-practice.git
git branch -M main
git push -u origin main
```

> 注意：`node_modules/` 已在 `.gitignore` 中排除，不会被上传（约 34MB）。云端会自动重新安装依赖。

---

## 三、方式二：网页上传（不装 Git）

1. 在 GitHub 点击 **New repository**，仓库名填 `jzs1-practice`，选 **Public**，不要勾选初始化选项，创建。
2. 进入仓库页面 → 点击 **uploading an existing file**。
3. 把 `apk-build` 目录下的**所有文件和文件夹**（包括隐藏的 `.github` 文件夹）**整体拖入**上传区。
   - 关键：必须包含 `.github/workflows/build-apk.yml` 和 `android/` 文件夹。
   - 不要上传 `node_modules/`（太大且云端会重装）。
4. 点击 **Commit changes** 提交。

> 隐藏文件夹 `.github` 在文件管理器里需要开启"显示隐藏文件"才能看到。这是方式二最容易漏的一步。

---

## 四、触发构建并下载 APK

1. 进入仓库页面，点击顶部 **Actions** 标签。
2. 左侧选择工作流 **构建一建真题练习 APK**。
3. 点击右侧 **Run workflow** → 绿色按钮确认。
   - （如果用方式一推送代码，push 到 main 会自动触发一次构建。）
4. 等待构建完成（约 5–10 分钟），状态变为绿色对勾 ✅。
5. 点击进入这次运行详情页，在页面底部 **Artifacts** 区域找到 **一建真题练习-APK**，点击下载。
   - 下载的是一个 zip 包，解压后得到 `一建真题练习.apk`。
6. 把 APK 传到安卓手机，点击安装。
   - 首次安装需允许"安装未知来源应用"。
   - 若提示"应用未安装"，检查手机系统版本需 Android 6.0（API 23）及以上。

---

## 五、常见问题

**Q：构建失败，提示 `npm ci` 错误？**
A：确认 `package-lock.json` 已上传。这是依赖锁定文件，必须和 `package.json` 一起提交。

**Q：构建失败，提示找不到 `capacitor.settings.gradle`？**
A：确认上传了 `android/` 文件夹下的全部内容，尤其是 `android/capacitor.settings.gradle` 和 `android/app/capacitor.build.gradle`。

**Q：Actions 页面看不到工作流？**
A：GitHub 默认在仓库首次推送后才会识别 `.github/workflows/` 下的工作流。确认文件在仓库根目录的 `.github/workflows/build-apk.yml`，且文件名后缀是 `.yml` 不是 `.txt`。

**Q：APK 安装后打开是空白？**
A：确认 `android/app/src/main/assets/public/` 下有 `index.html` 和 `images/` 文件夹。这是 APP 的核心资源，构建时会被打包进去。

**Q：答题进度和笔记会丢吗？**
A：进度和笔记保存在手机本地（APP 私有存储）。只要不卸载 APP 或清除应用数据，就不会丢。卸载 APP 会清除这些数据。

**Q：物理返回键行为？**
A：题库/导入页面按返回键先回到练习页；练习页按返回键回到上一题；在第一题再按返回键才退出 APP。

---

## 六、工程结构

```
apk-build/
├── .github/workflows/build-apk.yml   # 云端构建工作流
├── android/                          # Android 原生工程
│   ├── app/src/main/
│   │   ├── assets/public/            # 内置题库（index.html + images/）
│   │   ├── java/.../MainActivity.java # 返回键处理
│   │   └── res/                      # 图标、应用名
│   └── gradlew                       # Gradle 构建脚本
├── www/                              # Web 资源（与 assets/public 一致）
├── capacitor.config.json             # Capacitor 配置
├── package.json / package-lock.json  # 依赖声明
└── 构建APK说明.md                    # 本文档
```

应用信息：
- 应用名：一建真题练习
- 包名：`com.jzs1.practice`
- 最低系统：Android 6.0（API 23）
- 目标系统：Android 15（API 35）
- 内置题库：4176 题 + 286 张图片，约 22MB
