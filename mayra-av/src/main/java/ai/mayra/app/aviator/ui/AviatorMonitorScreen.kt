package ai.mayra.app.aviator.ui

import android.annotation.SuppressLint
import android.webkit.WebChromeClient
import android.webkit.CookieManager
import android.webkit.WebStorage
import android.webkit.WebSettings
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.SslErrorHandler
import android.webkit.WebResourceError
import android.webkit.WebResourceResponse
import android.net.http.SslError
import androidx.activity.compose.BackHandler
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import ai.mayra.app.aviator.data.MultiplierAnalyzer
import ai.mayra.app.aviator.data.RoundHistoryStore
import ai.mayra.app.aviator.data.RoundRecordPolicy
import ai.mayra.app.aviator.data.RoundDiagnosticsAnalyzer
import ai.mayra.app.aviator.data.SeedCommitmentVerifier
import ai.mayra.app.aviator.data.StarkBetUrlPolicy
import ai.mayra.app.aviator.data.StarkBetSiteDataPolicy
import ai.mayra.app.aviator.data.RoundRecord
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val START_URL = "https://starkbetwebsite.com/"

@Composable
fun AviatorMonitorScreen() {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val store = remember(context) { RoundHistoryStore(context) }
    val records = remember { mutableStateListOf<RoundRecord>().apply { addAll(store.load()) } }
    var selectedTab by remember { mutableStateOf(0) }
    var multiplierInput by remember { mutableStateOf("") }
    var browserUrl by remember { mutableStateOf(START_URL) }
    var browserMessage by remember { mutableStateOf("StarkBet browser is ready.") }
    var commitmentInput by remember { mutableStateOf("") }
    var revealedSeedInput by remember { mutableStateOf("") }
    var fairnessMessage by remember { mutableStateOf("Enter the pre-round SHA-256 commitment and the revealed server seed after the round.") }
    var calculatedHash by remember { mutableStateOf("") }
    val stats = remember(records.toList()) { MultiplierAnalyzer.analyze(records) }
    val diagnostics = remember(records.toList()) { RoundDiagnosticsAnalyzer.analyze(records) }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text("Mayra AV", style = MaterialTheme.typography.headlineMedium)
            Text("Aviator Smart Monitor", style = MaterialTheme.typography.titleMedium)
            Text(
                "History and statistics only · no auto-betting",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(Modifier.height(12.dp))
            TabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Browser") })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Analysis") })
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Fairness") })
            }
            Spacer(Modifier.height(10.dp))
            if (selectedTab == 0) {
                BrowserPanel(
                    url = browserUrl,
                    onUrlChange = { browserUrl = it },
                    onMessage = { browserMessage = it },
                    message = browserMessage
                )
            } else if (selectedTab == 1) {
                AnalysisPanel(
                    input = multiplierInput,
                    onInputChange = { multiplierInput = it },
                    records = records,
                    stats = stats,
                    diagnostics = diagnostics,
                    onAdd = {
                        val value = RoundRecordPolicy.parseMultiplier(multiplierInput)
                        if (value != null) {
                            records.add(0, RoundRecord(value, System.currentTimeMillis()))
                            while (records.size > RoundHistoryStore.MAX_RECORDS) records.removeAt(records.lastIndex)
                            store.save(records)
                            multiplierInput = ""
                        }
                    },
                    onClear = {
                        records.clear()
                        store.save(emptyList())
                    }
                )
            } else {
                FairnessPanel(
                    commitment = commitmentInput,
                    onCommitmentChange = { commitmentInput = it },
                    revealedSeed = revealedSeedInput,
                    onRevealedSeedChange = { revealedSeedInput = it },
                    message = fairnessMessage,
                    calculatedHash = calculatedHash,
                    onVerify = {
                        val result = SeedCommitmentVerifier.verify(revealedSeedInput, commitmentInput)
                        calculatedHash = result.calculatedSha256
                        fairnessMessage = if (result.matches) {
                            "MATCH: revealed seed matches the saved pre-round commitment."
                        } else {
                            "NO MATCH: check the copied values, spaces and round reference."
                        }
                    }
                )
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun BrowserPanel(
    url: String,
    onUrlChange: (String) -> Unit,
    onMessage: (String) -> Unit,
    message: String
) {
    val context = LocalContext.current
    var webView by remember { mutableStateOf<WebView?>(null) }
    var progress by remember { mutableStateOf(0) }
    var isLoading by remember { mutableStateOf(false) }
    var canGoBack by remember { mutableStateOf(false) }
    var canGoForward by remember { mutableStateOf(false) }
    var pageTitle by remember { mutableStateOf("StarkBet") }
    var showClearSiteDataDialog by remember { mutableStateOf(false) }

    fun refreshNavigationState(view: WebView?) {
        canGoBack = view?.canGoBack() == true
        canGoForward = view?.canGoForward() == true
    }


    BackHandler(enabled = canGoBack) {
        webView?.goBack()
        refreshNavigationState(webView)
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = url,
            onValueChange = onUrlChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text("StarkBet address") }
        )
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Button(onClick = {
                val normalized = url.trim()
                if (StarkBetUrlPolicy.isAllowed(normalized)) {
                    webView?.loadUrl(normalized)
                    onMessage("Loading requested page…")
                } else {
                    onMessage("Blocked: only HTTPS starkbetwebsite.com addresses are allowed.")
                }
            }) { Text("Go") }
            OutlinedButton(onClick = { webView?.goBack(); refreshNavigationState(webView) }, enabled = canGoBack) { Text("Back") }
            OutlinedButton(onClick = { webView?.goForward(); refreshNavigationState(webView) }, enabled = canGoForward) { Text("Forward") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            OutlinedButton(onClick = {
                if (isLoading) webView?.stopLoading() else webView?.reload()
            }) { Text(if (isLoading) "Stop" else "Reload") }
            OutlinedButton(onClick = {
                webView?.loadUrl(START_URL)
                onMessage("Returning to StarkBet home…")
            }) { Text("Home") }
        }
        if (isLoading) {
            LinearProgressIndicator(progress = { progress.coerceIn(0, 100) / 100f }, modifier = Modifier.fillMaxWidth())
        }
        Text(pageTitle, style = MaterialTheme.typography.labelLarge, maxLines = 1)
        Text(message, style = MaterialTheme.typography.bodySmall)
        Text(
            "Privacy: Mayra AV does not read or separately save passwords. The website may retain its own WebView session cookies. Sign in only if you trust the site.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary
        )
        OutlinedButton(onClick = { showClearSiteDataDialog = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Clear website session and site data")
        }
        if (showClearSiteDataDialog) {
            AlertDialog(
                onDismissRequest = { showClearSiteDataDialog = false },
                title = { Text("Clear website session?") },
                text = {
                    Text(
                        "This removes cookies stored by Mayra AV WebViews, clears the browser cache, " +
                            "and removes local web storage for the approved StarkBet host and subdomains. " +
                            "You may need to sign in again."
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        showClearSiteDataDialog = false
                        webView?.stopLoading()
                        webView?.clearCache(true)
                        webView?.clearHistory()
                        webView?.clearFormData()
                        WebStorage.getInstance().getOrigins { origins ->
                            StarkBetSiteDataPolicy.allowedOrigins(origins.keys.filterIsInstance<String>().toSet())
                                .forEach { origin -> WebStorage.getInstance().deleteOrigin(origin) }
                        }
                        CookieManager.getInstance().removeAllCookies {
                            CookieManager.getInstance().flush()
                            webView?.loadUrl(START_URL)
                            onMessage("Website session data cleared. Sign in again if required.")
                        }
                    }) { Text("Clear site data") }
                },
                dismissButton = {
                    TextButton(onClick = { showClearSiteDataDialog = false }) { Text("Cancel") }
                }
            )
        }
        AndroidView(
            modifier = Modifier.fillMaxWidth().weight(1f),
            factory = { viewContext ->
                WebView(viewContext).apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.allowFileAccess = false
                    settings.allowContentAccess = false
                    settings.mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                    settings.javaScriptCanOpenWindowsAutomatically = false
                    settings.setSupportMultipleWindows(false)
                    settings.safeBrowsingEnabled = true
                    webChromeClient = object : WebChromeClient() {
                        override fun onProgressChanged(view: WebView?, newProgress: Int) {
                            progress = newProgress
                            isLoading = newProgress < 100
                            if (newProgress == 100) refreshNavigationState(view)
                        }

                        override fun onReceivedTitle(view: WebView?, title: String?) {
                            pageTitle = title?.take(100)?.ifBlank { "StarkBet" } ?: "StarkBet"
                        }
                    }
                    webViewClient = object : WebViewClient() {
                        override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest): Boolean {
                            // Keep third-party game frames/resources working, but restrict top-level navigation.
                            if (!request.isForMainFrame) return false
                            val target = request.url.toString()
                            val allowed = StarkBetUrlPolicy.isAllowed(target)
                            if (!allowed) onMessage("Navigation blocked: destination is outside the approved HTTPS StarkBet host.")
                            return !allowed
                        }

                        override fun onPageStarted(view: WebView?, pageUrl: String?, favicon: android.graphics.Bitmap?) {
                            isLoading = true
                            progress = 0
                            pageUrl?.let(onUrlChange)
                            onMessage("Connecting to StarkBet…")
                        }

                        override fun onPageFinished(view: WebView?, pageUrl: String?) {
                            isLoading = false
                            progress = 100
                            pageUrl?.let(onUrlChange)
                            refreshNavigationState(view)
                            onMessage("Page loaded. Completed-round results are not captured automatically.")
                        }

                        override fun onReceivedError(
                            view: WebView?,
                            request: WebResourceRequest?,
                            error: WebResourceError?
                        ) {
                            if (request?.isForMainFrame == true) {
                                isLoading = false
                                onMessage("Page load failed (error ${error?.errorCode ?: -1}). Check connection and retry.")
                            }
                        }

                        override fun onReceivedHttpError(
                            view: WebView?,
                            request: WebResourceRequest?,
                            errorResponse: WebResourceResponse?
                        ) {
                            if (request?.isForMainFrame == true) {
                                isLoading = false
                                onMessage("Website returned HTTP ${errorResponse?.statusCode ?: -1}. You can retry or return Home.")
                            }
                        }

                        override fun onReceivedSslError(view: WebView?, handler: SslErrorHandler?, error: SslError?) {
                            handler?.cancel()
                            isLoading = false
                            onMessage("Secure connection failed certificate validation. Navigation was cancelled.")
                        }
                    }
                    loadUrl(START_URL)
                    webView = this
                }
            }
        )
    }

    DisposableEffect(webView, lifecycleOwner) {
        val lifecycle = lifecycleOwner.lifecycle
        var isPaused = true
        val observer = LifecycleEventObserver { _, event ->
            val transition = BrowserLifecyclePolicy.transition(isPaused, event)
            isPaused = transition.isPaused
            when (transition.action) {
                BrowserLifecycleAction.PAUSE -> webView?.apply {
                    onPause()
                    pauseTimers()
                }
                BrowserLifecycleAction.RESUME -> webView?.apply {
                    onResume()
                    resumeTimers()
                }
                BrowserLifecycleAction.NONE -> Unit
            }
        }
        lifecycle?.addObserver(observer)

        onDispose {
            lifecycle?.removeObserver(observer)
            webView?.apply {
                stopLoading()
                onPause()
                pauseTimers()
                webChromeClient = null
                webViewClient = WebViewClient()
                loadUrl("about:blank")
                removeAllViews()
                destroy()
            }
            webView = null
        }
    }
}

