# FPS Display

一个用于 Minecraft 1.21.1 / NeoForge 的轻量客户端 FPS 显示模组。

## 功能

- 左上角实时显示 `FPS:<数字>`，例如 `FPS:123`
- 数字根据帧率自动变色
- 默认缩放 50%，可调范围为 50% 到 400%
- 可使用方向键快速调整字号
- 可使用 `Alt+H` 快速显示或隐藏
- 设置自动保存，并提供 NeoForge 配置界面

## 帧率颜色

| FPS | 颜色 |
|---:|---|
| 120 及以上 | 绿色 `#55FF55` |
| 90–119 | 黄绿色 `#AAFF55` |
| 60–89 | 黄色 `#FFFF55` |
| 40–59 | 橙色 `#FFAA00` |
| 低于 40 | 红色 `#FF5555` |

## 按键

| 按键 | 功能 |
|---|---|
| `↑` | 放大字号 |
| `↓` | 缩小字号 |
| `Alt+H` | 显示或隐藏 FPS |

按键可以在 Minecraft 的「选项 → 控制 → 按键绑定」中修改。

## 配置

打开：`Esc → 模组 → FPS Display → 配置`

配置项包括 `显示 FPS` 和 `FPS 字号（%）`。

## 兼容性

- Minecraft 1.21.1
- NeoForge 21.1.268 或更高版本
- 客户端模组：FPS 由每个玩家的客户端计算，因此需要安装到玩家客户端

## 构建

```powershell
.\gradlew.bat build
```

构建产物位于 `build/libs/`。

## 许可证

- 本模组原创代码：All Rights Reserved，详见 `LICENSE`
- NeoForge 官方 MDK 模板：MIT License，详见 `TEMPLATE_LICENSE.txt`
- 第三方组件说明：详见 `THIRD_PARTY_NOTICES.md`

本项目没有复制其他 FPS 模组的代码，也没有打包 Minecraft、NeoForge、
Gradle、ModDevGradle、Parchment、LWJGL 或 GLFW 的库文件。
