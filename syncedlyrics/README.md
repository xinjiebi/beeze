# SyncedLyricsSDK · Android

基于 Android 原生 View 的动态歌词 SDK，包含八种歌词样式、封面背景和无歌词封面。播放器、歌曲信息、网络请求和播放控制由宿主 App 管理。

完整接入步骤、公开接口、播放器同步和已知布局限制，请参阅 [Android 接入说明](docs/Android接入说明.md)。

演示项目和单元测试：

```bash
./gradlew testDebugUnitTest :demo:assembleDebug
```

当前项目提供 Android 版本，minSdk 24；正式 AAR 需要在构建环境配置好 JDK 17、Android SDK 及 Gradle 依赖后，通过 `./gradlew assembleRelease` 生成。

## 粒子效果

SDK 使用 Android 原生 Canvas 在歌词后方绘制漂浮粒子。粒子有大小、亮度和移动轨迹的变化，较大的粒子带柔和光晕；颜色跟随 `activeColor`。播放暂停时粒子冻结，演示应用可在设置中切换档位。

```kotlin
import com.syncedlyrics.sdk.ParticleMode

view.particleMode = ParticleMode.SUBTLE // 默认：32 个粒子
view.particleMode = ParticleMode.IMMERSIVE // 增强：64 个粒子
view.particleMode = ParticleMode.OFF // 关闭粒子
```

粒子对象固定复用，光晕使用半透明圆形绘制。实际帧率和功耗会随设备、屏幕尺寸及背景样式变化；建议在目标设备上验证，必要时选择轻量档或关闭。
