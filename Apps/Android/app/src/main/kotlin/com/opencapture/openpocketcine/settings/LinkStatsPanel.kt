package com.opencapture.openpocketcine.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.opencapture.monitorui.MonitorDesign
import com.opencapture.openpocketcine.AppModel
import com.opencapture.openpocketcine.LiveType
import com.opencapture.openpocketcine.panelGlass

/**
 * 链路指标显示偏好面板：控制监看界面顶部右侧是否显示实时码率 / 帧率 / 健康度。
 *
 * 该读数只在非清屏（LIVE）状态出现，清屏（CLEAN）时自动隐藏，与本开关无关。
 */
@Composable
fun LinkStatsPanel(model: AppModel, onClose: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(MonitorDesign.background.copy(alpha = 0.72f)),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.6f)
                .panelGlass(RoundedCornerShape(MonitorDesign.CORNER_RADIUS_DP.dp))
                .padding(16.dp),
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("链路指标", style = LiveType.display(18f), color = MonitorDesign.text)
                PanelCloseButton(onClick = onClose)
            }
            Spacer(Modifier.height(6.dp))
            Text(
                "在监看界面顶部右侧显示实时码率、帧率与链路健康度；仅在非清屏状态显示，清屏时自动隐藏。",
                style = LiveType.text(13f),
                color = MonitorDesign.muted,
            )
            Spacer(Modifier.height(12.dp))

            Row(
                Modifier
                    .fillMaxWidth()
                    .panelGlass(RoundedCornerShape(MonitorDesign.CORNER_RADIUS_DP.dp))
                    .settingsClickable(Role.Button) {
                        model.updateLinkStatsEnabled(!model.linkStatsEnabled)
                    }
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text("显示链路指标", style = LiveType.display(15f), color = MonitorDesign.text)
                    Text(
                        "码率 / 帧率 / 健康度",
                        style = LiveType.text(12f),
                        color = MonitorDesign.muted,
                    )
                }
                Text(
                    if (model.linkStatsEnabled) "开" else "关",
                    style = LiveType.text(15f),
                    color = if (model.linkStatsEnabled) MonitorDesign.accent else MonitorDesign.muted,
                )
            }
        }
    }
}
