package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BlushDeep
import com.example.ui.theme.BlushRose
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.LavenderDeep
import com.example.ui.theme.LavenderMist
import com.example.ui.theme.MarigoldSoft
import com.example.ui.theme.MarigoldWarm
import com.example.ui.theme.SoftGoldBorder
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/**
 * Custom Mughal scalloped royal arch shape for bride and groom portraits.
 */
class MughalArchShape : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val w = size.width
        val h = size.height
        val archSpringY = h * 0.34f
        val path = Path().apply {
            moveTo(0f, h)
            lineTo(0f, archSpringY)
            // Left scalloped curve sweeping up to pointed royal apex
            cubicTo(
                w * 0.02f, h * 0.16f,
                w * 0.18f, h * 0.13f,
                w * 0.34f, h * 0.08f,
            )
            quadraticTo(w * 0.46f, h * 0.04f, w * 0.5f, 0f)
            // Right mirrored sweep
            quadraticTo(w * 0.54f, h * 0.04f, w * 0.66f, h * 0.08f)
            cubicTo(
                w * 0.82f, h * 0.13f,
                w * 0.98f, h * 0.16f,
                w, archSpringY,
            )
            lineTo(w, h)
            close()
        }
        return Outline.Generic(path)
    }
}

/**
 * Coil-backed image loader supporting both bundled drawable resources
 * and optional HTTPS URL overrides from WeddingConfig.
 */
@Composable
fun WeddingAsyncImage(
    @DrawableRes resId: Int,
    overrideUrl: String?,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    alignment: Alignment = Alignment.Center,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(resId)
    } else {
        null
    }
    val model: Any = overrideUrl?.takeIf { it.isNotBlank() } ?: resId
    AsyncImage(
        model = model,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        alignment = alignment,
        modifier = modifier,
    )
}

/**
 * Delicate slowly rotating Indian mandala watermark rendered cleanly on Canvas.
 */
@Composable
fun RotatingMandalaWatermark(
    modifier: Modifier = Modifier,
    primaryColor: Color = ChampagneGold,
    secondaryColor: Color = LavenderDeep,
    alpha: Float = 0.16f,
    durationMs: Int = 65000,
) {
    val transition = rememberInfiniteTransition(label = "mandala_spin")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMs, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "mandala_angle",
    )

    Canvas(modifier = modifier) {
        val radius = size.minDimension / 2f
        val center = Offset(size.width / 2f, size.height / 2f)
        rotate(degrees = angle, pivot = center) {
            drawMandala(center, radius, primaryColor.copy(alpha = alpha), secondaryColor.copy(alpha = alpha * 0.7f))
        }
    }
}

private fun DrawScope.drawMandala(
    center: Offset,
    radius: Float,
    gold: Color,
    lavender: Color,
) {
    val strokeThin = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round)
    val strokeMed = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)

    drawCircle(gold, radius = radius * 0.96f, center = center, style = strokeThin)
    drawCircle(lavender, radius = radius * 0.88f, center = center, style = strokeThin)
    drawCircle(gold, radius = radius * 0.68f, center = center, style = strokeMed)
    drawCircle(lavender, radius = radius * 0.44f, center = center, style = strokeThin)
    drawCircle(gold, radius = radius * 0.16f, center = center, style = strokeMed)

    // Outer 16 scalloped lotus petals
    val outerPetals = 16
    for (i in 0 until outerPetals) {
        val theta = (i * 360f / outerPetals) * (PI / 180.0)
        val innerR = radius * 0.68f
        val tipR = radius * 0.96f
        val leftAngle = theta - 0.14
        val rightAngle = theta + 0.14
        val path = Path().apply {
            moveTo(
                center.x + (innerR * cos(leftAngle)).toFloat(),
                center.y + (innerR * sin(leftAngle)).toFloat(),
            )
            quadraticTo(
                center.x + ((tipR * 1.02f) * cos(theta)).toFloat(),
                center.y + ((tipR * 1.02f) * sin(theta)).toFloat(),
                center.x + (innerR * cos(rightAngle)).toFloat(),
                center.y + (innerR * sin(rightAngle)).toFloat(),
            )
        }
        drawPath(path, color = gold, style = strokeThin)

        // Small gold dot inside each petal
        drawCircle(
            color = gold,
            radius = 2.2.dp.toPx(),
            center = Offset(
                center.x + (radius * 0.81f * cos(theta)).toFloat(),
                center.y + (radius * 0.81f * sin(theta)).toFloat(),
            ),
        )
    }

    // Inner 12 teardrop petals
    val innerPetals = 12
    for (i in 0 until innerPetals) {
        val theta = (i * 360f / innerPetals) * (PI / 180.0)
        val startR = radius * 0.18f
        val midR = radius * 0.44f
        val tipR = radius * 0.65f
        val path = Path().apply {
            moveTo(
                center.x + (startR * cos(theta)).toFloat(),
                center.y + (startR * sin(theta)).toFloat(),
            )
            quadraticTo(
                center.x + (midR * cos(theta - 0.16)).toFloat(),
                center.y + (midR * sin(theta - 0.16)).toFloat(),
                center.x + (tipR * cos(theta)).toFloat(),
                center.y + (tipR * sin(theta)).toFloat(),
            )
            quadraticTo(
                center.x + (midR * cos(theta + 0.16)).toFloat(),
                center.y + (midR * sin(theta + 0.16)).toFloat(),
                center.x + (startR * cos(theta)).toFloat(),
                center.y + (startR * sin(theta)).toFloat(),
            )
        }
        drawPath(path, color = if (i % 2 == 0) gold else lavender, style = strokeThin)
    }
}

