package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.data.*
import com.example.model.*
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@JsonClass(generateAdapter = true)
data class GeminiAtsResponse(
    val score: Int = 75,
    val goodFormat: Boolean = true,
    val keywordsFeedback: String = "",
    val experienceFeedback: String = "",
    val recommendations: List<String> = emptyList()
)

enum class AppScreen {
    SPLASH,
    WELCOME,
    LANGUAGE_SELECT,
    THEME_SELECT,
    ACCOUNT_LOGIN,
    HOME,
    CREATE_RESUME_WIZARD,
    CHOOSE_TEMPLATE,
    LIVE_PREVIEW,
    ATS_CHECKER,
    COVER_LETTER_BUILDER,
    JOB_TRACKER,
    MY_DOCUMENTS,
    SETTINGS,
    TEMPLATES_GALLERY,
    ABOUT_DEVELOPER
}

data class OnboardingState(
    val currentSlideIndex: Int = 0
)

data class AtsResult(
    val score: Int = 70,
    val goodFormat: Boolean = true,
    val keywordsFeedback: String = "Include key technical skills matching your profile.",
    val experienceFeedback: String = "Ensure work experience is detailed with impact statements.",
    val recommendations: List<String> = listOf("Add Project Links", "Improve Executive Summary"),
    val originalReview: String = ""
)

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = AppRepository(database)

    // Data lists from Room
    val resumes: StateFlow<List<ResumeEntity>> = repository.resumes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val coverLetters: StateFlow<List<CoverLetterEntity>> = repository.coverLetters
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val jobs: StateFlow<List<JobTrackerEntity>> = repository.jobs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // UI Configuration States
    private val _currentScreen = MutableStateFlow(AppScreen.SPLASH)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _appLanguage = MutableStateFlow("en") // "en", "bn", "hi"
    val appLanguage: StateFlow<String> = _appLanguage.asStateFlow()

    private val _appTheme = MutableStateFlow("System") // "Light", "Dark", "System"
    val appTheme: StateFlow<String> = _appTheme.asStateFlow()

    private val _userAccount = MutableStateFlow("Offline") // "Offline" or logged-in username
    val userAccount: StateFlow<String> = _userAccount.asStateFlow()

    private val _onboardingState = MutableStateFlow(OnboardingState())
    val onboardingState: StateFlow<OnboardingState> = _onboardingState.asStateFlow()

    // Resume Wizard Draft State
    private val _wizardDraft = MutableStateFlow(ResumeEntity())
    val wizardDraft: StateFlow<ResumeEntity> = _wizardDraft.asStateFlow()

    private val _currentWizardStep = MutableStateFlow(1) // 1 to 11
    val currentWizardStep: StateFlow<Int> = _currentWizardStep.asStateFlow()

    // Active Selection for Preview / Editing
    private val _selectedResume = MutableStateFlow<ResumeEntity?>(null)
    val selectedResume: StateFlow<ResumeEntity?> = _selectedResume.asStateFlow()

    // Active Selection for Cover Letter
    private val _activeCoverLetter = MutableStateFlow(CoverLetterEntity())
    val activeCoverLetter: StateFlow<CoverLetterEntity> = _activeCoverLetter.asStateFlow()

    // Gemini Loading States
    private val _isGeneratingSummary = MutableStateFlow(false)
    val isGeneratingSummary: StateFlow<Boolean> = _isGeneratingSummary.asStateFlow()

    private val _isScanningAts = MutableStateFlow(false)
    val isScanningAts: StateFlow<Boolean> = _isScanningAts.asStateFlow()

    private val _atsResult = MutableStateFlow(AtsResult())
    val atsResult: StateFlow<AtsResult> = _atsResult.asStateFlow()

    // Alert or message state
    private val _uiMessage = MutableStateFlow<String?>(null)
    val uiMessage: StateFlow<String?> = _uiMessage.asStateFlow()

    fun clearUiMessage() {
        _uiMessage.value = null
    }

    // Screen navigation
    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun setLanguage(lang: String) {
        _appLanguage.value = lang
    }

    fun setTheme(theme: String) {
        _appTheme.value = theme
    }

    fun loginUser(username: String) {
        _userAccount.value = username
        _currentScreen.value = AppScreen.HOME
    }

    // Onboarding handlers
    fun nextSlide() {
        val current = _onboardingState.value.currentSlideIndex
        if (current < 2) {
            _onboardingState.value = _onboardingState.value.copy(currentSlideIndex = current + 1)
        } else {
            _currentScreen.value = AppScreen.LANGUAGE_SELECT
        }
    }

    fun skipOnboarding() {
        _currentScreen.value = AppScreen.LANGUAGE_SELECT
    }

    // Resume creation Wizard state updates
    fun startNewResume() {
        _wizardDraft.value = ResumeEntity(fullName = "Rahman") // default name as placeholder
        _currentWizardStep.value = 1
        _currentScreen.value = AppScreen.CREATE_RESUME_WIZARD
    }

    fun loadTemplate(jobTitle: String) {
        val template = com.example.model.TemplateData.getTemplate(jobTitle)
        _wizardDraft.value = template
        _currentWizardStep.value = 1
        _currentScreen.value = AppScreen.CREATE_RESUME_WIZARD
    }

    fun editResume(resume: ResumeEntity) {
        _wizardDraft.value = resume
        _currentWizardStep.value = 1
        _currentScreen.value = AppScreen.CREATE_RESUME_WIZARD
    }

    fun selectResumeForPreview(resume: ResumeEntity) {
        _selectedResume.value = resume
        _currentScreen.value = AppScreen.LIVE_PREVIEW
    }

    fun updatePersonalDetails(
        fullName: String, profession: String, phone: String, email: String,
        address: String, dob: String, nationality: String, photoUri: String? = null
    ) {
        _wizardDraft.value = _wizardDraft.value.copy(
            fullName = fullName, profession = profession, phone = phone, email = email,
            address = address, dob = dob, nationality = nationality, photoUri = photoUri
        )
    }

    fun updateProfessionalSummary(summary: String) {
        _wizardDraft.value = _wizardDraft.value.copy(professionalSummary = summary)
    }

    fun addEducation(edu: Education) {
        val currentList = _wizardDraft.value.education.toMutableList()
        currentList.add(edu)
        _wizardDraft.value = _wizardDraft.value.copy(education = currentList)
    }

    fun removeEducation(index: Int) {
        val currentList = _wizardDraft.value.education.toMutableList()
        if (index in currentList.indices) {
            currentList.removeAt(index)
            _wizardDraft.value = _wizardDraft.value.copy(education = currentList)
        }
    }

    fun addExperience(exp: Experience) {
        val currentList = _wizardDraft.value.experience.toMutableList()
        currentList.add(exp)
        _wizardDraft.value = _wizardDraft.value.copy(experience = currentList)
    }

    fun removeExperience(index: Int) {
        val currentList = _wizardDraft.value.experience.toMutableList()
        if (index in currentList.indices) {
            currentList.removeAt(index)
            _wizardDraft.value = _wizardDraft.value.copy(experience = currentList)
        }
    }

    fun addSkill(skill: String) {
        val currentList = _wizardDraft.value.skills.toMutableList()
        if (!currentList.contains(skill)) {
            currentList.add(skill)
            _wizardDraft.value = _wizardDraft.value.copy(skills = currentList)
        }
    }

    fun removeSkill(skill: String) {
        val currentList = _wizardDraft.value.skills.toMutableList()
        if (currentList.contains(skill)) {
            currentList.remove(skill)
            _wizardDraft.value = _wizardDraft.value.copy(skills = currentList)
        }
    }

    fun addProject(proj: Project) {
        val currentList = _wizardDraft.value.projects.toMutableList()
        currentList.add(proj)
        _wizardDraft.value = _wizardDraft.value.copy(projects = currentList)
    }

    fun removeProject(index: Int) {
        val currentList = _wizardDraft.value.projects.toMutableList()
        if (index in currentList.indices) {
            currentList.removeAt(index)
            _wizardDraft.value = _wizardDraft.value.copy(projects = currentList)
        }
    }

    fun addCertificate(cert: String) {
        val currentList = _wizardDraft.value.certificates.toMutableList()
        if (!currentList.contains(cert) && cert.isNotBlank()) {
            currentList.add(cert)
            _wizardDraft.value = _wizardDraft.value.copy(certificates = currentList)
        }
    }

    fun removeCertificate(cert: String) {
        val currentList = _wizardDraft.value.certificates.toMutableList()
        currentList.remove(cert)
        _wizardDraft.value = _wizardDraft.value.copy(certificates = currentList)
    }

    fun addLanguage(lang: String) {
        val currentList = _wizardDraft.value.languages.toMutableList()
        if (!currentList.contains(lang) && lang.isNotBlank()) {
            currentList.add(lang)
            _wizardDraft.value = _wizardDraft.value.copy(languages = currentList)
        }
    }

    fun removeLanguage(lang: String) {
        val currentList = _wizardDraft.value.languages.toMutableList()
        currentList.remove(lang)
        _wizardDraft.value = _wizardDraft.value.copy(languages = currentList)
    }

    fun addInterest(interest: String) {
        val currentList = _wizardDraft.value.interests.toMutableList()
        if (!currentList.contains(interest) && interest.isNotBlank()) {
            currentList.add(interest)
            _wizardDraft.value = _wizardDraft.value.copy(interests = currentList)
        }
    }

    fun removeInterest(interest: String) {
        val currentList = _wizardDraft.value.interests.toMutableList()
        currentList.remove(interest)
        _wizardDraft.value = _wizardDraft.value.copy(interests = currentList)
    }

    fun updateReference(ref: String) {
        _wizardDraft.value = _wizardDraft.value.copy(reference = ref)
    }

    fun updateTemplate(templateId: String) {
        _wizardDraft.value = _wizardDraft.value.copy(templateId = templateId)
        _selectedResume.value = _selectedResume.value?.copy(templateId = templateId)
    }

    fun wizardNextStep() {
        val current = _currentWizardStep.value
        if (current < 11) {
            _currentWizardStep.value = current + 1
        } else {
            // Reached template selection
            _currentScreen.value = AppScreen.CHOOSE_TEMPLATE
        }
    }

    fun wizardPrevStep() {
        val current = _currentWizardStep.value
        if (current > 1) {
            _currentWizardStep.value = current - 1
        }
    }

    fun setWizardStep(step: Int) {
        if (step in 1..11) {
            _currentWizardStep.value = step
        }
    }

    fun saveResumeDraft() {
        viewModelScope.launch {
            val draft = _wizardDraft.value.copy(lastModifiedTimestamp = System.currentTimeMillis())
            val id = repository.insertResume(draft)
            _wizardDraft.value = draft.copy(id = id.toInt())
            _selectedResume.value = _wizardDraft.value
            _uiMessage.value = "Resume Saved successfully!"
            _currentScreen.value = AppScreen.HOME
        }
    }

    fun deleteResume(resume: ResumeEntity) {
        viewModelScope.launch {
            repository.deleteResume(resume)
            _uiMessage.value = "Resume Deleted"
        }
    }

    // Cover Letter management
    fun startNewCoverLetter() {
        _activeCoverLetter.value = CoverLetterEntity()
        _currentScreen.value = AppScreen.COVER_LETTER_BUILDER
    }

    fun selectCoverLetter(coverLetter: CoverLetterEntity) {
        _activeCoverLetter.value = coverLetter
        _currentScreen.value = AppScreen.COVER_LETTER_BUILDER
    }

    fun saveCoverLetter(company: String, hr: String, position: String, text: String, template: String) {
        viewModelScope.launch {
            val cl = _activeCoverLetter.value.copy(
                companyName = company,
                hrName = hr,
                position = position,
                customContent = text,
                templateName = template,
                timestamp = System.currentTimeMillis()
            )
            repository.insertCoverLetter(cl)
            _uiMessage.value = "Cover Letter Saved!"
            _currentScreen.value = AppScreen.HOME
        }
    }

    fun deleteCoverLetter(cl: CoverLetterEntity) {
        viewModelScope.launch {
            repository.deleteCoverLetter(cl)
            _uiMessage.value = "Cover Letter Deleted"
        }
    }

    // Job tracker management
    fun saveJob(company: String, position: String, status: String, date: String) {
        viewModelScope.launch {
            val job = JobTrackerEntity(
                company = company,
                position = position,
                status = status,
                date = date,
                timestamp = System.currentTimeMillis()
            )
            repository.insertJob(job)
            _uiMessage.value = "Job Application Added!"
        }
    }

    fun deleteJob(job: JobTrackerEntity) {
        viewModelScope.launch {
            repository.deleteJob(job)
            _uiMessage.value = "Job Removed"
        }
    }

    // GEMINI INTEGRATION
    fun generateSummaryWithGemini() {
        viewModelScope.launch {
            _isGeneratingSummary.value = true
            val draft = _wizardDraft.value
            val prompt = """
                Write a professional, attractive resume executive summary for a person with the following details:
                Name: ${draft.fullName}
                Profession: ${draft.profession}
                Skills: ${draft.skills.joinToString(", ")}
                Education: ${draft.education.joinToString { "${it.degree} from ${it.college}" }}
                Experience: ${draft.experience.joinToString { "${it.position} at ${it.company}" }}
                Ensure the summary is highly professional, ATS friendly, and about 3-4 sentences long. Return ONLY the summary text, with no wrappers, markdown or extra explanations.
            """.trimIndent()

            val apiKey = BuildConfig.GEMINI_API_KEY
            if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
                // Return realistic mock
                kotlinx.coroutines.delay(1500)
                _wizardDraft.value = _wizardDraft.value.copy(
                    professionalSummary = "Passionate ${draft.profession ?: "Professional"} with expertise in ${if(draft.skills.isNotEmpty()) draft.skills.take(3).joinToString(", ") else "Core Concepts"}. Committed to driving innovation and delivering high-quality results. Seeking to leverage strong background in ${if(draft.education.isNotEmpty()) draft.education.first().degree else "relevant studies"} to contribute to challenging corporate goals."
                )
                _isGeneratingSummary.value = false
                _uiMessage.value = "Summary generated offline (API Key not configured)"
                return@launch
            }

            try {
                val response = GeminiClient.api.generateContent(
                    apiKey,
                    GeminiRequest(
                        contents = listOf(GeminiContent(parts = listOf(GeminiPart(text = prompt)))),
                        generationConfig = GeminiConfig(temperature = 0.7f)
                    )
                )
                val summaryText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                if (!summaryText.isNullOrBlank()) {
                    _wizardDraft.value = _wizardDraft.value.copy(professionalSummary = summaryText.trim())
                    _uiMessage.value = "Summary generated using Gemini AI!"
                } else {
                    _uiMessage.value = "Could not generate summary. Check API configuration."
                }
            } catch (e: Exception) {
                _uiMessage.value = "Error: ${e.message}"
            } finally {
                _isGeneratingSummary.value = false
            }
        }
    }

    fun scanResumeWithGemini(resume: ResumeEntity) {
        viewModelScope.launch {
            _isScanningAts.value = true
            val prompt = """
                Analyze the following resume details for Applicant Tracking System (ATS) compatibility:
                Name: ${resume.fullName}
                Profession: ${resume.profession}
                Summary: ${resume.professionalSummary}
                Skills: ${resume.skills.joinToString(", ")}
                Education: ${resume.education.joinToString { "${it.degree} from ${it.college} in ${it.year} with GPA ${it.gpa}" }}
                Experience: ${resume.experience.joinToString { "${it.position} at ${it.company} located in ${it.location} from ${it.startDate} to ${it.endDate} with description ${it.description}" }}
                Projects: ${resume.projects.joinToString { "${it.projectName} - ${it.description} (Github: ${it.github}, Demo: ${it.liveDemo})" }}
                Certificates: ${resume.certificates.joinToString(", ")}
                Languages: ${resume.languages.joinToString(", ")}

                Evaluate and score out of 100. Write a structured response in JSON format containing:
                {
                  "score": Int,
                  "goodFormat": Boolean,
                  "keywordsFeedback": "string content",
                  "experienceFeedback": "string content",
                  "recommendations": ["string", "string"]
                }
                Make the recommendations highly specific to their profession. Return ONLY valid JSON and nothing else.
            """.trimIndent()

            val apiKey = BuildConfig.GEMINI_API_KEY
            if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
                // Return high-fidelity dynamic fallback based on completed sections
                kotlinx.coroutines.delay(1500)
                val baseScore = 40
                var score = baseScore
                val recs = mutableListOf<String>()
                var format = true

                if (resume.professionalSummary.length > 20) score += 10 else recs.add("Improve Professional Summary length and depth.")
                if (resume.education.isNotEmpty()) score += 15 else recs.add("Add your highest academic degree details.")
                if (resume.experience.isNotEmpty()) score += 15 else recs.add("Add professional work history / experiences.")
                if (resume.skills.size >= 5) score += 10 else recs.add("Add at least 5 standard skills matching your career field.")
                if (resume.projects.isNotEmpty()) score += 10 else recs.add("Add Github project repository links.")

                if (resume.phone.isBlank() || resume.email.isBlank()) {
                    format = false
                    recs.add("Ensure direct contact info (Email and Phone) are completely filled.")
                }

                _atsResult.value = AtsResult(
                    score = minOf(score, 100),
                    goodFormat = format,
                    keywordsFeedback = if (resume.skills.size >= 5) "✔ Excellent keyword density matching ${resume.profession} requirements." else "⚠ Improve keyword density by adding industry standard tools and competencies.",
                    experienceFeedback = if (resume.experience.isNotEmpty()) "✔ Experience entries are well structured with timelines." else "⚠ Add quantifiable achievements to your work history.",
                    recommendations = recs.ifEmpty { listOf("Add premium cover letter to matching application.", "Keep resume to a single page limit.") }
                )
                // Update atsScore in database
                viewModelScope.launch {
                    repository.insertResume(resume.copy(atsScore = minOf(score, 100)))
                }

                _isScanningAts.value = false
                _uiMessage.value = "ATS Scanned Offline (using on-device rule evaluation)"
                return@launch
            }

            try {
                val response = GeminiClient.api.generateContent(
                    apiKey,
                    GeminiRequest(
                        contents = listOf(GeminiContent(parts = listOf(GeminiPart(text = prompt)))),
                        generationConfig = GeminiConfig(responseMimeType = "application/json", temperature = 0.2f)
                    )
                )
                val rawJson = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                if (!rawJson.isNullOrBlank()) {
                    val moshi = Moshi.Builder().build()
                    val adapter = moshi.adapter(GeminiAtsResponse::class.java)
                    val responseObj = adapter.fromJson(rawJson)
                    if (responseObj != null) {
                        _atsResult.value = AtsResult(
                            score = responseObj.score,
                            goodFormat = responseObj.goodFormat,
                            keywordsFeedback = responseObj.keywordsFeedback,
                            experienceFeedback = responseObj.experienceFeedback,
                            recommendations = responseObj.recommendations,
                            originalReview = rawJson
                        )
                        // Save score in database
                        repository.insertResume(resume.copy(atsScore = responseObj.score))
                        _uiMessage.value = "ATS Evaluation Completed with Gemini!"
                    } else {
                        _uiMessage.value = "Error parsing response from Gemini."
                    }
                } else {
                    _uiMessage.value = "Could not scan resume. Gemini returned empty response."
                }
            } catch (e: Exception) {
                _uiMessage.value = "Error: ${e.message}"
            } finally {
                _isScanningAts.value = false
            }
        }
    }
}
