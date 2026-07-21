package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ResumeEntity
import com.example.model.Education
import com.example.model.Experience
import com.example.model.Project
import com.example.ui.AppScreen
import com.example.ui.AppViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResumeWizard(viewModel: AppViewModel) {
    val draft by viewModel.wizardDraft.collectAsState()
    val step by viewModel.currentWizardStep.collectAsState()
    val isGeneratingSummary by viewModel.isGeneratingSummary.collectAsState()

    val context = androidx.compose.ui.platform.LocalContext.current

    // Active text input states for dynamic additions
    var fullName by remember { mutableStateOf(draft.fullName) }
    var profession by remember { mutableStateOf(draft.profession) }
    var phone by remember { mutableStateOf(draft.phone) }
    var email by remember { mutableStateOf(draft.email) }
    var address by remember { mutableStateOf(draft.address) }
    var dob by remember { mutableStateOf(draft.dob) }
    var nationality by remember { mutableStateOf(draft.nationality) }
    var professionalSummary by remember { mutableStateOf(draft.professionalSummary) }

    // Launcher for selecting an image from the mobile device gallery
    val galleryLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.GetContent()
    ) { uri: android.net.Uri? ->
        if (uri != null) {
            val copiedPath = copyUriToInternalStorage(context, uri)
            if (copiedPath != null) {
                viewModel.updatePersonalDetails(
                    fullName, profession, phone, email, address, dob, nationality, copiedPath
                )
            }
        }
    }

    // Launcher for taking a profile picture directly from the device camera
    val cameraLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.TakePicturePreview()
    ) { bitmap: android.graphics.Bitmap? ->
        if (bitmap != null) {
            val savedPath = saveBitmapToInternalStorage(context, bitmap)
            if (savedPath != null) {
                viewModel.updatePersonalDetails(
                    fullName, profession, phone, email, address, dob, nationality, savedPath
                )
            }
        }
    }

    // Sync input variables when draft changes (e.g. initial load or Gemini update)
    LaunchedEffect(draft) {
        fullName = draft.fullName
        profession = draft.profession
        phone = draft.phone
        email = draft.email
        address = draft.address
        dob = draft.dob
        nationality = draft.nationality
        professionalSummary = draft.professionalSummary
    }

    Scaffold(
        topBar = {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { viewModel.navigateTo(AppScreen.HOME) }) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close Wizard")
                    }
                    Text(
                        text = "Step $step of 11",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(
                        onClick = { viewModel.saveResumeDraft() },
                        modifier = Modifier.testTag("save_draft_wizard")
                    ) {
                        Icon(imageVector = Icons.Default.Save, contentDescription = "Save Draft", tint = MaterialTheme.colorScheme.primary)
                    }
                }
                LinearProgressIndicator(
                    progress = { step / 11f },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        bottomBar = {
            Surface(
                modifier = Modifier.navigationBarsPadding(),
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(
                        onClick = { viewModel.wizardPrevStep() },
                        enabled = step > 1,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("wizard_back_button")
                    ) {
                        Text("Back")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(
                        onClick = {
                            // Save current inputs to draft state before proceeding
                            viewModel.updatePersonalDetails(
                                fullName, profession, phone, email, address, dob, nationality, draft.photoUri
                            )
                            viewModel.updateProfessionalSummary(professionalSummary)
                            viewModel.wizardNextStep()
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("wizard_next_button")
                    ) {
                        Text(if (step == 11) "Select Template" else "Next")
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = getStepTitle(step),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = getStepSubtitle(step),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            when (step) {
                1 -> { // Personal Info
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            OutlinedTextField(
                                value = fullName,
                                onValueChange = { fullName = it },
                                label = { Text("Full Name") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = profession,
                                onValueChange = { profession = it },
                                label = { Text("Profession / Title") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = phone,
                                onValueChange = { phone = it },
                                label = { Text("Phone Number") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = email,
                                onValueChange = { email = it },
                                label = { Text("Email Address") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = address,
                                onValueChange = { address = it },
                                label = { Text("Location Address") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = dob,
                                onValueChange = { dob = it },
                                label = { Text("Date of Birth") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = nationality,
                                onValueChange = { nationality = it },
                                label = { Text("Nationality") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                        }
                    }
                }
                2 -> { // Photo
                    item {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(130.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.secondaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                if (!draft.photoUri.isNullOrBlank()) {
                                    coil.compose.AsyncImage(
                                        model = draft.photoUri,
                                        contentDescription = "Profile Photo",
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = androidx.compose.ui.layout.ContentScale.Crop
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = "Profile Photo",
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(64.dp)
                                    )
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Button(
                                    onClick = {
                                        cameraLauncher.launch(null)
                                    }
                                ) {
                                    Icon(imageVector = Icons.Default.CameraAlt, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Camera")
                                }
                                OutlinedButton(
                                    onClick = {
                                        galleryLauncher.launch("image/*")
                                    }
                                ) {
                                    Icon(imageVector = Icons.Default.PhotoLibrary, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Gallery")
                                }
                            }
                            if (!draft.photoUri.isNullOrBlank()) {
                                TextButton(
                                    onClick = {
                                        viewModel.updatePersonalDetails(
                                            fullName, profession, phone, email, address, dob, nationality, null
                                        )
                                    },
                                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                                ) {
                                    Icon(imageVector = Icons.Default.Delete, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Remove Photo")
                                }
                            }
                            TextButton(onClick = { viewModel.wizardNextStep() }) {
                                Text("Skip this step")
                            }
                        }
                    }
                }
                3 -> { // Professional Summary
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                Button(
                                    onClick = { viewModel.generateSummaryWithGemini() },
                                    enabled = !isGeneratingSummary,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    if (isGeneratingSummary) {
                                        CircularProgressIndicator(modifier = Modifier.size(18.dp), color = Color.White, strokeWidth = 2.dp)
                                    } else {
                                        Text("Generate summary with Gemini ✨")
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = professionalSummary,
                                onValueChange = { professionalSummary = it },
                                label = { Text("Executive / Professional Summary") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp),
                                minLines = 5
                            )

                            Text(
                                text = "Sample Templates:",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )

                            val templates = listOf(
                                "Passionate Android Developer with experience building high performance applications using Kotlin, Jetpack Compose, and modern architecture libraries.",
                                "Results-driven Software Engineer with extensive expertise in full-stack architectures, agile processes, database integrations, and team leadership.",
                                "Creative UX/UI designer committed to creating interactive, pixel-perfect user journeys with clean spacing, vibrant dynamic colors, and rich typography."
                            )

                            templates.forEach { sample ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { professionalSummary = sample },
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                                ) {
                                    Text(
                                        text = sample,
                                        modifier = Modifier.padding(12.dp),
                                        fontSize = 13.sp
                                    )
                                }
                            }
                        }
                    }
                }
                4 -> { // Education
                    item {
                        EducationWizardSection(viewModel, draft.education)
                    }
                }
                5 -> { // Experience
                    item {
                        ExperienceWizardSection(viewModel, draft.experience)
                    }
                }
                6 -> { // Skills Search & Add
                    item {
                        SkillsWizardSection(viewModel, draft.skills)
                    }
                }
                7 -> { // Projects
                    item {
                        ProjectsWizardSection(viewModel, draft.projects)
                    }
                }
                8 -> { // Certificates
                    item {
                        ListInputSection(
                            title = "Certificates",
                            hint = "e.g. Google Android Developer Certification",
                            items = draft.certificates,
                            onAdd = { viewModel.addCertificate(it) },
                            onRemove = { viewModel.removeCertificate(it) }
                        )
                    }
                }
                9 -> { // Languages
                    item {
                        ListInputSection(
                            title = "Languages",
                            hint = "e.g. English, Bengali, Hindi, Spanish",
                            items = draft.languages,
                            onAdd = { viewModel.addLanguage(it) },
                            onRemove = { viewModel.removeLanguage(it) }
                        )
                    }
                }
                10 -> { // Interests
                    item {
                        ListInputSection(
                            title = "Interests & Hobbies",
                            hint = "e.g. Reading, Photography, Programming, Swimming",
                            items = draft.interests,
                            onAdd = { viewModel.addInterest(it) },
                            onRemove = { viewModel.removeInterest(it) }
                        )
                    }
                }
                11 -> { // Reference
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            OutlinedTextField(
                                value = draft.reference,
                                onValueChange = { viewModel.updateReference(it) },
                                label = { Text("References (Optional)") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp),
                                minLines = 3,
                                placeholder = { Text("Name, Company, Email, Phone number of reference persons.") }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EducationWizardSection(viewModel: AppViewModel, educationList: List<Education>) {
    var college by remember { mutableStateOf("") }
    var degree by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var gpa by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Add Academic Details", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                OutlinedTextField(
                    value = college,
                    onValueChange = { college = it },
                    label = { Text("College / University") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = degree,
                    onValueChange = { degree = it },
                    label = { Text("Degree") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = year,
                        onValueChange = { year = it },
                        label = { Text("Passing Year") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = gpa,
                        onValueChange = { gpa = it },
                        label = { Text("GPA / Result") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
                Button(
                    onClick = {
                        if (college.isNotBlank() && degree.isNotBlank()) {
                            viewModel.addEducation(Education(college, degree, year, gpa))
                            college = ""
                            degree = ""
                            year = ""
                            gpa = ""
                        }
                    },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Add Education")
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text("Added Qualifications:", fontWeight = FontWeight.Bold, fontSize = 14.sp)

        educationList.forEachIndexed { index, edu ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(edu.degree, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(edu.college, fontSize = 13.sp, color = Color.Gray)
                        Text("Year: ${edu.year} | GPA: ${edu.gpa}", fontSize = 12.sp, color = Color.Gray)
                    }
                    IconButton(onClick = { viewModel.removeEducation(index) }) {
                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                    }
                }
            }
        }
    }
}

@Composable
fun ExperienceWizardSection(viewModel: AppViewModel, experienceList: List<Experience>) {
    var company by remember { mutableStateOf("") }
    var position by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Add Work Experience", fontWeight = FontWeight.Bold, fontSize = 15.sp)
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
                    label = { Text("Position") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text("Location") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = startDate,
                        onValueChange = { startDate = it },
                        label = { Text("Start Date") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = endDate,
                        onValueChange = { endDate = it },
                        label = { Text("End Date") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description & Achievements") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )
                Button(
                    onClick = {
                        if (company.isNotBlank() && position.isNotBlank()) {
                            viewModel.addExperience(Experience(company, position, location, startDate, endDate, description))
                            company = ""
                            position = ""
                            location = ""
                            startDate = ""
                            endDate = ""
                            description = ""
                        }
                    },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Add Experience")
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text("Added Experience:", fontWeight = FontWeight.Bold, fontSize = 14.sp)

        experienceList.forEachIndexed { index, exp ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(exp.position, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("${exp.company} - ${exp.location}", fontSize = 13.sp, color = Color.Gray)
                        Text("Duration: ${exp.startDate} - ${exp.endDate}", fontSize = 12.sp, color = Color.Gray)
                        Text(exp.description, fontSize = 12.sp, color = Color.DarkGray)
                    }
                    IconButton(onClick = { viewModel.removeExperience(index) }) {
                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SkillsWizardSection(viewModel: AppViewModel, skillsList: List<String>) {
    var searchSkill by remember { mutableStateOf("") }

    val popularSkills = listOf(
        "Android", "Kotlin", "Java", "Python", "Git", "Flutter",
        "Firebase", "Leadership", "Communication", "C++", "React Native",
        "SQL", "Room Database", "UX/UI Design", "Management"
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = searchSkill,
            onValueChange = { searchSkill = it },
            label = { Text("Search or Add Skill") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            trailingIcon = {
                IconButton(
                    onClick = {
                        if (searchSkill.isNotBlank()) {
                            viewModel.addSkill(searchSkill)
                            searchSkill = ""
                        }
                    }
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add Skill")
                }
            }
        )

        Text("Popular Skills:", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            popularSkills.forEach { skill ->
                val isSelected = skillsList.contains(skill)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        if (isSelected) viewModel.removeSkill(skill)
                        else viewModel.addSkill(skill)
                    },
                    label = { Text(skill) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text("Your Added Skills (${skillsList.size}):", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            skillsList.forEach { skill ->
                InputChip(
                    selected = true,
                    onClick = { viewModel.removeSkill(skill) },
                    label = { Text(skill) },
                    trailingIcon = { Icon(imageVector = Icons.Default.Cancel, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
            }
        }
    }
}

@Composable
fun ProjectsWizardSection(viewModel: AppViewModel, projectsList: List<Project>) {
    var projectName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var github by remember { mutableStateOf("") }
    var liveDemo by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Add Personal / Professional Project", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                OutlinedTextField(
                    value = projectName,
                    onValueChange = { projectName = it },
                    label = { Text("Project Name") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Project Description") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )
                OutlinedTextField(
                    value = github,
                    onValueChange = { github = it },
                    label = { Text("GitHub Link (Optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = liveDemo,
                    onValueChange = { liveDemo = it },
                    label = { Text("Live Demo Link (Optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Button(
                    onClick = {
                        if (projectName.isNotBlank()) {
                            viewModel.addProject(Project(projectName, description, github, liveDemo))
                            projectName = ""
                            description = ""
                            github = ""
                            liveDemo = ""
                        }
                    },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Add Project")
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text("Added Projects:", fontWeight = FontWeight.Bold, fontSize = 14.sp)

        projectsList.forEachIndexed { index, proj ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(proj.projectName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(proj.description, fontSize = 12.sp, color = Color.DarkGray)
                        if (proj.github.isNotBlank()) Text("GitHub: ${proj.github}", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = { viewModel.removeProject(index) }) {
                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                    }
                }
            }
        }
    }
}

@Composable
fun ListInputSection(
    title: String,
    hint: String,
    items: List<String>,
    onAdd: (String) -> Unit,
    onRemove: (String) -> Unit
) {
    var textInput by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = textInput,
            onValueChange = { textInput = it },
            label = { Text(title) },
            placeholder = { Text(hint) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            trailingIcon = {
                IconButton(
                    onClick = {
                        if (textInput.isNotBlank()) {
                            onAdd(textInput)
                            textInput = ""
                        }
                    }
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
                }
            }
        )

        Text("Added $title:", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        items.forEach { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(item, fontSize = 14.sp)
                    IconButton(onClick = { onRemove(item) }) {
                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Remove", tint = Color.Red)
                    }
                }
            }
        }
    }
}

private fun getStepTitle(step: Int): String = when (step) {
    1 -> "Personal Details"
    2 -> "Profile Picture"
    3 -> "Professional Summary"
    4 -> "Education Qualifications"
    5 -> "Professional Experience"
    6 -> "Key Competencies & Skills"
    7 -> "Core Projects"
    8 -> "Certificates & Licenses"
    9 -> "Spoken Languages"
    10 -> "Interests & Passions"
    11 -> "References"
    else -> "Resume Wizard"
}

private fun getStepSubtitle(step: Int): String = when (step) {
    1 -> "Tell recruiters who you are and how they can reach you directly."
    2 -> "Include a professional high-resolution photo to boost engagement by 40%."
    3 -> "Describe your core experience, drive, and ultimate career objective."
    4 -> "Add college, university, high school, degrees, passing years, and results."
    5 -> "Detail company positions, durations, accomplishments, and responsibilities."
    6 -> "Add industry standard terms, technical expertise, and tool familiarity."
    7 -> "Outline dynamic projects, features, architecture details, and GitHub code."
    8 -> "List professional standard certifications or licenses you hold."
    9 -> "List languages you speak to stand out in global and remote job settings."
    10 -> "Add core interests, hobbies, or community involvement activities."
    11 -> "Add details of professional reference contacts who can endorse your skills."
    else -> "Complete all sections to craft an amazing ATS-friendly resume."
}

@Composable
fun FilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: @Composable () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = label,
        modifier = Modifier.testTag("filter_chip")
    )
}

private fun copyUriToInternalStorage(context: android.content.Context, uri: android.net.Uri): String? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val file = java.io.File(context.filesDir, "profile_photo_${System.currentTimeMillis()}.jpg")
        java.io.FileOutputStream(file).use { out ->
            inputStream.use { input ->
                input.copyTo(out)
            }
        }
        file.absolutePath
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

private fun saveBitmapToInternalStorage(context: android.content.Context, bitmap: android.graphics.Bitmap): String? {
    return try {
        val file = java.io.File(context.filesDir, "profile_photo_${System.currentTimeMillis()}.jpg")
        java.io.FileOutputStream(file).use { out ->
            bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 90, out)
        }
        file.absolutePath
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}
