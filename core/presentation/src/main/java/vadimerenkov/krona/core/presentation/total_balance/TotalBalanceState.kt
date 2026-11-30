package vadimerenkov.krona.core.presentation.total_balance

import vadimerenkov.krona.core.domain.Account
import java.util.Currency


data class TotalBalanceState(
	val totalStats: Map<Account, Double> = mapOf(),
	val totalCurrencyStats: Map<Currency, Double> = mapOf()
)
