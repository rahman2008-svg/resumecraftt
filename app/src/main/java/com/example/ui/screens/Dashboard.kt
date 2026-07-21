package com.example.ui.screens

import android.app.DatePickerDialog
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CoverLetterEntity
import com.example.data.JobTrackerEntity
import com.example.data.ResumeEntity
import com.example.ui.AppScreen
import com.example.ui.AppViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HomeDashboard(viewModel: AppViewModel) {
    val currentLang by viewModel.appLanguage.collectAsState()
    val user by viewModel.userAccount.collectAsState()
    val resumes by viewModel.resumes.collectAsState()
    val coverLetters by viewModel.coverLetters.collectAsState()

    // Determine highest ATS Score
    val highestScore = resumes.maxOfOrNull { it.atsScore } ?: 0
    var showPremiumDialog by remember { mutableStateOf(false) }
    var isPremiumUser by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(viewModel, currentActive = "home")
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                // Hello User header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Hello, $user 👋",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = Loc.get("app_tagline", currentLang),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    IconButton(
                        onClick = { showPremiumDialog = true },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(
                                if (isPremiumUser) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.secondaryContainer
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Premium Features",
                            tint = if (isPremiumUser) MaterialTheme.colorScheme.primary else Color(0xFFE5A93B)
                        )
                    }
                }
            }

            // Banner Ad Placeholder (Ads placement requirement)
            if (!isPremiumUser) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Badge(containerColor = MaterialTheme.colorScheme.secondary) { Text("Ad") }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    "Build ATS Resume Fast. Upgrade to Remove Ads.",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Resume Score Widget
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                progress = { highestScore / 100f },
                                modifier = Modifier.size(70.dp),
                                color = MaterialTheme.colorScheme.primary,
                                strokeWidth = 6.dp
                            )
                            Text(
                                text = "$highestScore%",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.width(20.dp))
                        Column {
                            Text(
                                text = Loc.get("resume_score", currentLang),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = if (highestScore >= 80) "Perfect! Your resume is highly ATS-friendly."
                                       else "Complete all sections to increase your score.",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }

            // Ready-made Templates Banner (50+ templates)
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.navigateTo(AppScreen.TEMPLATES_GALLERY) },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Ready-made Templates",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Badge(containerColor = MaterialTheme.colorScheme.primary) {
                                    Text("50+", fontSize = 10.sp, color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
                                }
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Instantly edit professional pre-filled templates tailored for over 50 career profiles.",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = "Browse Templates",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            // Quick Actions Title
            item {
                Text(
                    text = Loc.get("quick_actions", currentLang),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Quick actions grid
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionCard(
                        title = Loc.get("create_resume", currentLang),
                        icon = Icons.Default.Add,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_create_resume"),
                        onClick = { viewModel.startNewResume() }
                    )
                    QuickActionCard(
                        title = Loc.get("cover_letter", currentLang),
                        icon = Icons.Default.MailOutline,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_cover_letter"),
                        onClick = { viewModel.startNewCoverLetter() }
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionCard(
                        title = Loc.get("job_tracker", currentLang),
                        icon = Icons.Default.WorkHistory,
                        color = Color(0xFF2E8B57),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_job_tracker"),
                        onClick = { viewModel.navigateTo(AppScreen.JOB_TRACKER) }
                    )
                    QuickActionCard(
                        title = Loc.get("my_documents", currentLang),
                        icon = Icons.Default.FolderOpen,
                        color = Color(0xFFD2691E),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_my_docs"),
                        onClick = { viewModel.navigateTo(AppScreen.MY_DOCUMENTS) }
                    )
                }
            }

            // Recent Files Header
            item {
                Text(
                    text = Loc.get("recent_files", currentLang),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            if (resumes.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.Description,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                                modifier = Modifier.size(56.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "No resumes created yet.",
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(resumes.take(3)) { resume ->
                    RecentFileCard(
                        title = resume.fullName.ifBlank { "Untitled Resume" },
                        subtitle = resume.profession.ifBlank { "Resume Draft" },
                        score = resume.atsScore,
                        timestamp = resume.lastModifiedTimestamp,
                        onEdit = { viewModel.editResume(resume) },
                        onPreview = { viewModel.selectResumeForPreview(resume) },
                        onDelete = { viewModel.deleteResume(resume) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }

    if (showPremiumDialog) {
        AlertDialog(
            onDismissRequest = { showPremiumDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color(0xFFE5A93B))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Unlock ResumeCraft Premium")
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Access exclusive premium templates (Modern, Creative, Executive).", fontSize = 14.sp)
                    Text("✨ Remove all Banner and Interstitial Ads.", fontSize = 14.sp)
                    Text("✨ Custom fonts, watermarks removal, and unlimited resume versions.", fontSize = 14.sp)
                    Text("Enjoy offline ATS checker scans with unlimited detailed reports.", fontSize = 14.sp)
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        isPremiumUser = true
                        showPremiumDialog = false
                    }
                ) {
                    Text("Go Premium (Free Demo)")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPremiumDialog = false }) {
                    Text("Maybe Later")
                }
            }
        )
    }
}

@Composable
fun QuickActionCard(
    title: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(95.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun RecentFileCard(
    title: String,
    subtitle: String,
    score: Int,
    timestamp: Long,
    onEdit: () -> Unit,
    onPreview: () -> Unit,
    onDelete: () -> Unit
) {
    val dateStr = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(timestamp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Description,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(text = subtitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = "Edited: $dateStr", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f))
            }

            Box(
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(
                        if (score >= 80) Color(0xFFD1E7DD)
                        else if (score >= 50) Color(0xFFFFF3CD)
                        else Color(0xFFF8D7DA)
                    )
                    .padding(horizontal = 6.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "ATS: $score%",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (score >= 80) Color(0xFF0F5132)
                    else if (score >= 50) Color(0xFF664D03)
                    else Color(0xFF842029)
                )
            }

            IconButton(onClick = onPreview) {
                Icon(imageVector = Icons.Default.Visibility, contentDescription = "Preview", tint = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = onEdit) {
                Icon(imageVector = Icons.Default.Edit, contentDescription = "Edit")
            }
            IconButton(onClick = onDelete) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Composable
fun JobTrackerScreen(viewModel: AppViewModel) {
    val jobs by viewModel.jobs.collectAsState()
    val context = LocalContext.current

    var company by remember { mutableStateOf("") }
    var position by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Applied") }
    var date by remember { mutableStateOf("") }

    val calendar = Calendar.getInstance()
    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            calendar.set(year, month, dayOfMonth)
            date = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(calendar.time)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    Scaffold(
        bottomBar = { BottomNavigationBar(viewModel, currentActive = "tracker") }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Job Tracker 💼", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Organize and manage your active career applications.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            // Quick Add Form
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Add New Application", fontSize = 16.sp, fontWeight = FontWeight.Bold)

                        OutlinedTextField(
                            value = company,
                            onValueChange = { company = it },
                            label = { Text("Company Name") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = position,
                            onValueChange = { position = it },
                            label = { Text("Job Position") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = { datePickerDialog.show() },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(imageVector = Icons.Default.CalendarToday, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(date.ifBlank { "Choose Date" }, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }

                            Box(modifier = Modifier.weight(1.2f)) {
                                var expanded by remember { mutableStateOf(false) }
                                OutlinedButton(
                                    onClick = { expanded = true },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(status)
                                    Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = null)
                                }
                                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                    listOf("Applied", "Interview", "Offer", "Rejected").forEach { s ->
                                        DropdownMenuItem(
                                            text = { Text(s) },
                                            onClick = {
                                                status = s
                                                expanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        Button(
                            onClick = {
                                if (company.isNotBlank() && position.isNotBlank()) {
                                    viewModel.saveJob(
                                        company,
                                        position,
                                        status,
                                        date.ifBlank { "Today" }
                                    )
                                    company = ""
                                    position = ""
                                    status = "Applied"
                                    date = ""
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Track Job Application")
                        }
                    }
                }
            }

            // Calendar View Representation
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.CalendarMonth, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Upcoming Career Deadlines", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("All added dates are mapped automatically to standard Android reminders.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            // Active Track List
            if (jobs.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No job applications tracked yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            } else {
                items(jobs) { job ->
                    JobTrackerCard(
                        job = job,
                        onDelete = { viewModel.deleteJob(job) }
                    )
                }
            }
        }
    }
}

@Composable
fun JobTrackerCard(job: JobTrackerEntity, onDelete: () -> Unit) {
    val statusColor = when (job.status) {
        "Offer" -> Color(0xFF0F5132)
        "Interview" -> Color(0xFF0D6EFD)
        "Rejected" -> Color(0xFFDC3545)
        else -> Color(0xFF6C757D)
    }

    val statusBg = when (job.status) {
        "Offer" -> Color(0xFFD1E7DD)
        "Interview" -> Color(0xFFCFE2FF)
        "Rejected" -> Color(0xFFF8D7DA)
        else -> Color(0xFFE2E3E5)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(job.position, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(job.company, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Event, contentDescription = null, size = 12.dp, tint = Color.Gray)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(job.date, fontSize = 11.sp, color = Color.Gray)
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(statusBg)
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(job.status, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = statusColor)
                }
                IconButton(onClick = onDelete) {
                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun MyDocumentsScreen(viewModel: AppViewModel) {
    val resumes by viewModel.resumes.collectAsState()
    val coverLetters by viewModel.coverLetters.collectAsState()
    var selectedTab by remember { mutableStateOf(0) } // 0 = Resumes, 1 = Cover Letters

    Scaffold(
        bottomBar = { BottomNavigationBar(viewModel, currentActive = "docs") }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("My Documents 📁", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            TabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) {
                    Box(modifier = Modifier.padding(12.dp)) {
                        Text("Resumes (${resumes.size})", fontWeight = FontWeight.Bold)
                    }
                }
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) {
                    Box(modifier = Modifier.padding(12.dp)) {
                        Text("Cover Letters (${coverLetters.size})", fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (selectedTab == 0) {
                if (resumes.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No resumes created yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(resumes) { resume ->
                            RecentFileCard(
                                title = resume.fullName.ifBlank { "Untitled" },
                                subtitle = resume.profession.ifBlank { "Developer Resume" },
                                score = resume.atsScore,
                                timestamp = resume.lastModifiedTimestamp,
                                onEdit = { viewModel.editResume(resume) },
                                onPreview = { viewModel.selectResumeForPreview(resume) },
                                onDelete = { viewModel.deleteResume(resume) }
                            )
                        }
                    }
                }
            } else {
                if (coverLetters.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No cover letters created yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(coverLetters) { cl ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MailOutline,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(36.dp)
                                    )
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(cl.companyName, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                        Text(cl.position, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text("To: ${cl.hrName}", fontSize = 12.sp, color = Color.Gray)
                                    }
                                    IconButton(onClick = { viewModel.selectCoverLetter(cl) }) {
                                        Icon(imageVector = Icons.Default.Edit, contentDescription = "Edit")
                                    }
                                    IconButton(onClick = { viewModel.deleteCoverLetter(cl) }) {
                                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(viewModel: AppViewModel) {
    val currentLang by viewModel.appLanguage.collectAsState()
    val currentTheme by viewModel.appTheme.collectAsState()

    var showAboutDialog by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = { BottomNavigationBar(viewModel, currentActive = "settings") }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Settings ⚙", fontSize = 24.sp, fontWeight = FontWeight.Bold)

            Text("Language", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    "en" to "English",
                    "bn" to "বাংলা",
                    "hi" to "हिन्दी"
                ).forEach { (code, label) ->
                    FilterChip(
                        selected = currentLang == code,
                        onClick = { viewModel.setLanguage(code) },
                        label = { Text(label) }
                    )
                }
            }

            Text("Theme Mode", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Light", "Dark", "System").forEach { t ->
                    FilterChip(
                        selected = currentTheme == t,
                        onClick = { viewModel.setTheme(t) },
                        label = { Text(t) }
                    )
                }
            }

            HorizontalDivider()

            ListItem(
                headlineContent = { Text("App Font Size", fontWeight = FontWeight.Medium) },
                supportingContent = { Text("Standard Material Responsive Typography") },
                leadingContent = { Icon(imageVector = Icons.Default.FormatSize, contentDescription = null) }
            )

            ListItem(
                headlineContent = { Text("Backup & Restore", fontWeight = FontWeight.Medium) },
                supportingContent = { Text("Export database or import secure resume backups") },
                leadingContent = { Icon(imageVector = Icons.Default.CloudSync, contentDescription = null) },
                modifier = Modifier.clickable { }
            )

            ListItem(
                headlineContent = { Text("About Developer & Company", fontWeight = FontWeight.Medium) },
                supportingContent = { Text("Prince AR Abdur Rahman & NexVora Lab's Ofc (Version 1.0.0)") },
                leadingContent = { Icon(imageVector = Icons.Default.Info, contentDescription = null) },
                modifier = Modifier.clickable { viewModel.navigateTo(AppScreen.ABOUT_DEVELOPER) }
            )
        }
    }
}

@Composable
fun BottomNavigationBar(viewModel: AppViewModel, currentActive: String) {
    NavigationBar {
        NavigationBarItem(
            selected = currentActive == "home",
            onClick = { viewModel.navigateTo(AppScreen.HOME) },
            icon = { Icon(imageVector = Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = currentActive == "tracker",
            onClick = { viewModel.navigateTo(AppScreen.JOB_TRACKER) },
            icon = { Icon(imageVector = Icons.Default.WorkHistory, contentDescription = "Tracker") },
            label = { Text("Tracker") }
        )
        NavigationBarItem(
            selected = currentActive == "docs",
            onClick = { viewModel.navigateTo(AppScreen.MY_DOCUMENTS) },
            icon = { Icon(imageVector = Icons.Default.FolderOpen, contentDescription = "My Docs") },
            label = { Text("Docs") }
        )
        NavigationBarItem(
            selected = currentActive == "settings",
            onClick = { viewModel.navigateTo(AppScreen.SETTINGS) },
            icon = { Icon(imageVector = Icons.Default.Settings, contentDescription = "Settings") },
            label = { Text("Settings") }
        )
    }
}

@Composable
private fun Icon(imageVector: ImageVector, contentDescription: String?, size: androidx.compose.ui.unit.Dp, tint: Color) {
    Icon(
        imageVector = imageVector,
        contentDescription = contentDescription,
        tint = tint,
        modifier = Modifier.size(size)
    )
}
