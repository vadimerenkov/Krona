package vadimerenkov.krona.core.presentation.total_balance

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import vadimerenkov.krona.core.domain.StatisticsRepository

class TotalBalanceViewModel(
	private val statisticsRepository: StatisticsRepository
): ViewModel() {

	var state by mutableStateOf(TotalBalanceState())

	init {
		viewModelScope.launch {
			val stats = statisticsRepository.getTotalBalanceStats()
			val currencyStats = statisticsRepository.getTotalBalanceCurrencyStats()
			state = state.copy(totalStats = stats, totalCurrencyStats = currencyStats)
		}
	}
}