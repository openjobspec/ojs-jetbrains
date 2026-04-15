package org.openjobspec.jetbrains

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ui.Messages

/**
 * IntelliJ action that opens an OJS Replay Studio session.
 *
 * Registered in plugin.xml under the Tools menu. When triggered,
 * connects to a running OJS Studio instance and opens the replay
 * viewer in an embedded browser panel.
 */
class ReplayAction : AnAction("OJS: Open Replay Studio") {

    companion object {
        const val DEFAULT_STUDIO_URL = "http://localhost:5173"
        const val ACTION_ID = "ojs.studio.replay"
    }

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return

        // P1: prompt for session ID (in production, show a picker)
        val sessionId = Messages.showInputDialog(
            project,
            "Enter replay session ID:",
            "OJS Replay Studio",
            null
        ) ?: return

        // P1: In production, open a JCEF browser panel to the Studio URL
        // with the session pre-loaded.
        val studioUrl = "$DEFAULT_STUDIO_URL?session=$sessionId"
        Messages.showInfoMessage(
            project,
            "Would open Studio at: $studioUrl\n\n(P1 prototype — browser panel not yet implemented)",
            "OJS Replay Studio"
        )
    }

    override fun update(e: AnActionEvent) {
        e.presentation.isEnabledAndVisible = e.project != null
    }
}
