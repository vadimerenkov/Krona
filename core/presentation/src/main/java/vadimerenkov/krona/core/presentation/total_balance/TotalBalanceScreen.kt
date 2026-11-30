package vadimerenkov.krona.core.presentation.total_balance

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.patrykandpatrick.vico.compose.common.Fill
import com.patrykandpatrick.vico.compose.common.component.TextComponent
import com.patrykandpatrick.vico.compose.pie.PieChart
import com.patrykandpatrick.vico.compose.pie.PieChartHost
import com.patrykandpatrick.vico.compose.pie.PieSize
import com.patrykandpatrick.vico.compose.pie.data.PieChartModelProducer
import com.patrykandpatrick.vico.compose.pie.data.PieValueFormatter
import com.patrykandpatrick.vico.compose.pie.data.pieModel
import com.patrykandpatrick.vico.compose.pie.rememberPieChart
import org.koin.compose.viewmodel.koinViewModel
import vadimerenkov.krona.core.presentation.util.palette

@Composable
fun TotalBalanceScreen(
	viewModel: TotalBalanceViewModel = koinViewModel()
) {
	TotalBalanceRoot(
		state = viewModel.state
	)
}

@Composable
private fun TotalBalanceRoot(
	state: TotalBalanceState
) {
	val modelProducer = remember { PieChartModelProducer() }
	val currencyModelProducer = remember { PieChartModelProducer() }

	LaunchedEffect(state.totalStats) {
		modelProducer.runTransaction {
			pieModel {
				if (state.totalStats.values.isEmpty()) {
					series(0.0)
				} else {
					series(state.totalStats.values)
				}
			}
		}
	}

	LaunchedEffect(state.totalCurrencyStats) {
		currencyModelProducer.runTransaction {
			pieModel {
				if (state.totalCurrencyStats.values.isEmpty()) {
					series(0.0)
				} else {
					series(state.totalCurrencyStats.values)
				}
			}
		}
	}

	Scaffold() { innerPadding ->
		Column(
			modifier = Modifier
				.padding(innerPadding)
		) {
			PieChartHost(
				chart = rememberPieChart(
					sliceProvider = PieChart.SliceProvider.series(
						palette.map { color ->
							PieChart.Slice(
								fill = Fill(color),
								label = PieChart.SliceLabel.Outside(
									textComponent = TextComponent(
										textStyle = TextStyle(MaterialTheme.colorScheme.onBackground),
									),
									lineColor = MaterialTheme.colorScheme.onBackground
								)
							)
						}
					),
					innerSize = PieSize.Inner.fixed(64.dp),
					spacing = 4.dp,
					valueFormatter = PieValueFormatter { _, value, _ ->
						state.totalStats.filterValues { it.toFloat() == value }.keys.firstOrNull()?.name ?: ""
					}
				),
				chartAreaHeight = 128.dp,
				modelProducer = modelProducer
			)
			PieChartHost(
				chart = rememberPieChart(
					sliceProvider = PieChart.SliceProvider.series(
						palette.map { color ->
							PieChart.Slice(
								fill = Fill(color),
								label = PieChart.SliceLabel.Outside(
									textComponent = TextComponent(
										textStyle = TextStyle(MaterialTheme.colorScheme.onBackground),
									),
									lineColor = MaterialTheme.colorScheme.onBackground
								)
							)
						}
					),
					innerSize = PieSize.Inner.fixed(64.dp),
					spacing = 4.dp,
					valueFormatter = PieValueFormatter { _, value, _ ->
						state.totalCurrencyStats.filterValues { it.toFloat() == value }.keys.firstOrNull()?.currencyCode ?: ""
					}
				),
				chartAreaHeight = 128.dp,
				modelProducer = currencyModelProducer
			)
		}
	}
}