package com.qrshop.app.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.qrshop.app.R
import com.qrshop.app.domain.model.QrScan
import com.qrshop.app.ui.theme.QrShopTheme
import java.text.DateFormat
import java.util.Date

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onOpenScanner: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HomeContent(
        uiState = uiState,
        onOpenScanner = onOpenScanner,
        modifier = modifier,
    )
}

@Composable
private fun HomeContent(
    uiState: HomeUiState,
    onOpenScanner: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text(stringResource(R.string.home_title)) }) },
    ) { paddingValues ->
        if (uiState.isLoading) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item {
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = onOpenScanner,
                    ) {
                        Icon(Icons.Default.QrCodeScanner, contentDescription = null)
                        Text(
                            text = stringResource(R.string.home_scan_button),
                            modifier = Modifier.padding(start = 8.dp),
                        )
                    }
                }
                item {
                    Text(
                        text = stringResource(R.string.home_scan_history),
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                if (uiState.scans.isEmpty()) {
                    item { Text(stringResource(R.string.home_no_scans)) }
                } else {
                    items(uiState.scans, key = QrScan::id) { scan ->
                        ScanHistoryCard(scan = scan)
                    }
                }
            }
        }
    }
}

@Composable
private fun ScanHistoryCard(scan: QrScan) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = scan.value, style = MaterialTheme.typography.bodyLarge)
            Text(text = scan.format, style = MaterialTheme.typography.labelMedium)
            Text(
                text = DateFormat.getDateTimeInstance().format(Date(scan.scannedAt)),
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeContentPreview() {
    QrShopTheme {
        HomeContent(
            uiState = HomeUiState(
                scans = listOf(QrScan(value = "https://example.com", format = "QR_CODE", scannedAt = 0)),
                isLoading = false,
            ),
            onOpenScanner = {},
        )
    }
}
