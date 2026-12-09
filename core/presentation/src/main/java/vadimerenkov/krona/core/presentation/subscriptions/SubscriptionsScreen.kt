package vadimerenkov.krona.core.presentation.subscriptions

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import org.koin.compose.viewmodel.koinViewModel
import vadimerenkov.krona.core.presentation.R

@Composable
fun SubscriptionsScreen(
	viewModel: SubscriptionsViewModel = koinViewModel()
) {
	SubscriptionsRoot(
		state = viewModel.state,
		onAction = { action ->
			when (action) {
				SubscriptionsAction.OnNewSubscriptionClick -> TODO()
			}
		}
	)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SubscriptionsRoot(
	state: SubscriptionsState,
	onAction: (SubscriptionsAction) -> Unit
) {
	Scaffold(
		topBar = {
			TopAppBar(
				title = {
					Text(
						text = stringResource(R.string.subscriptions)
					)
				},
				colors = TopAppBarDefaults.topAppBarColors(
					containerColor = MaterialTheme.colorScheme.primaryContainer
				)
			)
		},
		floatingActionButton = {
			FloatingActionButton(
				onClick = {
					onAction(SubscriptionsAction.OnNewSubscriptionClick)
				}
			) {
				Icon(
					imageVector = Icons.Default.Add,
					contentDescription = stringResource(R.string.new_subscription)
				)
			}
		}
	) { innerPadding ->
		LazyColumn(
			modifier = Modifier
				.padding(innerPadding)
		) {
			items(
				items = state.subscriptions,
				key = { it.id }
			) { subscription ->

			}
		}
	}
}