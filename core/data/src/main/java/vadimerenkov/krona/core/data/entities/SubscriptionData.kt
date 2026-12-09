package vadimerenkov.krona.core.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import vadimerenkov.krona.core.domain.Period

@Entity
data class SubscriptionData(
	@PrimaryKey(autoGenerate = true) val id: Long = 0,
	val name: String,
	val period: Period,
	val times: Int,
	val amount: Double,
	val accountId: Long,
	val categoryId: Long?,
	val initialDate: Long
)
