```
import java.time.Instant
import java.time.LocalDate

data class Sprint(
    val id: String,
    val template: TemplateRef,
    val name: String,
    val status: Status = Status.IN_PROGRESS,

    // Timeline real de execução
    val startDate: LocalDate,
    val currentDayNumber: Int = 1,
    val totalDays: Int,

    // Estrutura copiada do template no momento da criação
    val blocks: List<Block> = emptyList(),

    val createdAt: Instant,
    val completedAt: Instant? = null
) {
    data class TemplateRef(
        val templateId: String,
        val templateVersion: Int? = null, // opcional, útil para auditoria
        val templateName: String
    )
}

enum class Status {
    IN_PROGRESS,
    PAUSED,
    COMPLETED,
    CANCELLED
}

data class Block(
    val id: String,
    val templateBlockId: String? = null,
    val title: String,
    val startDay: Int,
    val endDay: Int,
    val days: List<Day> = emptyList()
)

data class Day(
    val id: String,
    val dayNumber: Int,
    val date: LocalDate? = null, // opcional se quiser materializar dia->data
    val status: DayStatus = DayStatus.PENDING,
    val goals: List<Goal> = emptyList(),
    val scheduledGoals: List<ScheduledGoal> = emptyList()
)

enum class DayStatus {
    PENDING,
    IN_PROGRESS,
    DONE,
    SKIPPED
}

open class Goal(
    open val id: String,
    open val templateGoalId: String? = null,
    open val title: String,
    open val categoryId: String? = null,

    // Estado real da execução
    open val isChecked: Boolean = false,
    open val checkedAt: Instant? = null,
    open val note: String? = null
)

data class ScheduledGoal(
    override val id: String,
    override val templateGoalId: String? = null,
    override val title: String,
    val startMinute: Int,
    val endMinute: Int,
    override val categoryId: String? = null,
    override val isChecked: Boolean = false,
    override val checkedAt: Instant? = null,
    override val note: String? = null
) : Goal(
    id = id,
    templateGoalId = templateGoalId,
    title = title,
    categoryId = categoryId,
    isChecked = isChecked,
    checkedAt = checkedAt,
    note = note
)
```