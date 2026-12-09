package vadimerenkov.krona.core.presentation.subscriptions

sealed interface SubscriptionsAction {
	data object OnNewSubscriptionClick: SubscriptionsAction
}