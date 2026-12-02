package vadimerenkov.krona.core.domain

import kotlinx.coroutines.flow.Flow
import java.time.ZonedDateTime
import java.util.Currency

interface StatisticsRepository {

	suspend fun get6MonthsStatsForTransaction(transaction: Transaction): List<Double>
	fun getMonthStatsForAllCategories(): Flow<Map<Category?, Double>>
	suspend fun getMonthStatsForCategory(monthStart: ZonedDateTime, monthEnd: ZonedDateTime, parentCategoryId: Long?): Map<Category?, List<Transaction>>
	suspend fun getIncomeMonthStatsForCategory(monthStart: ZonedDateTime, monthEnd: ZonedDateTime, parentCategoryId: Long?): Map<Category?, List<Transaction>>
	suspend fun getTotalBalanceStats(): Map<Account, Double>
	suspend fun getTotalBalanceCurrencyStats(): Map<Currency, Double>
	suspend fun getTotalMonthSpending(monthStart: ZonedDateTime, monthEnd: ZonedDateTime, isIncome: Boolean): Double
}