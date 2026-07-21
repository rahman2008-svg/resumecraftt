package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CoverLetterEntity
import com.example.data.JobTrackerEntity
import com.example.data.ResumeEntity
import com.example.ui.AppScreen
import com.example.ui.AppViewModel

object Loc {
    fun get(key: String, lang: String): String {
        return when (lang) {
            "bn" -> bn[key] ?: en[key] ?: key
            "hi" -> hi[key] ?: en[key] ?: key
            else -> en[key] ?: key
        }
    }

    private val en = mapOf(
        "app_tagline" to "Build Your Professional Career in Minutes",
        "welcome_slide_1_title" to "Create ATS-Friendly Resume",
        "welcome_slide_1_desc" to "Design high-scoring resumes that pass modern Applicant Tracking Systems easily.",
        "welcome_slide_2_title" to "Build Cover Letter",
        "welcome_slide_2_desc" to "Create professional cover letters in minutes tailored for specific job positions.",
        "welcome_slide_3_title" to "Export Professional PDF",
        "welcome_slide_3_desc" to "Download high-quality A4 or Letter PDFs ready to send to prospective recruiters.",
        "get_started" to "Get Started",
        "skip" to "Skip",
        "select_lang" to "Choose Language",
        "select_theme" to "Choose Theme",
        "continue_offline" to "Continue Offline",
        "google_signin" to "Sign In with Google",
        "email_login" to "Login with Email",
        "resume_score" to "Resume Score",
        "quick_actions" to "Quick Actions",
        "create_resume" to "Create Resume",
        "cover_letter" to "Cover Letter",
        "job_tracker" to "Job Tracker",
        "my_documents" to "My Documents",
        "recent_files" to "Recent Files",
        "personal_info" to "Personal Information",
        "next" to "Next",
        "back" to "Back",
        "save" to "Save",
        "cancel" to "Cancel",
        "add_more" to "Add More",
        "professional_summary" to "Professional Summary",
        "generate_ai" to "Generate with Gemini AI ✨",
        "education" to "Education",
        "experience" to "Work Experience",
        "skills" to "Skills",
        "projects" to "Projects",
        "certificates" to "Certificates",
        "languages" to "Languages",
        "interests" to "Interests",
        "reference" to "References",
        "choose_template" to "Choose Template",
        "ats_checker" to "ATS Checker",
        "pdf_export" to "Export PDF",
        "share" to "Share"
    )

    private val bn = mapOf(
        "app_tagline" to "কয়েক মিনিটে আপনার পেশাদার ক্যারিয়ার গড়ুন",
        "welcome_slide_1_title" to "ATS-বান্ধব জীবনবৃত্তান্ত তৈরি করুন",
        "welcome_slide_1_desc" to "আধুনিক অ্যাপ্লিকেন্ট ট্র্যাকিং সিস্টেমে সহজে উত্তীর্ণ হওয়ার মতো উচ্চ মানের সিভি ডিজাইন করুন।",
        "welcome_slide_2_title" to "কভার লেটার তৈরি করুন",
        "welcome_slide_2_desc" to "নির্দিষ্ট পদের জন্য কাস্টমাইজড প্রফেশনাল কভার লেটার তৈরি করুন কয়েক মিনিটে।",
        "welcome_slide_3_title" to "প্রফেশনাল পিডিএফ এক্সপোর্ট করুন",
        "welcome_slide_3_desc" to "রিক্রুটারদের কাছে পাঠানোর জন্য উচ্চমানের এ৪ বা লেটার সাইজের পিডিএফ ডাউনলোড করুন।",
        "get_started" to "শুরু করুন",
        "skip" to "এড়িয়ে যান",
        "select_lang" to "ভাষা নির্বাচন করুন",
        "select_theme" to "থিম নির্বাচন করুন",
        "continue_offline" to "অফলাইনে চালিয়ে যান",
        "google_signin" to "গুগল সাইন ইন",
        "email_login" to "ইমেইল লগইন",
        "resume_score" to "জীবনবৃত্তান্তের স্কোর",
        "quick_actions" to "কুইক অ্যাকশন",
        "create_resume" to "জীবনবৃত্তান্ত তৈরি",
        "cover_letter" to "কভার লেটার",
        "job_tracker" to "জব ট্র্যাকার",
        "my_documents" to "আমার ডকুমেন্টস",
        "recent_files" to "সাম্প্রতিক ফাইল",
        "personal_info" to "ব্যক্তিগত তথ্য",
        "next" to "পরবর্তী",
        "back" to "পূর্ববর্তী",
        "save" to "সংরক্ষণ করুন",
        "cancel" to "বাতিল",
        "add_more" to "আরও যোগ করুন",
        "professional_summary" to "পেশাগত বিবরণী",
        "generate_ai" to "জেসিনি এআই দিয়ে তৈরি করুন ✨",
        "education" to "শিক্ষা",
        "experience" to "কাজের অভিজ্ঞতা",
        "skills" to "দক্ষতা",
        "projects" to "প্রজেক্টসমূহ",
        "certificates" to "সার্টিফিকেটসমূহ",
        "languages" to "ভাষাসমূহ",
        "interests" to "শখ ও আগ্রহ",
        "reference" to "রেফারেন্স"
    )

