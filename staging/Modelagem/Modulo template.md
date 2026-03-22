```
import java.time.Instant

data class Sprint(
    val id: String? = null,
    val name: String = "",
    val status: Status = Status.DRAFT,
    val totalDays: Int = 14,
    val blocks: List<Block> = emptyList(),
    val interaction: Interaction = Interaction()
) {
    data class Interaction(
        val selectedBlockId: String? = null,
        val selectedDayNumber: Int = 1,
        val isSaving: Boolean = false,
        val hasUnsavedChanges: Boolean = false,
        val lastUpdatedAt: Instant? = null,
        val errorMessage: String? = null
    )
}

enum class Status {
    DRAFT,
    SAVED
}

data class Block(
    val id: String,
    val title: String,
    val startDay: Int,
    val endDay: Int,
    val blockGoals: List<Goal> = emptyList(),
    val days: List<Day> = emptyList()
)

open class Goal(
    open val id: String,
    open val title: String,
    open val isCompleted: Boolean = false,
    open val categoryId: String? = null,
    open val current: Int = 0,
    open val target: Int = 1
)

data class ScheduledGoal(
    override val id: String,
    override val title: String,
    val startMinute: Int,
    val endMinute: Int,
    override val isCompleted: Boolean = false,
    override val categoryId: String? = null,
    override val current: Int = 0,
    override val target: Int = 1
) : Goal(
    id = id,
    title = title,
    isCompleted = isCompleted,
    categoryId = categoryId,
    current = current,
    target = target
)

data class Day(
    val dayNumber: Int,
    val goals: List<Goal> = emptyList(),
    val scheduledGoals: List<ScheduledGoal> = emptyList()
)

data class Category(
    val id: String,
    val name: String,
    val emoji: String,
    val colorHex: String? = null,
    val createdAt: Instant? = null
)
```