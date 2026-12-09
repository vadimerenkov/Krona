package vadimerenkov.krona.core.presentation.edit_subscription

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import vadimerenkov.krona.core.domain.TransactionsRepository

class EditSubscriptionViewModel(
	id: Long,
	private val transactionsRepository: TransactionsRepository
): ViewModel() {

	var state by mutableStateOf(EditSubscriptionState())

	init {
		viewModelScope.launch {
			val subscription = transactionsRepository.getSubscriptionById(id)
			val accounts = transactionsRepository.getAccounts().first()
			val categories = transactionsRepository.getCategories().first()
			val account = subscription?.account ?: transactionsRepository.getDefaultAccount()
			if (subscription != null) {
				val nameState = TextFieldState(subscription.name)
				val period = subscription.period
				val timesState = TextFieldState(subscription.times.toString())
				val amountState = TextFieldState(subscription.amount.toString())
				val initialDate = subscription.initialDate.toLocalDate()
				val initialTime = subscription.initialDate.toLocalTime()
				val category = subscription.category
				state = state.copy(
					nameState = nameState,
					period = period,
					timesState = timesState,
					amountState = amountState,
					account = account,
					initialDate = initialDate,
					initialTime = initialTime,
					allAccounts = accounts,
					category = category,
					allCategories = categories
				)
			}
		}
	}

	fun onAction() {

	}
}