package vadimerenkov.krona.core.presentation.subscriptions

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import vadimerenkov.krona.core.domain.TransactionsRepository

class SubscriptionsViewModel(
	private val transactionsRepository: TransactionsRepository
): ViewModel() {

	var state by mutableStateOf(SubscriptionsState())

	init {
		transactionsRepository.getAllSubscriptions()
			.onEach { list ->
				state = state.copy(subscriptions = list)
			}.launchIn(viewModelScope)
	}

	fun onAction(action: SubscriptionsAction) {
		when (action) {
			else -> Unit
		}
	}
}