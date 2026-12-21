package com.qingjizhang.compose.components

/**
 * 底栏惯性拉伸的横纵轴比例。
 * 从 Lumo AppRoot 抽出：速度低通后按同一曲线缩放，负向（下拉）与正向（上推）都收敛在 ±0.2。
 */
internal fun barStretchAxes(s: Float): Pair<Float, Float> {
    val v = s.coerceIn(-0.2f, 0.2f)
    val sx = 1f / (1f - 0.75f * v)
    val sy = 1f - 0.25f * v
    return sx to sy
}
