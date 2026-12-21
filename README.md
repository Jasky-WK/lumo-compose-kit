# lumo-compose-kit

从 Lumo 记账 App 抽出的 **Jetpack Compose 组件库**——设计令牌、四档动效、自研玻璃拟态与常用交互组件。Android 12+ 使用 AGSL 真折射玻璃，低版本自动降级。

## 引入

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        google()
        maven { url = uri("https://jitpack.io") }
    }
}

// build.gradle.kts
dependencies {
    implementation("com.github.Jasky-WK:lumo-compose-kit:1.0.0")
}
```

> 需要 Compose BOM 2026.04.01 或更高、Kotlin 2.3+、compileSdk 37。kyant0 的 `capsule` / `backdrop` 以 `api` 暴露，会随本库一起传递。

## 包含什么

### 设计令牌与动效（`com.qingjizhang.compose.theme`）

- `Tokens`：`Radius`（5 档圆角）、`TypeScale`（6 档字号）、`Deck` 间距
- `Spring1D`：弹簧参数与收敛时长；`MotionTrack`：关键帧轨道 + Easing
- `AppMotion` / `LocalAppMotion` / `AppMotionLevel`：四档动效降级（关闭 / 精简 / 标准 / 完整）
- `ContShapes`：苹果 squircle 连续圆角（基于 kyant capsule）

```kotlin
import com.qingjizhang.compose.theme.*

val radius = Radius.chip
val easing = MotionTracks.fast.asEasing()
val spring = Spring1D(damping = 0.8f)
```

### 玻璃拟态

- `Glass` / `LocalGlassEnabled` / `GlassShapes`：玻璃开关与圆角
- `GlassBackdrop` / `rememberPageGlassBackdrop`：页面级玻璃背景（kyant backdrop）
- `GlassBarTokens`：底栏 / 分段条玻璃令牌
- `LiquidGlass`：自研 AGSL 真折射（Build 版本守卫，低版本降级）
- `GlassTone` / `CardFoil` / `WaterCaustics` / `GlassShaderGuard`：箔光 / 水面 / 着色器自检

### 交互组件（`com.qingjizhang.compose.components`）

`AnchorMenu`（锚点菜单）、`AppChip`、`Pressable` / `PressLens`（按压反馈）、`PageTitle` / `SubtitleTitle`、`GlassButton` / `GlassOverlay` / `GlassSegBar` / `GlassSlider`、`MenuMotion`、`SheetScroll`、`AccountDeck` / `AccountDeckGeometry` / `CardSpin`、`HoloTilt`、`Neumorph`、`ChromeScroll` 等。

> 说明：强业务耦合的组件（账单项、分类、金额文本、热力图等）留在宿主 App，未纳入本库。

## 构建

```bash
./gradlew assembleRelease
./gradlew publishToMavenLocal
```

需要在根目录 `local.properties` 写 `sdk.dir=<Android SDK 路径>`。

## License

AGPL-3.0（与 Lumo 主项目一致）。见 [LICENSE](LICENSE)。Copyright (C) 2026 悲伤的乔治。
