package ai.mayra.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ai.mayra.app.aviator.ui.AviatorMonitorScreen
import ai.mayra.app.ui.theme.MayraAITheme

class AviatorMonitorActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MayraAITheme {
                AviatorMonitorScreen()
            }
        }
    }
}
