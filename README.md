# aShell —— 在启用 Shizuku 的 Android 设备上轻松执行 ADB 命令

<p style="text-align: center"><img src="https://gitlab.com/sunilpaulmathew/ashell/-/raw/master/fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" alt="" width="250" height="450" /> <img src="https://gitlab.com/sunilpaulmathew/ashell/-/raw/master/fastlane/metadata/android/en-US/images/phoneScreenshots/4.png" alt="" width="250" height="450" /> <img src="https://gitlab.com/sunilpaulmathew/ashell/-/raw/master/fastlane/metadata/android/en-US/images/phoneScreenshots/5.png" alt="" width="250" height="450" /></p>

> 这是 [sunilpaulmathew/aShell](https://gitlab.com/sunilpaulmathew/ashell) 的简体中文汉化分支（`zh-cn`），
> 由本人自行签名构建，仅在本仓库发布。英文原文档见 [README.en.md](README.en.md)。

### 为 [Shizuku](https://shizuku.rikka.app/) 驱动的 Android 设备准备的本地 ADB 终端

## 使用要求

* 一个完整可用的 [Shizuku](https://shizuku.rikka.app/) 环境。
* 了解 ADB / Linux 命令的基本用法。

## 下载

汉化版从本仓库的 [Releases](../../releases) 页面下载 APK。

> ⚠️ 汉化版使用自己的签名密钥，与官方版本（Google Play / F-Droid / IzzyOnDroid）的签名不同，
> 首次安装请先卸载官方版；之后本站的历史版本可直接覆盖升级。

官方版渠道：

[<img src="https://play.google.com/intl/en_us/badges/images/generic/en-play-badge.png"
     alt="Get it on Google Play"
     height="80">](https://play.google.com/store/apps/details?id=in.sunilpaulmathew.ashell)
[<img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png"
     alt="Get it on F-Droid"
     height="80">](https://f-droid.org/packages/in.sunilpaulmathew.ashell/)
[<img src="https://gitlab.com/IzzyOnDroid/repo/-/raw/master/assets/IzzyOnDroid.png"
     alt="Get it on IzzyOnDroid"
     height="80">](https://apt.izzysoft.de/fdroid/index/apk/in.sunilpaulmathew.ashell)

## 功能

* 简洁美观的界面。
* 内置文件管理器，可访问特权文件系统。
* 附带大量常用 ADB 命令示例。
* 支持 logcat、top 等持续输出的命令。
* 可在上一条命令的输出中搜索文本。
* 可将最后一条命令的输出保存为文本文件。
* 收藏常用命令，一键调用。
* 支持多语言（可切换）。
* 自动深色/浅色主题。
* 还有更多。

## 附加功能（Extras）

* **应用管理**：通过 ADB 查看、卸载、备份和管理已安装的应用。
* **CPU 监控**：实时查看处理器占用、历史负载均值与进程级资源使用。
* **电池监控**：实时查看电量百分比、温度状态、电压数据与充电状态。
* **实时日志**：实时串流系统日志、监控应用输出、排查崩溃。

## 支持原作者开发

<p style="text-align: justify;">如果你认可原作者把这款应用做成完全免费、无广告、无打扰的努力，可以考虑以某种方式支持他继续开发。维护这个项目需要大量时间，来自社区的每一份支持都会被认真感激。</p>

<p><a href="https://liberapay.com/sunilpaulmathew/donate" target="_blank"><img src="https://liberapay.com/assets/widgets/donate.svg" alt="" height="60" /></a> <a href="https://www.paypal.me/menacherry" target="_blank"><img src="https://github.com/SmartPack/SmartPack.github.io/blob/master/assets/pic005.png?raw=true" alt="" height="60" /></a> <a href="https://ko-fi.com/sunilpaulmathew" target="_blank"><img src="https://github.com/SmartPack/SmartPack.github.io/blob/master/assets/pic010.png?raw=true" alt="" height="60" /></a> <a href="https://play.google.com/store/apps/details?id=com.smartpack.donate" target="_blank"><img src="https://github.com/SmartPack/SmartPack.github.io/blob/master/assets/pic009.png?raw=true" alt="" height="60" /></a></p>

<p><strong>Liberapay</strong>：<a href="https://liberapay.com/sunilpaulmathew/donate" target="_blank">https://liberapay.com/sunilpaulmathew/donate</a><br><strong>PayPal</strong>：<a href="https://www.paypal.me/menacherry" target="_blank">https://www.paypal.me/menacherry</a><br><strong>PayPal 邮箱</strong>：<a href="mailto:sunil.kde@gmail.com">sunil.kde@gmail.com</a><br><strong>Ko-fi</strong>：<a href="https://ko-fi.com/sunilpaulmathew" target="_blank">https://ko-fi.com/sunilpaulmathew</a></p>

其他支持方式（不限于）：

<ol>
    <li>为项目贡献代码。</li>
    <li><a href="https://poeditor.com/join/project/20PSoEAgfX" target="_blank">参与翻译</a>，把应用翻译成你的语言（或改进已有翻译）。</li>
    <li>把这款应用推荐给更多人（家人、朋友以及其他爱折腾 Android 的用户）。</li>
</ol>

## 关于汉化

* 翻译范围：界面文案（`values-zh-rCN`）、命令示例说明、文件类型说明、隐私政策全文。
* 命令示例说明已抽取为字符串资源，上游新增示例后只需补对应中文条目。
* 上游同步：GitHub Actions 每天从上游 GitLab 仓库检查更新，有新提交就合并进 `zh-cn` 并重新构建。

## 许可

    Copyright (C) 2022-2026 sunilpaulmathew <sunil.kde@gmail.com>

    aShell is a free softwares: you can redistribute it and/or modify it
    under the terms of the GNU General Public License as published by the
    Free Software Foundation, either version 3 of the License, or (at
    your option) any later version.

    aShell is distributed in the hope that it will be useful, but WITHOUT
    ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
    FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License
    for more details.

    You should have received a copy of the GNU General Public License along
    with aShell. If not, see <http://www.gnu.org/licenses/>.

本项目基于 GPL-3.0 发布。汉化版对源码的修改（资源补全、字符串抽取、构建脚本）同样以 GPL-3.0 提供，源码即本仓库。