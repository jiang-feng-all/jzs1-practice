# JDK 与 Android SDK 安装 + 本地编译 APK 教程

> 适用对象：你自己的 Windows / macOS / x86_64 Linux 电脑。
> 当前这台 HarmonyOS / aarch64 设备不满足条件（无 x86_64 构建工具、无包管理器、无用户数据库），无法在本机完成，故不在本教程范围内。
> 目标：把 `apk-build` 工程编译成可直接安装的 `一建真题练习.apk`。

---

## 一、先搞清楚要装什么

| 名称 | 作用 | 为什么需要 | 本工程要求的版本 |
|---|---|---|---|
| **JDK** | Java 开发工具包 | Gradle 构建脚本和 Android 编译工具都是 Java 程序，必须有 Java 运行环境 | **JDK 17** |
| **Android SDK** | 安卓软件开发工具包 | 包含把网页代码打包成 APK 的核心工具（aapt2、d8、zipalign）和安卓系统库 | **Platform 35** + **Build Tools 35.0.0** |

一句话关系：**JDK 提供"发动机"，SDK 提供"造安卓零件的模具"，两者齐全才能把 HTML 变成 APK。**

> 提示：如果你只是想尽快拿到 APK，其实不用装这些——用 GitHub 云构建（见 `构建APK说明.md`）在网页点几下即可。本教程是给"想在自己电脑上反复本地编译"的场景。

---

## 二、两种安装方案

| 方案 | 适合谁 | 下载量 | 难度 |
|---|---|---|---|
| **方案 A：Android Studio 一站式**（本教程推荐） | 新手、不想折腾命令行 | 约 3–4 GB | 低 |
| **方案 B：JDK + 命令行工具** | 熟悉命令行、想轻量 | 约 1 GB | 中 |

下面先讲方案 A（三大系统），再讲方案 B 作为备选。

---

## 三、Windows 安装步骤

### 3.1 安装 JDK 17

1. 打开 Adoptium 下载页：`https://adoptium.net/temurin/releases/?version=17`
2. 选择：**Operating System = Windows**，**Architecture = x64**，**Package Type = JDK**。
3. 下载 `.msi` 安装包，双击运行。
4. 安装向导中，勾选 **"Set JAVA_HOME variable"**（设置 JAVA_HOME 环境变量）和 **"Add to PATH"**，然后一路下一步。
5. 验证：按 `Win + R`，输入 `cmd` 回车，在黑窗口输入：
   ```
   java -version
   ```
   显示 `openjdk version "17.x.x"` 即成功。

### 3.2 安装 Android Studio（自带 SDK）

1. 打开官网下载页：`https://developer.android.com/studio`
2. 下载 Windows 版 `.exe`，双击安装，一路默认（勾选 **Android Virtual Device** 可选，不影响打包）。
3. 安装完成后首次启动，会弹出 **Setup Wizard**：
   - 选择 **Standard**（标准安装），下一步。
   - 它会自动下载 Android SDK 和所需组件，等待完成。
4. 打开 Android Studio，进入 **Tools → SDK Manager**（或欢迎页 **More Actions → SDK Manager**）：
   - **SDK Platforms** 标签：勾选 **Android 15 (API 35)**。
   - **SDK Tools** 标签：勾选 **Android SDK Build-Tools 35.0.0**，以及 **Android SDK Platform-Tools**。
   - 点 **Apply** 下载安装。

### 3.3 配置环境变量

1. 右键"此电脑" → 属性 → 高级系统设置 → **环境变量**。
2. 在"系统变量"点 **新建**：
   - 变量名：`ANDROID_HOME`
   - 变量值：SDK 安装路径，通常是 `C:\Users\你的用户名\AppData\Local\Android\Sdk`
3. 找到系统变量里的 `Path`，点 **编辑 → 新建**，添加两条：
   ```
   %ANDROID_HOME%\platform-tools
   %ANDROID_HOME%\build-tools\35.0.0
   ```
4. 一路"确定"保存，**重新打开** cmd 窗口使其生效。
5. 验证：
   ```
   adb version
   ```
   显示版本号即成功。

### 3.4 编译 APK

1. 把 `apk-build` 文件夹复制到电脑上一个**不含中文和空格**的路径，例如 `D:\jzs1\apk-build`。
2. 打开 cmd，进入 android 目录：
   ```
   cd /d D:\jzs1\apk-build\android
   ```
3. 执行编译（Windows 用 `gradlew.bat`）：
   ```
   gradlew.bat assembleDebug
   ```
4. 首次编译会下载 Gradle 和依赖，约 5–15 分钟。看到 `BUILD SUCCESSFUL` 即成功。
5. APK 位置：
   ```
   D:\jzs1\apk-build\android\app\build\outputs\apk\debug\app-debug.apk
   ```
   把它改名为 `一建真题练习.apk`，传到手机安装即可。

---

## 四、macOS 安装步骤

### 4.1 安装 JDK 17

**方式一（推荐，用 Homebrew）**：
```bash
brew install --cask temurin17
```

**方式二（手动）**：到 `https://adoptium.net/temurin/releases/?version=17` 下载 macOS 版 `.pkg`（注意区分 Intel 芯片选 x64、Apple 芯片选 aarch64），双击安装。

