package com.umc.lpk6c.ui.theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val PbpColors=darkColorScheme(primary=Color(0xFF89BEFF),onPrimary=Color(0xFF092046),background=Color(0xFF0D1729),onBackground=Color(0xFFEAF2FF),surface=Color(0xFF15243B),onSurface=Color(0xFFEAF2FF))
@Composable fun PbpTheme(content:@Composable ()->Unit){MaterialTheme(colorScheme=PbpColors,content=content)}
