package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppScreen
import com.example.ui.AppViewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp(viewModel: AppViewModel = viewModel()) {
    val currentScreen by viewModel.currentScreen.collectAsState()

    Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
        when (screen) {
            AppScreen.SPLASH -> SplashScreen(viewModel)
            AppScreen.WELCOME -> WelcomeScreen(viewModel)
            AppScreen.LANGUAGE_SELECT -> LanguageSelectScreen(viewModel)
            AppScreen.THEME_SELECT -> ThemeSelectScreen(viewModel)
            AppScreen.ACCOUNT_LOGIN -> AccountLoginScreen(viewModel)
            AppScreen.HOME -> HomeDashboard(viewModel)
            AppScreen.CREATE_RESUME_WIZARD -> ResumeWizard(viewModel)
            AppScreen.CHOOSE_TEMPLATE -> ChooseTemplateScreen(viewModel)
            AppScreen.LIVE_PREVIEW -> LivePreviewScreen(viewModel)
            AppScreen.ATS_CHECKER -> AtsCheckerScreen(viewModel)
            AppScreen.COVER_LETTER_BUILDER -> CoverLetterBuilderScreen(viewModel)
            AppScreen.JOB_TRACKER -> JobTrackerScreen(viewModel)
            AppScreen.MY_DOCUMENTS -> MyDocumentsScreen(viewModel)
            AppScreen.SETTINGS -> SettingsScreen(viewModel)
            AppScreen.TEMPLATES_GALLERY -> TemplatesGalleryScreen(viewModel)
            AppScreen.ABOUT_DEVELOPER -> AboutDeveloperScreen(viewModel)
        }
    }
}