验证：
```bash
java -version
```

### 4.2 安装 Android Studio

1. 到 `https://developer.android.com/studio` 下载 macOS 版 `.dmg`，拖入"应用程序"。
2. 首次启动按 Setup Wizard 走 **Standard** 安装，自动下载 SDK。
3. 打开 **Tools → SDK Manager**，勾选 **Android 15 (API 35)** 和 **Android SDK Build-Tools 35.0.0**，点 Apply。

### 4.3 配置环境变量

打开终端，编辑你的 shell 配置文件（macOS 默认是 zsh）：
```bash
nano ~/.zshrc
```
在末尾加入：
```bash
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/build-tools/35.0.0"
```
按 `Ctrl+O` 保存，`Ctrl+X` 退出，然后执行：
```bash
source ~/.zshrc
adb version
```

### 4.4 编译 APK

```bash
cd ~/Downloads/apk-build/android      # 改成你的实际路径
chmod +x gradlew
./gradlew assembleDebug
```
成功后 APK 在：
```
android/app/build/outputs/apk/debug/app-debug.apk
```

> Apple 芯片（M1/M2/M3）说明：macOS 版 Android SDK 的构建工具已支持 Apple Silicon，正常按上述步骤即可，无需 Rosetta。

---

## 五、Linux（x86_64）安装步骤

以 Ubuntu / Debian 为例。

### 5.1 安装 JDK 17
```bash
sudo apt update
sudo apt install -y openjdk-17-jdk
java -version
```

### 5.2 安装 Android 命令行工具（无需图形界面）

1. 到 `https://developer.android.com/studio#command-tools` 下载 **Command line tools only** 的 Linux 版 zip（文件名类似 `commandlinetools-linux-xxxxxxxx_latest.zip`）。
2. 安装并配置：
```bash
mkdir -p ~/Android/Sdk/cmdline-tools
unzip commandlinetools-linux-*_latest.zip -d ~/Android/Sdk/cmdline-tools/
mv ~/Android/Sdk/cmdline-tools/cmdline-tools ~/Android/Sdk/cmdline-tools/latest
```
3. 配置环境变量，编辑 `~/.bashrc`：
```bash
nano ~/.bashrc
```
末尾加入：
```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export ANDROID_HOME="$HOME/Android/Sdk"
export PATH="$PATH:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools"
```
保存后执行：
```bash
source ~/.bashrc
```
4. 用 sdkmanager 安装所需组件：
```bash
sdkmanager "platforms;android-35" "build-tools;35.0.0" "platform-tools"
```
首次会提示接受许可协议，输入 `y` 确认。

### 5.3 编译 APK
```bash
cd ~/apk-build/android
chmod +x gradlew
./gradlew assembleDebug
```
成功后 APK 在 `android/app/build/outputs/apk/debug/app-debug.apk`。

---

## 六、验证与排错

### 6.1 编译前自检清单

在 `android` 目录执行以下命令，全部有输出才算环境就绪：

| 检查项 | 命令 | 期望 |
|---|---|---|
| JDK | `java -version` | `openjdk version "17.x"` |
| SDK 路径 | `echo %ANDROID_HOME%`（Win）/ `echo $ANDROID_HOME`（Mac/Linux） | SDK 实际路径 |
| adb | `adb version` | 版本号 |
| Build Tools | 查看 `%ANDROID_HOME%\build-tools\35.0.0`（Win）/ `$ANDROID_HOME/build-tools/35.0.0` | 目录存在 |

### 6.2 常见报错

| 报错 | 原因 | 解决 |
|---|---|---|
| `JAVA_HOME is not set` | 没配 JDK 环境变量 | 按 3.1 / 4.1 / 5.1 检查 JAVA_HOME |
| `SDK location not found` | 没配 ANDROID_HOME | 按 3.3 / 4.3 / 5.2 配置 |
| `Failed to find Build Tools revision 35.0.0` | 没装对应 Build Tools | SDK Manager 勾选 35.0.0 |
| `Could not resolve com.android.tools.build:gradle` | 网络无法访问 Google Maven | 挂代理，或改用 GitHub 云构建 |
| 中文路径导致打包失败 | 工程路径含中文/空格 | 把工程移到纯英文路径 |
| `BUILD FAILED` 但看不出原因 | 信息被截断 | 加 `--info` 重跑：`gradlew assembleDebug --info` |

---

## 七、编译完成后的检查

1. 确认 APK 大小约 **22–26 MB**（含 4176 题 + 286 张图片）。
2. 传到安卓手机安装（首次需允许"安装未知来源"）。
3. 打开 APP，核对：
   - 题头有章节标签、2026 年份红色标记；
   - 题目下方有「本题笔记」面板；
   - 图片能正常显示；
   - 断网后仍可正常使用。
4. 答题进度与笔记存在手机本地，卸载 APP 会清除。

---

## 八、如果中途卡住

最省事的兜底方案始终是 GitHub 云构建：把 `apk-build` 目录传到 GitHub 仓库，在 Actions 页面点 **Run workflow**，5–10 分钟后从 Artifacts 下载 APK。本机无需装任何东西。详见 `构建APK说明.md`。
