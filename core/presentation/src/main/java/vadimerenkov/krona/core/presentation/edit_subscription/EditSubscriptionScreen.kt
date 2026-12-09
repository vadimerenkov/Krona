package vadimerenkov.krona.core.presentation.edit_subscription

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import org.koin.compose.viewmodel.koinViewModel
import vadimerenkov.krona.core.presentation.R
import vadimerenkov.krona.core.presentation.categories_list.CategoriesList
import vadimerenkov.krona.core.presentation.components.ListOfAccountsBox
import vadimerenkov.krona.core.presentation.theme.KronaTheme
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@Composable
fun EditSubscriptionScreen(
	viewModel: EditSubscriptionViewModel = koinViewModel()
) {

}

@Composable
private fun EditSubscriptionRoot(
	state: EditSubscriptionState,
	onAction: (EditSubscriptionAction) -> Unit
) {
	var categoryDialogOpen by remember { mutableStateOf(false) }
	var dateDialogOpen by remember { mutableStateOf(false) }
	var timeDialogOpen by remember { mutableStateOf(false) }

	if (categoryDialogOpen) {
		Dialog(
			onDismissRequest = { categoryDialogOpen = false }
		) {
			Box(
				modifier = Modifier
					.background(MaterialTheme.colorScheme.background)
			) {
				CategoriesList(
					categories = state.allCategories,
					disabledCategories = emptyList(),
					onClick = { category ->
						onAction(EditSubscriptionAction.ChangeCategory(category))
						categoryDialogOpen = false
					}
				)
			}
		}
	}

	Scaffold() { innerPadding ->
		Column(
			verticalArrangement = Arrangement.spacedBy(16.dp),
			modifier = Modifier
				.padding(innerPadding)
				.padding(16.dp)
		) {
			TextField(
				state = state.nameState,
				label = {
					Text(
						text = stringResource(R.string.subscription_name)
					)
				}
			)
			TextField(
				state = state.amountState,
				label = {
					Text(
						text = stringResource(R.string.subscription_amount)
					)
				},
				placeholder = {
					Text(
						text = "0.0"
					)
				}
			)
			Row(
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Text(
					text = stringResource(R.string.account),
					fontSize = 18.sp
				)
				var expanded by remember { mutableStateOf(false) }
				ListOfAccountsBox(
					expanded = expanded,
					onExpandedChange = { expanded = it },
					chosenAccount = state.account,
					accounts = state.allAccounts,
					onAccountClick = { account ->
						onAction(EditSubscriptionAction.ChangeAccount(account))
					}
				)
			}
			Row(
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Text(
					text = stringResource(R.string.category),
					fontSize = 18.sp
				)
				OutlinedButton(
					onClick = {
						categoryDialogOpen = true
					}
				) {
					Text(
						text = state.category?.name ?: stringResource(R.string.no_category)
					)
				}
			}
			val dateFormatter = remember { DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT) }
			Row(
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Text(
					text = stringResource(R.string.date),
					fontSize = 18.sp
				)
				OutlinedButton(
					onClick = { dateDialogOpen = true }
				) {
					Text(
						text = state.initialDate.format(dateFormatter)
					)
				}
			}

			val timeFormatter = remember { DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT) }
			Row(
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Text(
					text = stringResource(R.string.time),
					fontSize = 18.sp
				)
				OutlinedButton(
					onClick = { timeDialogOpen = true }
				) {
					Text(
						text = state.initialTime.format(timeFormatter)
					)
				}
			}
		}
	}
}

@Preview
@Composable
private fun EditSubscriptionPreview() {
	KronaTheme {
		EditSubscriptionRoot(
			state = EditSubscriptionState(),
			onAction = {}
		)
	}
}