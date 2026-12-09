package vadimerenkov.krona.core.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import vadimerenkov.krona.core.domain.Account
import java.text.NumberFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListOfAccountsBox(
	expanded: Boolean,
	onExpandedChange: (Boolean) -> Unit,
	chosenAccount: Account?,
	onAccountClick: (Account) -> Unit,
	accounts: List<Account>,
) {
	val formatter = remember { NumberFormat.getInstance() }
	formatter.maximumFractionDigits = 2
	formatter.minimumFractionDigits = 2

	ExposedDropdownMenuBox(
		expanded = expanded,
		onExpandedChange = onExpandedChange
	) {
		TextField(
			value = if (chosenAccount != null) {
				"${chosenAccount.name} (${formatter.format(chosenAccount.amount)} ${chosenAccount.currency.symbol})"
			} else "",
			onValueChange = {},
			readOnly = true,
			trailingIcon = {
				Icon(
					imageVector = Icons.Default.ArrowDropDown,
					contentDescription = null
				)
			},
			modifier = Modifier
				.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
		)
		ExposedDropdownMenu(
			expanded = expanded,
			onDismissRequest = { onExpandedChange(false) }
		) {
			accounts.forEach { account ->
				DropdownMenuItem(
					text = {
						Row(
							verticalAlignment = Alignment.CenterVertically,
							horizontalArrangement = Arrangement.spacedBy(16.dp)
						) {

							Text(
								text = account.name
							)
							Text(
								text = "${formatter.format(account.amount)} ${account.currency.symbol}",
								fontWeight = FontWeight.Bold,
								color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
							)
						}
					},
					onClick = {
						onAccountClick(account)
						onExpandedChange(false)
					}
				)
			}
		}
	}
}