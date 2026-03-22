```
import java.time.LocalDate
import java.time.YearMonth

data class Calendar(
    val month: Month,
    val interaction: Interaction = Interaction()
) {
    data class Interaction(
        val selectedDate: LocalDate? = null,
        val selectedSlotId: String? = null,
        val isLoading: Boolean = false,
        val errorMessage: String? = null
    )
}

data class Month(
    val value: YearMonth,                      // ex: 2026-03
    val startDate: LocalDate,                  // first day shown in month view grid
    val endDate: LocalDate,                    // last day shown in month view grid
    val slots: List<SprintSlot> = emptyList() // usually 4-6 slots/weeks in UI
)

data class SprintSlot(
    val id: String,                            // slot id for UI selection
    val startDate: LocalDate,
    val endDate: LocalDate,
    val sprint: SprintCard
)

sealed interface SprintCard {
    val status: SprintStatus
    val name: String
    val startDate: LocalDate
    val endDate: LocalDate
}

data class ClosedSprintCard(
    val id: String,                            // persisted sprint id
    override val name: String,
    override val startDate: LocalDate,
    override val endDate: LocalDate
) : SprintCard {
    override val status: SprintStatus = SprintStatus.CLOSED
}

data class CurrentSprintCard(
    val id: String,                            // persisted sprint id
    override val name: String,
    override val startDate: LocalDate,
    override val endDate: LocalDate,
    val currentDayNumber: Int,
    val totalDays: Int
) : SprintCard {
    override val status: SprintStatus = SprintStatus.CURRENT
}

data class PlannedSprintCard(
    val id: String?,                           // null when hollow
    override val name: String,
    override val startDate: LocalDate,
    override val endDate: LocalDate,
    val kind: PlannedKind
) : SprintCard {
    override val status: SprintStatus = SprintStatus.PLANNED
}

enum class SprintStatus {
    CLOSED,
    CURRENT,
    PLANNED
}

enum class PlannedKind {
    HOLLOW,      // visual-only projection, not persisted
    REGISTERED   // planned sprint saved in DB
}
```

