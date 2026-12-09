package vadimerenkov.krona.core.domain

import java.time.ZonedDateTime

data class Subscription(
	val id: Long = 0,
	val name: String,
	val period: Period,
	val times: Int,
	val amount: Double,
	val account: Account,
	val category: Category?,
	val initialDate: ZonedDateTime
)
