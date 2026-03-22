package com.easyroutine.calendar.model

import java.time.LocalDate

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
