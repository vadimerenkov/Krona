package vadimerenkov.krona.core.presentation.subscriptions

import vadimerenkov.krona.core.domain.Subscription

data class SubscriptionsState(
	val subscriptions: List<Subscription> = emptyList()
)