private data class PetalSpec(
    val xFraction: Float,
    val speed: Float,
    val driftAmp: Float,
    val driftFreq: Float,
    val phaseOffset: Float,
    val sizeDp: Float,
    val rotationSpeed: Float,
    val colorIndex: Int,
)

/**
 * Ambient floating rose, marigold, and soft lavender petals drifting gracefully.
 */
@Composable
fun FloatingPetalsOverlay(
    modifier: Modifier = Modifier,
    petalCount: Int = 18,
) {
    val petals = remember(petalCount) {
        val rng = Random(27012027)
        List(petalCount) {
            PetalSpec(
                xFraction = rng.nextFloat(),
                speed = 0.08f + rng.nextFloat() * 0.11f,
                driftAmp = 0.03f + rng.nextFloat() * 0.05f,
                driftFreq = 0.8f + rng.nextFloat() * 1.4f,
                phaseOffset = rng.nextFloat(),
                sizeDp = 7f + rng.nextFloat() * 8f,
                rotationSpeed = if (rng.nextBoolean()) 1f else -1f,
                colorIndex = rng.nextInt(4),
            )
        }
    }

    val colors = remember {
        listOf(
            BlushRose.copy(alpha = 0.62f),
            BlushDeep.copy(alpha = 0.42f),
            LavenderMist.copy(alpha = 0.58f),
            MarigoldSoft.copy(alpha = 0.62f),
        )
    }

    val transition = rememberInfiniteTransition(label = "petals_flow")
    val clock by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "petals_clock",
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        petals.forEach { p ->
            val progress = (clock * (p.speed * 10f) + p.phaseOffset) % 1f
            val y = -40f + progress * (h + 80f)
            val sway = sin((progress * 2f * PI * p.driftFreq).toDouble()).toFloat() * p.driftAmp * w
            val x = (p.xFraction * w + sway).coerceIn(0f, w)
            val rot = (progress * 360f * p.rotationSpeed)
            val sz = p.sizeDp.dp.toPx()

            withTransform({
                translate(left = x, top = y)
                rotate(degrees = rot, pivot = Offset.Zero)
            }) {
                val petalPath = Path().apply {
                    moveTo(0f, -sz)
                    cubicTo(sz * 0.9f, -sz * 0.5f, sz * 0.8f, sz * 0.7f, 0f, sz)
                    cubicTo(-sz * 0.8f, sz * 0.7f, -sz * 0.9f, -sz * 0.5f, 0f, -sz)
                    close()
                }
                drawPath(petalPath, color = colors[p.colorIndex])
            }
        }
    }
}

/**
 * Ornate gold foil horizontal divider with central diamond-lotus ornament.
 */
@Composable
fun OrnateGoldDivider(
    modifier: Modifier = Modifier,
    color: Color = ChampagneGold,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(22.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cy = size.height / 2f
            val cx = size.width / 2f
            val pad = size.width * 0.08f
            val gap = 28.dp.toPx()

            drawLine(
                color = color.copy(alpha = 0.55f),
                start = Offset(pad, cy),
                end = Offset(cx - gap, cy),
                strokeWidth = 1.2.dp.toPx(),
                cap = StrokeCap.Round,
            )
            drawLine(
                color = color.copy(alpha = 0.55f),
                start = Offset(cx + gap, cy),
                end = Offset(size.width - pad, cy),
                strokeWidth = 1.2.dp.toPx(),
                cap = StrokeCap.Round,
            )

            // Center diamond + lotus petals
            val d = 6.dp.toPx()
            val diamond = Path().apply {
                moveTo(cx, cy - d)
                lineTo(cx + d, cy)
                lineTo(cx, cy + d)
                lineTo(cx - d, cy)
                close()
            }
            drawPath(diamond, color = color)

            drawCircle(color.copy(alpha = 0.85f), radius = 2.6.dp.toPx(), center = Offset(cx - 15.dp.toPx(), cy))
            drawCircle(color.copy(alpha = 0.85f), radius = 2.6.dp.toPx(), center = Offset(cx + 15.dp.toPx(), cy))
        }
    }
}

