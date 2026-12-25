/*
 * Copyright 2026 GhostWeb Enterprise
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.core.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Shared dark Liquid Glass container for GhostWeb surfaces.
 *
 * The surface deliberately uses translucent fills and a restrained edge highlight.
 * It does not own click handling, state, or accessibility semantics; callers provide those.
 */
object PhotonGlassTokens {
  val Background = Color(0xFF090B12)
  val Surface = Color(0xB8171C2A)
  val SurfaceElevated = Color(0xD01C2333)
  val Edge = Color(0x38DCE7FF)
  val Glow = Color(0x1F8A9CFF)
  val Accent = Color(0xFF9AAEFF)
  val TextPrimary = Color(0xFFF2F5FF)
  val TextSecondary = Color(0xFFA8B1C4)
}

@Composable
fun PhotonGlassCard(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 22.dp,
  elevated: Boolean = false,
  content: @Composable BoxScope.() -> Unit
) {
  val shape = RoundedCornerShape(cornerRadius)
  val fill = if (elevated) PhotonGlassTokens.SurfaceElevated else PhotonGlassTokens.Surface

  Box(
    modifier = modifier
      .then(Modifier.shadow(
        elevation = if (elevated) 12.dp else 6.dp,
        shape = shape,
        ambientColor = PhotonGlassTokens.Glow,
        spotColor = PhotonGlassTokens.Glow
      ))
      .clip(shape)
      .background(
        brush = Brush.verticalGradient(
          colors = listOf(
            fill.copy(alpha = if (elevated) 0.88f else 0.78f),
            fill.copy(alpha = if (elevated) 0.72f else 0.64f)
          )
        )
      )
      .border(1.dp, PhotonGlassTokens.Edge, shape),
    content = content
  )
}
