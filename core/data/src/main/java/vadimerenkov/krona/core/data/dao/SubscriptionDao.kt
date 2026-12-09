package vadimerenkov.krona.core.data.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
import vadimerenkov.krona.core.data.entities.SubscriptionData

@Dao
interface SubscriptionDao {

	@Upsert
	suspend fun saveSubscription(subscription: SubscriptionData)

	@Query("SELECT * FROM subscriptiondata")
	fun getAllSubscriptions(): Flow<List<SubscriptionData>>
}