/**
 * Hanging traditional Indian floral toran garland drawn with marigolds, blush roses & jasmine strings.
 */
@Composable
fun FloralGarlandTop(
    modifier: Modifier = Modifier,
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
    ) {
        val w = size.width
        val loops = 5
        val loopW = w / loops
        for (i in 0 until loops) {
            val x0 = i * loopW
            val x1 = (i + 1) * loopW
            val midX = (x0 + x1) / 2f
            val sagY = 38.dp.toPx()

            // Delicate jasmine/gold cord
            val cord = Path().apply {
                moveTo(x0, 6.dp.toPx())
                quadraticTo(midX, sagY, x1, 6.dp.toPx())
            }
            drawPath(cord, color = SoftGoldBorder.copy(alpha = 0.85f), style = Stroke(width = 1.6.dp.toPx()))

            // Flowers strung along the curve
            val count = 7
            for (k in 0..count) {
                val t = k.toFloat() / count
                val inv = 1f - t
                val fx = inv * inv * x0 + 2 * inv * t * midX + t * t * x1
                val fy = inv * inv * 6.dp.toPx() + 2 * inv * t * sagY + t * t * 6.dp.toPx()
                val flowerColor = when (k % 3) {
                    0 -> MarigoldWarm
                    1 -> BlushRose
                    else -> Color(0xFFFFFBF4)
                }
                drawCircle(flowerColor, radius = if (k == count / 2) 6.dp.toPx() else 4.2.dp.toPx(), center = Offset(fx, fy))
                drawCircle(AntiqueGold.copy(alpha = 0.45f), radius = 1.5.dp.toPx(), center = Offset(fx, fy))
            }

            // Hanging tassel bell at each meeting point
            if (i > 0) {
                drawLine(
                    color = ChampagneGold,
                    start = Offset(x0, 6.dp.toPx()),
                    end = Offset(x0, 48.dp.toPx()),
                    strokeWidth = 1.2.dp.toPx(),
                )
                drawCircle(MarigoldWarm, radius = 4.5.dp.toPx(), center = Offset(x0, 46.dp.toPx()))
                drawCircle(BlushDeep.copy(alpha = 0.8f), radius = 3.2.dp.toPx(), center = Offset(x0, 54.dp.toPx()))
            }
        }
    }
}

/**
 * Corner gold filigree frame accents for royal invitation cards.
 */
@Composable
fun GoldCornerFiligree(
    modifier: Modifier = Modifier,
    color: Color = SoftGoldBorder,
    cornerSize: Dp = 26.dp,
) {
    Canvas(modifier = modifier) {
        val c = cornerSize.toPx()
        val inset = 8.dp.toPx()
        val stroke = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round)

        fun drawCorner(x: Float, y: Float, dx: Float, dy: Float) {
            val p = Path().apply {
                moveTo(x, y + dy * c)
                lineTo(x, y)
                lineTo(x + dx * c, y)
            }
            drawPath(p, color = color, style = stroke)
            drawCircle(
                color = color,
                radius = 2.2.dp.toPx(),
                center = Offset(x + dx * 6.dp.toPx(), y + dy * 6.dp.toPx()),
            )
        }

        drawCorner(inset, inset, 1f, 1f)
        drawCorner(size.width - inset, inset, -1f, 1f)
        drawCorner(inset, size.height - inset, 1f, -1f)
        drawCorner(size.width - inset, size.height - inset, -1f, -1f)
    }
}

/**
 * Animated golden equalizer bars for the floating music pill.
 */
@Composable
fun SoundWaveBars(
    isPlaying: Boolean,
    color: Color = AntiqueGold,
    modifier: Modifier = Modifier,
) {
    val transition = rememberInfiniteTransition(label = "wave")
    val b1 by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(420), RepeatMode.Reverse),
        label = "b1",
    )
    val b2 by transition.animateFloat(
        initialValue = 0.9f,
        targetValue = 0.3f,
        animationSpec = infiniteRepeatable(tween(520), RepeatMode.Reverse),
        label = "b2",
    )
    val b3 by transition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(tween(370), RepeatMode.Reverse),
        label = "b3",
    )

    Row(
        modifier = modifier
            .width(18.dp)
            .height(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        listOf(if (isPlaying) b1 else 0.3f, if (isPlaying) b2 else 0.55f, if (isPlaying) b3 else 0.3f).forEach { frac ->
            Canvas(
                modifier = Modifier
                    .weight(1f)
                    .height(16.dp)
                    .padding(horizontal = 1.dp),
            ) {
                val barH = size.height * frac
                drawLine(
                    color = color,
                    start = Offset(size.width / 2f, (size.height - barH) / 2f),
                    end = Offset(size.width / 2f, (size.height + barH) / 2f),
                    strokeWidth = 2.2.dp.toPx(),
                    cap = StrokeCap.Round,
                )
            }
        }
    }
}