    private val hi = mapOf(
        "app_tagline" to "मिनटों में अपना पेशेवर करियर बनाएं",
        "welcome_slide_1_title" to "ATS-अनुकूल बायोडाटा बनाएं",
        "welcome_slide_1_desc" to "आधुनिक आवेदक ट्रैकिंग सिस्टम को आसानी से पास करने वाले उच्च-गुणवत्ता वाले बायोडाटा डिज़ाइन करें।",
        "welcome_slide_2_title" to "कवर लेटर बनाएं",
        "welcome_slide_2_desc" to "विशिष्ट नौकरी पदों के लिए अनुकूलित पेशेवर कवर लेटर मिनटों में तैयार करें।",
        "welcome_slide_3_title" to "पेशेवर पीडीएफ डाउनलोड करें",
        "welcome_slide_3_desc" to "भर्तीकर्ताओं को भेजने के लिए उच्च-गुणवत्ता वाले ए4 या लेटर पीडीएफ डाउनलोड करें।",
        "get_started" to "शुरू करें",
        "skip" to "छोड़ें",
        "select_lang" to "भाषा चुनें",
        "select_theme" to "थीम चुनें",
        "continue_offline" to "ऑफ़लाइन जारी रखें",
        "google_signin" to "गूगल साइन इन",
        "email_login" to "ईमेल लॉगिन",
        "resume_score" to "बायोडाटा स्कोर",
        "quick_actions" to "त्वरित कार्रवाई",
        "create_resume" to "बायोडाटा बनाएं",
        "cover_letter" to "कवर लेटर",
        "job_tracker" to "जॉब ट्रैकर",
        "my_documents" to "मेरे दस्तावेज़",
        "recent_files" to "हाल की फ़ाइलें",
        "personal_info" to "व्यक्तिगत जानकारी",
        "next" to "आगे बढ़ें",
        "back" to "पीछे जाएं",
        "save" to "सुरक्षित करें",
        "cancel" to "रद्द करें",
        "add_more" to "और जोड़ें",
        "professional_summary" to "पेशेवर सारांश",
        "generate_ai" to "जेमिनी एआई से बनाएं ✨",
        "education" to "शिक्षा",
        "experience" to "कार्य अनुभव",
        "skills" to "कौशल",
        "projects" to "परियोजनाएं",
        "certificates" to "प्रमाणपत्र",
        "languages" to "भाषाएं",
        "interests" to "रुचियां",
        "reference" to "संदर्भ"
    )
}