@Composable
private fun AnalysisPanel(
    input: String,
    onInputChange: (String) -> Unit,
    records: List<RoundRecord>,
    stats: ai.mayra.app.aviator.data.MultiplierStats,
    diagnostics: ai.mayra.app.aviator.data.RoundDiagnostics,
    onAdd: () -> Unit,
    onClear: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Record a completed round", style = MaterialTheme.typography.titleMedium)
                Text("Enter the multiplier shown after a round ends, e.g. 2.35 or 2.35x.")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = input,
                        onValueChange = onInputChange,
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        label = { Text("Multiplier") }
                    )
                    Button(onClick = onAdd, enabled = RoundRecordPolicy.parseMultiplier(input) != null) {
                        Text("Add")
                    }
                }
            }
        }
        Text("Recorded rounds: ${stats.totalRounds}", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MetricCard("Average", "${"%.2f".format(Locale.US, stats.average)}x", Modifier.weight(1f))
            MetricCard("Median", "${"%.2f".format(Locale.US, stats.median)}x", Modifier.weight(1f))
        }
        Text("Historical frequency", style = MaterialTheme.typography.titleMedium)
        MetricCard("2.00x or higher", "${"%.1f".format(Locale.US, stats.atLeastTwoXPercent)}%")
        MetricCard("5.00x or higher", "${"%.1f".format(Locale.US, stats.atLeastFiveXPercent)}%")
        MetricCard("10.00x or higher", "${"%.1f".format(Locale.US, stats.atLeastTenXPercent)}%")
        Text("Recent pattern diagnostics", style = MaterialTheme.typography.titleMedium)
        MetricCard("Last 20 window (n=${minOf(stats.totalRounds, 20)}) · 2x+", diagnostics.last20AtLeastTwoXPercent?.let { String.format(Locale.US, "%.1f%%", it) } ?: "Need more data")
        MetricCard("Last 50 window (n=${minOf(stats.totalRounds, 50)}) · 2x+", diagnostics.last50AtLeastTwoXPercent?.let { String.format(Locale.US, "%.1f%%", it) } ?: "Need more data")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MetricCard("Current below-2x streak", diagnostics.currentBelowTwoXStreak.toString(), Modifier.weight(1f))
            MetricCard("Longest below-2x streak", diagnostics.longestBelowTwoXStreak.toString(), Modifier.weight(1f))
        }
        MetricCard("Adjacent-round correlation", diagnostics.lagOneCorrelation?.let { String.format(Locale.US, "%.3f", it) } ?: "Need more data")
        MetricCard("Distribution entropy", diagnostics.bucketEntropyBits?.let { String.format(Locale.US, "%.2f bits", it) } ?: "Need more data")
        MetricCard("Runs above/below 2x", diagnostics.runsAboveBelowTwoX.toString())
        Text("These checks look for historical structure and sample irregularities. A streak or correlation is not proof that the next round is due to rise or fall.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        Text("Multiplier distribution", style = MaterialTheme.typography.titleMedium)
        listOf(
            "< 1.50x" to stats.underOnePointFive,
            "1.50x–1.99x" to stats.onePointFiveToTwo,
            "2.00x–4.99x" to stats.twoToFive,
            "5.00x–9.99x" to stats.fiveToTen,
            "10.00x+" to stats.tenOrMore
        ).forEach { (label, count) ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(label)
                Text(count.toString(), style = MaterialTheme.typography.labelLarge)
            }
        }
        Text("Recent entries", style = MaterialTheme.typography.titleMedium)
        if (records.isEmpty()) {
            Text("No rounds recorded yet. Add completed results here.")
        } else {
            records.take(20).forEach { record ->
                val time = remember(record.recordedAtMillis) {
                    SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault()).format(Date(record.recordedAtMillis))
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(time, style = MaterialTheme.typography.bodySmall)
                    Text("${"%.2f".format(Locale.US, record.multiplier)}x")
                }
            }
            OutlinedButton(onClick = onClear, modifier = Modifier.fillMaxWidth()) {
                Text("Clear saved history")
            }
        }
        Text(
            "Important: these are descriptive statistics from results you entered. They do not predict the next round or improve the odds in a random game.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error
        )
    }
}

