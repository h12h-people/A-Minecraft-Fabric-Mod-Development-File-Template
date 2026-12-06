# 🚀 Fabric C++ Mod Template (Minecraft 26.3)

[![Minecraft](https://img.shields.io/badge/Minecraft-26.3-green.svg)](https://minecraft.net)
[![Fabric](https://img.shields.io/badge/Loader-Fabric-blue.svg)](https://fabricmc.net)
[![Java](https://img.shields.io/badge/Java-25-orange.svg)](https://jdk.java.net/25)
[![License](https://img.shields.io/badge/License-MIT-purple.svg)](LICENSE)

这是一个开箱即用的 Minecraft Fabric 模组开发模板。它抛弃了繁琐的 JNI，利用 Java 25 最先进的 **FFM (Foreign Function & Memory) API**，让你能够使用 **C++ 编写底层核心逻辑**（如地形生成、复杂 AI、物理碰撞），并通过 `jextract` 自动生成 Java 绑定。

> **🌟 为什么用这个模板？**
> - **极致性能**：把吃 CPU 的密集计算交给 C++，榨干硬件性能。
> - **零 JNI 配置**：基于 Java 25 的 Panama 项目，告别繁琐的头文件编写和 C++ 胶水层。
> - **跨平台兼容**：内置 `NativeLoader` 自动加载器，自动识别 Windows / macOS / Linux，并从 jar 包中提取原生库加载。
> - **工程化结构**：清晰的目录划分，一键编译脚本，支持多文件 C++ 工程。

---

## 🛠️ 环境要求

在开始之前，请确保你的电脑上安装了以下工具：

1. **JDK 25** (Minecraft 26.3 官方基准)。
2. **C++ 编译器** (推荐 GCC 11+，Windows 推荐 MinGW-w64)。
3. **jextract**：用于生成 Java 绑定。
   - 请前往 [jdk.java.net/jextract](https://jdk.java.net/jextract/) 下载对应系统的版本。
   - 解压后，将其 `bin` 目录添加到系统的环境变量 `PATH` 中（在终端输入 `jextract --help` 能出提示即算成功）。

---

## 📂 项目结构

```text
├── tools/
│   └── native/
│       ├── C-development-folder/   # 在这里编写你的 C++ 源码（可以有多个 .cpp）
│       │   └── template.cpp
│       └── native.h                # 唯一暴露给 Java 的头文件（声明 API）
├── src/
│   └── main/
│       ├── java/com/example/
│       │   ├── TemplateMod.java    # 模组主类
│       │   ├── NativeLoader.java   # 核心：自动解压并加载 C++ 库
│       │   └── native_h.java       # 自动生成：jextract 生成的 Java 绑定
│       └── resources/native/       # 编译后的 .dll / .so 会输出到这里
├── Run_native.bat                  # 一键编译所有 C++ 代码 (Windows)
├── run_jextract.bat                # 一键生成 Java 绑定 (Windows)
└── build.gradle
```
## 🚀 快速开始 (Quick Start)

### 第一步：编写 C++ 逻辑
打开 `tools/native/C-development-folder/template.cpp`，编写你的代码。**注意：暴露给 Java 的函数必须用 `extern "C"` 包裹**。

```cpp
extern "C" {
    int add(int a, int b) {
        return a + b;
    }
}
```
并在 tools/native/native.h 中声明它：

```c
int add(int a, int b);
```
### 第二步：生成 Java 绑定
在项目根目录双击运行 run_jextract.bat。

**⚠️ 注意：每次你修改了 native.h（新增或修改了函数），都必须重新运行此脚本！**
跑完后，请确保生成的 native_h.java 中的 SYMBOL_LOOKUP 变量使用的是 SymbolLookup.loaderLookup()。

### 第三步：编译 C++ 动态库
在项目根目录双击运行 Run_native.bat。
这会抓取 tools/native/C-development-folder/ 下所有的 .cpp 文件，并输出 native.dll 到 src/main/resources/native/ 中。

### 第四步：在 Java 中调用
主类 TemplateMod.java 已经为你写好了调用示例。启动游戏（runClient），你将在控制台看到：

```text
C++ 原生库加载成功: native.dll
Test 5 + 10 = 15
```
## 💡 开发者必读 (FAQ)
Q: 为什么我的游戏崩溃报错 UnsatisfiedLinkError?  
A: 请检查你是否执行了 Run_native.bat 生成了 .dll 文件，且路径在 src/main/resources/native/ 下。NativeLoader 会在启动时自动寻找它。

Q: 我可以添加多个 .cpp 文件吗？  
A: 完全可以。Run_native.bat 使用了通配符 *.cpp，会自动编译该目录下的所有源码。你只需要确保在 native.h 中声明好需要给 Java 调用的函数即可。

Q: 我想在 Mac/Linux 上开发？  
A: 模板目前只附带了 Windows 的 .bat 脚本。Mac/Linux 用户请将 g++ -shared ... 和 jextract ... 命令写成 .sh 脚本。