@Composable
fun SplashScreen(viewModel: AppViewModel) {
    val currentLang by viewModel.appLanguage.collectAsState()
    val scale = remember { Animatable(0.5f) }

    LaunchedEffect(Unit) {
        scale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
        kotlinx.coroutines.delay(2200)
        viewModel.navigateTo(AppScreen.WELCOME)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.background
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Description,
                    contentDescription = "ResumeCraft Logo",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(64.dp)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "ResumeCraft",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                fontFamily = FontFamily.Serif
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = Loc.get("app_tagline", currentLang),
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun WelcomeScreen(viewModel: AppViewModel) {
    val currentLang by viewModel.appLanguage.collectAsState()
    val onboarding by viewModel.onboardingState.collectAsState()
    val index = onboarding.currentSlideIndex

    val slides = listOf(
        Triple(
            Icons.Default.Article,
            Loc.get("welcome_slide_1_title", currentLang),
            Loc.get("welcome_slide_1_desc", currentLang)
        ),
        Triple(
            Icons.Default.MailOutline,
            Loc.get("welcome_slide_2_title", currentLang),
            Loc.get("welcome_slide_2_desc", currentLang)
        ),
        Triple(
            Icons.Default.CloudDownload,
            Loc.get("welcome_slide_3_title", currentLang),
            Loc.get("welcome_slide_3_desc", currentLang)
        )
    )

    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = { viewModel.skipOnboarding() },
                    modifier = Modifier.testTag("skip_button")
                ) {
                    Text(
                        Loc.get("skip", currentLang),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    slides.forEachIndexed { sIndex, _ ->
                        Box(
                            modifier = Modifier
                                .size(if (sIndex == index) 16.dp else 8.dp, 8.dp)
                                .clip(CircleShape)
                                .background(
                                    if (sIndex == index) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                                )
                        )
                    }
                }

                Button(
                    onClick = { viewModel.nextSlide() },
                    modifier = Modifier.testTag("next_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        if (index == 2) Loc.get("get_started", currentLang) else Loc.get("next", currentLang),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = slides[index].first,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(80.dp)
                )
            }
            Spacer(modifier = Modifier.height(40.dp))
            Text(
                text = slides[index].second,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = slides[index].third,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )
        }
    }
}

@Composable
fun LanguageSelectScreen(viewModel: AppViewModel) {
    val currentLang by viewModel.appLanguage.collectAsState()

    val languages = listOf(
        Triple("en", "🇬🇧 English", "English Language"),
        Triple("bn", "🇧🇩 বাংলা", "বাঙালি ভাষা"),
        Triple("hi", "🇮🇳 हिन्दी", "हिन्दी भाषा")
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Default.Translate,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(56.dp)
            )
            Text(
                text = Loc.get("select_lang", currentLang),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            languages.forEach { (code, name, native) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewModel.setLanguage(code)
                            viewModel.navigateTo(AppScreen.THEME_SELECT)
                        }
                        .testTag("lang_$code"),
                    colors = CardDefaults.cardColors(
                        containerColor = if (currentLang == code) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ),
                    border = if (currentLang == code) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(text = native, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (currentLang == code) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Selected",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ThemeSelectScreen(viewModel: AppViewModel) {
    val currentLang by viewModel.appLanguage.collectAsState()
    val currentTheme by viewModel.appTheme.collectAsState()

    val themes = listOf(
        Triple("Light", Icons.Default.LightMode, "Light Theme"),
        Triple("Dark", Icons.Default.DarkMode, "Dark Theme"),
        Triple("System", Icons.Default.SettingsSuggest, "System Default")
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Default.Palette,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(56.dp)
            )
            Text(
                text = Loc.get("select_theme", currentLang),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            themes.forEach { (name, icon, label) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewModel.setTheme(name)
                            viewModel.navigateTo(AppScreen.ACCOUNT_LOGIN)
                        }
                        .testTag("theme_$name"),
                    colors = CardDefaults.cardColors(
                        containerColor = if (currentTheme == name) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ),
                    border = if (currentTheme == name) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (currentTheme == name) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(text = label, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (currentTheme == name) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Selected",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AccountLoginScreen(viewModel: AppViewModel) {
    val currentLang by viewModel.appLanguage.collectAsState()
    var emailInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(64.dp)
            )
            Text(
                text = "ResumeCraft Account",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Create resumes offline or cloud-backed",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.loginUser("Offline User") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("login_offline"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Icon(imageVector = Icons.Default.CloudOff, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Text(Loc.get("continue_offline", currentLang), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { viewModel.loginUser("Rahman") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("login_google"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Icon(imageVector = Icons.Default.Login, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Text(Loc.get("google_signin", currentLang), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

            OutlinedTextField(
                value = emailInput,
                onValueChange = { emailInput = it },
                label = { Text("Email Address") },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = passwordInput,
                onValueChange = { passwordInput = it },
                label = { Text("Password") },
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedButton(
                onClick = { if (emailInput.isNotBlank()) viewModel.loginUser(emailInput.substringBefore("@")) else viewModel.loginUser("Rahman") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("login_email"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(Loc.get("email_login", currentLang), fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
