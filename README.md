# 时光记录器 Android 应用

这是一个记录出生时间和展示时间流逝的 Android 应用。

## 功能特点
1. 记录用户的出生年月日
2. 计算并显示从出生到现在的时间（年、月、日）
3. 计算并显示已生活的总时间（天、小时、分钟、秒）
4. 沙漏动画展示今天时间的逐渐流逝
5. 显示今日已流逝的百分比

## 应用截图
（应用截图将在运行后显示）

## 如何构建和运行
1. 将项目导入 Android Studio
2. 等待 Gradle 同步完成
3. 连接 Android 设备或启动模拟器
4. 点击运行按钮

## 项目结构
- `AndroidManifest.xml`: 应用清单文件
- `res/layout/activity_main.xml`: 主布局文件
- `res/values/strings.xml`: 字符串资源文件
- `res/values/colors.xml`: 颜色资源文件
- `res/drawable/hourglass.svg`: 沙漏图标
- `res/values/themes.xml`: 应用主题文件
- `MainActivity.java`: 主活动文件，实现核心功能
- `build.gradle`: 模块级构建配置文件
- `project_build.gradle`: 项目级构建配置文件

## 使用说明
1. 首次打开应用时，选择您的出生日期
2. 点击"保存出生日期"按钮
3. 应用将开始显示您的年龄、已生活时间和今日流逝进度
4. 沙漏会随着时间的推移逐渐填满底部

希望您喜欢这个应用！如果有任何问题或建议，请随时联系我们。