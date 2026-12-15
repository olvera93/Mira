package com.olvera.mira.domain.model

data class Mission(
    val id: String,
    val dayNumber: Int,
    val title: String,
    val hook: String,
    val instructions: String,
    val technique: String,
    val durationMinutes: Int,
    val lesson: Lesson,
    val overlay: CameraOverlay,
    val selfCheck: List<String>,
    /** Visual anchor for the mission until real imagery is added. */
    val emoji: String,
    /** Badge earned when the mission is completed. */
    val badgeName: String,
    /** Encouraging feedback shown on the result screen. */
    val feedback: String,
    val points: Int = DEFAULT_POINTS
) {
    companion object {
        const val DEFAULT_POINTS = 100
    }
}

/** Short teaching card shown before the user goes out to shoot. */
data class Lesson(
    val title: String,
    val explanation: String,
    val keyPoints: List<String>,
    val proTip: String
)

/** Guide drawn on top of the viewfinder to support the mission's technique. */
enum class CameraOverlay {
    NONE,
    RULE_OF_THIRDS,
    SYMMETRY
}