@Composable
private fun FairnessPanel(
    commitment: String,
    onCommitmentChange: (String) -> Unit,
    revealedSeed: String,
    onRevealedSeedChange: (String) -> Unit,
    message: String,
    calculatedHash: String,
    onVerify: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Provably Fair · server seed check", style = MaterialTheme.typography.titleLarge)
        Text("Before a round, copy the Next Server Seed SHA-256 commitment from the game settings. After that round finishes, copy its revealed server seed from the fairness details.")
        OutlinedTextField(
            value = commitment,
            onValueChange = onCommitmentChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Pre-round SHA-256 commitment") },
            minLines = 2
        )
        OutlinedTextField(
            value = revealedSeed,
            onValueChange = onRevealedSeedChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Revealed server seed") },
            minLines = 2
        )
        Button(onClick = onVerify, enabled = commitment.isNotBlank() && revealedSeed.isNotBlank()) {
            Text("Verify commitment")
        }
        Text(
            message,
            style = MaterialTheme.typography.bodyMedium,
            color = if (message.startsWith("MATCH")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
        )
        if (calculatedHash.isNotBlank()) {
            Text("Calculated SHA-256", style = MaterialTheme.typography.titleSmall)
            Text(calculatedHash, style = MaterialTheme.typography.bodySmall)
        }
        Text(
            "A MATCH checks that the revealed server seed corresponds to the hash saved before that round. It does not reveal or predict the next multiplier, and it does not independently reproduce the game result.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error
        )
    }
}

@Composable
private fun MetricCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.bodySmall)
            Text(value, style = MaterialTheme.typography.titleLarge)
        }
    }
}
