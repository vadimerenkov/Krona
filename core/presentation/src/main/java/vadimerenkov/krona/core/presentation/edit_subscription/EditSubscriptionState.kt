package vadimerenkov.krona.core.presentation.edit_subscription

import androidx.compose.foundation.text.input.TextFieldState
import vadimerenkov.krona.core.domain.Account
import vadimerenkov.krona.core.domain.Category
import vadimerenkov.krona.core.domain.Period
import java.time.LocalDate
import java.time.LocalTime

data class EditSubscriptionState(
	val nameState: TextFieldState = TextFieldState(),
	val period: Period = Period.MONTH,
	val timesState: TextFieldState = TextFieldState(),
	val amountState: TextFieldState = TextFieldState(),
	val account: Account? = null,
	val allAccounts: List<Account> = emptyList(),
	val category: Category? = null,
	val allCategories: List<Category> = emptyList(),
	val initialDate: LocalDate = LocalDate.now(),
	val initialTime: LocalTime = LocalTime.now()
)
