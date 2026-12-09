package vadimerenkov.krona.core.presentation.edit_subscription

import vadimerenkov.krona.core.domain.Account
import vadimerenkov.krona.core.domain.Category

sealed interface EditSubscriptionAction {
	data class ChangeAccount(val account: Account): EditSubscriptionAction
	data class ChangeCategory(val category: Category): EditSubscriptionAction
}