package com.example.model

import com.example.data.ResumeEntity

object TemplateData {
    val categories = listOf(
        "Technology" to listOf(
            "Software Engineer", "Android Developer", "Web Developer", "DevOps Engineer", 
            "Data Scientist", "UI/UX Designer", "QA Engineer", "AI/ML Engineer"
        ),
        "Business & Admin" to listOf(
            "Project Manager", "Product Manager", "Business Analyst", "Marketing Manager", 
            "HR Manager", "Accountant", "Financial Analyst", "Executive Assistant"
        ),
        "Healthcare" to listOf(
            "Registered Nurse", "General Physician", "Pharmacist", "Dentist", 
            "Physical Therapist", "Medical Assistant"
        ),
        "Engineering" to listOf(
            "Civil Engineer", "Electrical Engineer", "Mechanical Engineer", "Chemical Engineer", 
            "Architect"
        ),
        "Education" to listOf(
            "High School Teacher", "University Professor", "Academic Tutor", "Librarian", 
            "School Counselor"
        ),
        "Creative & Media" to listOf(
            "Graphic Designer", "Content Writer", "Digital Marketer", "Video Editor", 
            "Photographer", "SEO Specialist", "Social Media Manager"
        ),
        "Service & Others" to listOf(
            "Professional Chef", "Sales Associate", "Legal Counsel", "Customer Success Manager",
            "Operations Analyst", "Event Coordinator", "Gym Trainer", "Real Estate Agent",
            "Electrician", "Plumber", "Flight Attendant", "Technical Recruiter",
            "Warehouse Manager", "Logistics Coordinator"
        )
    )

    fun getTemplate(jobTitle: String): ResumeEntity {
        return when (jobTitle) {
            "Software Engineer" -> ResumeEntity(
                fullName = "Arif Hasan",
                profession = "Senior Software Engineer",
                phone = "+880 1711-223344",
                email = "arif.hasan@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Result-driven Senior Software Engineer with 5+ years of experience designing, building, and optimizing high-scalability web systems. Expert in Java, Kotlin, and modern cloud microservices.",
                skills = listOf("Java", "Kotlin", "Spring Boot", "AWS", "Docker", "RESTful APIs", "SQL"),
                education = listOf(Education("University of Dhaka", "B.Sc. in Computer Science", "2018", "3.85")),
                experience = listOf(
                    Experience("NexTech Solutions", "Senior Developer", "Dhaka", "2021", "Present", "Lead a team of 5 developers to rewrite a legacy billing system, reducing processing latency by 45%."),
                    Experience("SoftWind Corp", "Software Engineer", "Dhaka", "2018", "2021", "Developed scalable features for enterprise cloud databases and resolved core synchronization bugs.")
                ),
                projects = listOf(Project("CloudSync Engine", "High-performance data sync utility with full failure recovery.", "github.com/arif/cloudsync", ""))
            )
            "Android Developer" -> ResumeEntity(
                fullName = "Naimur Rahman",
                profession = "Android Developer",
                phone = "+880 1812-345678",
                email = "naimur@email.com",
                address = "Chittagong, Bangladesh",
                professionalSummary = "Passionate Android Developer focusing on elegant Jetpack Compose layouts, Clean Architecture (MVVM), Coroutines, and local Room databases. Committed to visual polish and zero-lag performance.",
                skills = listOf("Kotlin", "Android SDK", "Jetpack Compose", "Room Database", "Coroutines", "Dagger Hilt", "Git"),
                education = listOf(Education("CUET", "B.Sc. in Computer Science & Engineering", "2020", "3.72")),
                experience = listOf(Experience("AppCraft Studio", "Junior Android Developer", "Chittagong", "2020", "Present", "Developed 3+ Material Design apps from scratch, achieving a 4.8 average rating on Play Store.")),
                projects = listOf(Project("Material Notes", "Offline notes app with dynamic Material You themes and Room persistence.", "github.com/naimur/material-notes", ""))
            )
            "Web Developer" -> ResumeEntity(
                fullName = "Rashedul Islam",
                profession = "Full-Stack Web Developer",
                phone = "+880 1613-445566",
                email = "rashed@email.com",
                address = "Sylhet, Bangladesh",
                professionalSummary = "Dynamic Full-Stack Web Developer specialized in React, Node.js, Next.js, and TypeScript. Expert at translating visual mockups into pixel-perfect responsive web designs.",
                skills = listOf("React.js", "Next.js", "Node.js", "Express", "TypeScript", "Tailwind CSS", "MongoDB"),
                education = listOf(Education("SUST", "B.Sc. in Software Engineering", "2019", "3.68")),
                experience = listOf(Experience("ByteWave Technologies", "Web Engineer", "Sylhet", "2019", "Present", "Designed and maintained full-scale e-commerce storefronts servicing 10k+ active daily shoppers.")),
                projects = listOf(Project("DevPortfolio Hub", "Stunning portfolio generator using Next.js Server Components.", "github.com/rashed/devport", ""))
            )
            "DevOps Engineer" -> ResumeEntity(
                fullName = "Kamrul Islam",
                profession = "Lead DevOps Engineer",
                phone = "+880 1514-556677",
                email = "kamrul.devops@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Dedicated Infrastructure and Systems Engineer with expert-level command of Kubernetes, Terraform, AWS, and secure CI/CD pipelines.",
                skills = listOf("Kubernetes", "Docker", "AWS", "Terraform", "CI/CD (Jenkins)", "Linux Bash", "Prometheus"),
                education = listOf(Education("IUT", "B.Sc. in CSE", "2017", "3.55")),
                experience = listOf(Experience("SysOps Global", "Lead Infrastructure Engineer", "Dhaka", "2017", "Present", "Automated environment provisioning, saving 30% on infrastructure bills and reducing deployment errors by 90%."))
            )
            "Data Scientist" -> ResumeEntity(
                fullName = "Nusrat Jahan",
                profession = "Data Scientist",
                phone = "+880 1715-667788",
                email = "nusrat.ds@email.com",
                address = "Rajshahi, Bangladesh",
                professionalSummary = "Analytically minded Data Scientist with extensive expertise in machine learning models, statistical analysis, and predictive forecasting.",
                skills = listOf("Python", "Pandas & NumPy", "Scikit-Learn", "SQL", "Tableau", "TensorFlow", "A/B Testing"),
                education = listOf(Education("RUET", "B.Sc. in CSE", "2018", "3.90")),
                experience = listOf(Experience("Insight Analytics Ltd", "Senior Data Analyst", "Dhaka", "2018", "Present", "Built customized customer churn prediction algorithms with an overall accuracy of 92%."))
            )
            "UI/UX Designer" -> ResumeEntity(
                fullName = "Sabbir Ahmed",
                profession = "Senior UI/UX Designer",
                phone = "+880 1916-778899",
                email = "sabbir.design@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Creative UI/UX Designer with a heavy emphasis on typography, dynamic layout alignment, design systems, and rapid prototyping.",
                skills = listOf("Figma", "Adobe XD", "Illustrator", "Prototyping", "Design Systems", "User Research", "Wireframing"),
                education = listOf(Education("AUST", "B.Sc. in CSE", "2019", "3.45")),
                experience = listOf(Experience("Creative Pixels Studio", "UI/UX Lead", "Dhaka", "2019", "Present", "Redesigned native mobile apps, resulting in a 35% growth in mobile-first user conversion rates."))
            )
            "QA Engineer" -> ResumeEntity(
                fullName = "Farhana Yasmin",
                profession = "Quality Assurance Engineer",
                phone = "+880 1817-889900",
                email = "farhana.qa@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Detail-focused QA Engineer with comprehensive expertise in manual testing, automated frameworks (Selenium, Appium), and API verification.",
                skills = listOf("Selenium", "TestNG", "Postman", "Jira", "Manual Testing", "Python Test Suite", "SQL"),
                education = listOf(Education("MIST", "B.Sc. in CSE", "2020", "3.60")),
                experience = listOf(Experience("AlphaTech Labs", "QA Specialist", "Dhaka", "2020", "Present", "Authored over 800 reusable automated regression test cases, cutting system release validation time in half."))
            )
            "AI/ML Engineer" -> ResumeEntity(
                fullName = "Tariqul Islam",
                profession = "AI/ML Engineer",
                phone = "+880 1718-990011",
                email = "tariq.ai@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Passionate Artificial Intelligence Engineer specializing in neural networks, Large Language Model (LLM) fine-tuning, and computer vision systems.",
                skills = listOf("Python", "PyTorch", "TensorFlow", "Hugging Face", "NLP", "OpenCV", "Docker"),
                education = listOf(Education("University of Dhaka", "M.Sc. in Computer Science", "2021", "3.92")),
                experience = listOf(Experience("NeuroFlow AI", "ML Research Scientist", "Dhaka", "2021", "Present", "Engineered and deployed a domain-specific conversational AI chatbot resolving 60% of automated user issues."))
            )
            "Project Manager" -> ResumeEntity(
                fullName = "Jahid Hasan",
                profession = "Senior IT Project Manager",
                phone = "+880 1619-001122",
                email = "jahid.pm@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "PMP-certified Senior Project Manager with a proven record of coordinating cross-functional engineering teams to deliver high-impact software projects.",
                skills = listOf("Agile/Scrum", "Jira & Confluence", "Resource Allocation", "Risk Management", "MS Project", "Stakeholder Communication"),
                education = listOf(Education("Brac University", "MBA in Operations Management", "2016", "3.75")),
                experience = listOf(Experience("Global Tech Corp", "Senior Technical Project Manager", "Dhaka", "2018", "Present", "Successfully orchestrated 12+ enterprise software releases, consistently meeting 100% of deadline parameters."))
            )
            "Product Manager" -> ResumeEntity(
                fullName = "Anika Tabassum",
                profession = "Product Manager",
                phone = "+880 1510-112233",
                email = "anika.pm@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "User-centric Product Manager experienced in shaping product roadmaps, detailing functional PRDs, and driving post-launch user growth metrics.",
                skills = listOf("Product Strategy", "PRD Writing", "User Growth", "Mixpanel", "SQL Analytics", "Agile Roadmap", "Competitive Analysis"),
                education = listOf(Education("North South University", "BBA in Marketing", "2017", "3.80")),
                experience = listOf(Experience("FinTech Hub Bangladesh", "Product Owner", "Dhaka", "2019", "Present", "Launched a micro-lending consumer credit wallet that onboarded 500k+ active accounts within 6 months."))
            )
            "Business Analyst" -> ResumeEntity(
                fullName = "Mahmudur Rahman",
                profession = "Senior Business Analyst",
                phone = "+880 1712-223344",
                email = "mahmud.ba@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Analytical Business Analyst with deep competence in mapping business operations, refining stakeholder requirements, and evaluating data trends.",
                skills = listOf("SQL", "Tableau", "Process Mapping", "UML Modeling", "Advanced Excel", "Requirement Gathering"),
                education = listOf(Education("Jahangirnagar University", "B.Sc. in Finance & Banking", "2015", "3.65")),
                experience = listOf(Experience("Apex Consulting", "Business Analyst Lead", "Dhaka", "2016", "Present", "Designed automated performance dashboards, optimizing corporate cost allocation by 15%."))
            )
            "Marketing Manager" -> ResumeEntity(
                fullName = "Tanvir Rahman",
                profession = "Digital Marketing Manager",
                phone = "+880 1913-334455",
                email = "tanvir.mkt@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Innovative Marketing Manager with 6+ years of success crafting omni-channel campaigns, brand frameworks, and conversion funnels.",
                skills = listOf("Google Ads", "Facebook Meta Business Suite", "SEO / SEM", "Brand Strategy", "Content Marketing", "HubSpot", "Google Analytics"),
                education = listOf(Education("East West University", "BBA in Marketing", "2016", "3.58")),
                experience = listOf(Experience("Innova Brand Agency", "Marketing Director", "Dhaka", "2019", "Present", "Led high-impact consumer product launches, increasing total online lead acquisition rate by 80%."))
            )
            "HR Manager" -> ResumeEntity(
                fullName = "Sadia Islam",
                profession = "Human Resources Manager",
                phone = "+880 1814-445566",
                email = "sadia.hr@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Empathetic, result-focused HR professional specialized in strategic recruitment, workplace culture enhancement, and performance management.",
                skills = listOf("Talent Acquisition", "Employee Relations", "HRIS Software", "Performance Appraisals", "Conflict Resolution", "Onboarding Programs"),
                education = listOf(Education("Independent University, Bangladesh", "BBA in Human Resource Management", "2015", "3.70")),
                experience = listOf(Experience("Prime Group Ltd", "Senior HR Specialist", "Dhaka", "2017", "Present", "Successfully grew employee size from 80 to 240, while lowering team attrition levels by 25%."))
            )
            "Accountant" -> ResumeEntity(
                fullName = "Imran Chowdhury",
                profession = "Chartered Accountant",
                phone = "+880 1615-556677",
                email = "imran.ca@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Certified Chartered Accountant offering strict precision in asset tracking, tax auditing, budget reconciliation, and statutory financial reporting.",
                skills = listOf("QuickBooks", "Xero", "Financial Reporting", "Tax Planning", "Auditing", "MS Excel Advanced", "Payroll"),
                education = listOf(Education("University of Dhaka", "BBA in Accounting", "2014", "3.82")),
                experience = listOf(Experience("Chowdhury & Co. Audit", "Senior Accountant", "Dhaka", "2016", "Present", "Managed compliance audits for 15+ prominent mid-sized companies, minimizing audit errors by 100%."))
            )
            "Financial Analyst" -> ResumeEntity(
                fullName = "Riaz Uddin",
                profession = "Financial Analyst",
                phone = "+880 1516-667788",
                email = "riaz.finance@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Detail-focused Financial Analyst with a strong track record modeling investments, analyzing portfolios, and estimating cash flow parameters.",
                skills = listOf("Financial Modeling", "Valuation Models", "Market Trend Analysis", "VBA & Excel", "Python for Finance", "Data Visualizer"),
                education = listOf(Education("NSU", "B.Sc. in Economics & Finance", "2017", "3.78")),
                experience = listOf(Experience("Zenith Capital Advisory", "Lead Financial Analyst", "Dhaka", "2018", "Present", "Structured predictive model valuations for 8 mergers & acquisitions transactions worth over $25M."))
            )
            "Executive Assistant" -> ResumeEntity(
                fullName = "Mitu Akhter",
                profession = "Executive Assistant",
                phone = "+880 1717-778899",
                email = "mitu.ea@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Highly organized Executive Assistant with 4+ years of experience providing tactical administrative support to high-profile executive officers.",
                skills = listOf("Calendar Management", "Travel Coordination", "Minutes & Reporting", "Google Workspace", "Business Email", "Event Planning"),
                education = listOf(Education("Dhaka City College", "BA in English Literature", "2018", "3.40")),
                experience = listOf(Experience("Sovereign Holdings", "Executive Assistant to CEO", "Dhaka", "2019", "Present", "Streamlined corporate meeting structures and coordinated internal leadership communications flawlessly."))
            )
            "Registered Nurse" -> ResumeEntity(
                fullName = "Sultana Razia",
                profession = "Registered Nurse (RN)",
                phone = "+880 1918-889900",
                email = "sultana.nurse@email.com",
                address = "Sylhet, Bangladesh",
                professionalSummary = "Compassionate Registered Nurse with 5+ years of extensive clinical experience in emergency care, patient triaging, and drug administration.",
                skills = listOf("Patient Triage", "Emergency Response", "Surgical Prep", "EHR Systems", "ICU Monitoring", "Wound Care", "Team Communication"),
                education = listOf(Education("Sylhet Nursing College", "B.Sc. in Nursing", "2016", "3.60")),
                experience = listOf(Experience("Sylhet MAG Osmani Medical Hospital", "Emergency Room Nurse", "Sylhet", "2017", "Present", "Administered high-quality bedside care to an average of 25+ critical emergency patients daily."))
            )
            "General Physician" -> ResumeEntity(
                fullName = "Dr. Asif Iqbal",
                profession = "General Physician (MBBS)",
                phone = "+880 1819-990011",
                email = "dr.asifiqbal@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Dedicated medical practitioner focused on preventive healthcare, thorough patient diagnostics, pediatric care, and primary health guidance.",
                skills = listOf("Primary Health Care", "Patient Diagnostics", "Pediatrics", "Clinical Management", "Chronic Disease Care", "Telemedicine"),
                education = listOf(Education("Dhaka Medical College", "MBBS / Doctor of Medicine", "2014", "Passed")),
                experience = listOf(Experience("Medica Diagnostic Center", "Consultant Physician", "Dhaka", "2016", "Present", "Analyzed and guided over 12,000 unique outpatients on health restoration, maintaining stellar patient satisfaction."))
            )
            "Pharmacist" -> ResumeEntity(
                fullName = "Monirul Islam",
                profession = "Clinical Pharmacist",
                phone = "+880 1710-112244",
                email = "monir.pharmacy@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Rigorous Pharmacist with deep expertise in checking drug interactions, precise medication compounding, and counseling patients.",
                skills = listOf("Medication Compounding", "Drug Interaction Check", "Inventory Control", "Patient Counseling", "Pharmacovigilance", "Regulatory Compliance"),
                education = listOf(Education("University of Dhaka", "Bachelor of Pharmacy (B.Pharm)", "2016", "3.75")),
                experience = listOf(Experience("Lazz Pharma Ltd", "Chief Pharmacist", "Dhaka", "2016", "Present", "Managed daily inventory of over 10k distinct medications and cross-checked thousands of medical prescriptions."))
            )
            "Dentist" -> ResumeEntity(
                fullName = "Dr. Farzana Chowdhury",
                profession = "Dental Surgeon (BDS)",
                phone = "+880 1611-223355",
                email = "dr.farzana.dentist@email.com",
                address = "Chittagong, Bangladesh",
                professionalSummary = "Dentist with specialized skills in restorative dental surgery, complex root canal therapies, crowns, and oral cosmetic enhancements.",
                skills = listOf("Root Canal Therapy", "Dental Restorations", "Oral Surgery", "Cosmetic Dentistry", "Patient Care", "Dental Radiography"),
                education = listOf(Education("Chittagong Medical College", "Bachelor of Dental Surgery (BDS)", "2015", "Passed")),
                experience = listOf(Experience("Smile Dental Care", "Senior Dental Associate", "Chittagong", "2017", "Present", "Performed hundreds of dental restoration and root canal procedures safely, prioritizing client comfort."))
            )
            "Physical Therapist" -> ResumeEntity(
                fullName = "Sumon Ahmed",
                profession = "Physiotherapist",
                phone = "+880 1512-334455",
                email = "sumon.physical@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Resourceful Physical Therapist offering custom rehabilitation therapy regimens for sports injuries, spinal trauma, and muscular alignment recovery.",
                skills = listOf("Manual Therapy", "Sports Injury Rehab", "Pain Management", "Exercise Prescription", "Kinesiology", "Myofascial Release"),
                education = listOf(Education("CRP Savar", "B.Sc. in Physiotherapy", "2016", "3.62")),
                experience = listOf(Experience("CRP Rehabilitation Center", "Senior Physiotherapist", "Savar", "2016", "Present", "Successfully rehabilitated over 450 sports injury patients back to active physical competition."))
            )
            "Medical Assistant" -> ResumeEntity(
                fullName = "Lipa Begum",
                profession = "Certified Medical Assistant",
                phone = "+880 1713-445577",
                email = "lipa.ma@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Multitasking Medical Assistant skilled in organizing clinical workflows, recording primary vitals, and maintaining secure digital patient records.",
                skills = listOf("Vital Sign Recording", "Patient Preparation", "Phlebotomy", "EHR Entry", "Sterilization Protocols", "Appointment Management"),
                education = listOf(Education("State College of Health Technology", "Diploma in Medical Technology", "2019", "3.50")),
                experience = listOf(Experience("Dhaka Health Clinic", "Clinical Medical Assistant", "Dhaka", "2019", "Present", "Recorded precise patient histories and prepared clinical examination rooms, speeding up provider throughput by 20%."))
            )
            "Civil Engineer" -> ResumeEntity(
                fullName = "Tanveer Hasan",
                profession = "Structural Civil Engineer",
                phone = "+880 1914-556688",
                email = "tanveer.civil@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Safety-focused Civil Engineer offering 6+ years of expertise managing bridge, highway, and skyscraper structural concrete calculations.",
                skills = listOf("AutoCAD", "ETABS", "STAAD Pro", "Project Estimating", "Site Inspection", "Concrete Design", "Material Quality Check"),
                education = listOf(Education("BUET", "B.Sc. in Civil Engineering", "2015", "3.80")),
                experience = listOf(Experience("Structural Design Ltd", "Lead Structural Project Engineer", "Dhaka", "2016", "Present", "Oversaw concrete testing and load-bearing design for 5 commercial multi-story commercial plazas."))
            )
            "Electrical Engineer" -> ResumeEntity(
                fullName = "Imtiaz Ahmed",
                profession = "Electrical Engineer",
                phone = "+880 1815-667799",
                email = "imtiaz.ee@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Electrical Systems Engineer specialized in PLC programming, smart power grid distribution configurations, and hardware board troubleshooting.",
                skills = listOf("PLC Programming", "Circuit Design", "Power Grid Distribution", "MATLAB", "SCADA Systems", "Hardware Troubleshooting"),
                education = listOf(Education("BUET", "B.Sc. in EEE", "2017", "3.75")),
                experience = listOf(Experience("EnergyPac Bangladesh", "Electrical Design Engineer", "Dhaka", "2017", "Present", "Configured and calibrated power substation transformers, ensuring continuous power distribution to 5 industrial parks."))
            )
            "Mechanical Engineer" -> ResumeEntity(
                fullName = "Kazi Sayed",
                profession = "Mechanical Engineer",
                phone = "+880 1716-778800",
                email = "sayed.mech@email.com",
                address = "Chittagong, Bangladesh",
                professionalSummary = "Problem-solving Mechanical Engineer specialized in designing industrial HVAC systems, automated robotics arms, and thermo-fluid modeling.",
                skills = listOf("SolidWorks", "Ansys fluent", "Thermodynamics", "HVAC Design", "Machining Layouts", "Automated Robotics"),
                education = listOf(Education("RUET", "B.Sc. in Mechanical Engineering", "2016", "3.66")),
                experience = listOf(Experience("Chittagong Heavy Industry Ltd", "Design Mechanical Engineer", "Chittagong", "2016", "Present", "Spearheaded the redesign of heavy-duty conveyer belts, increasing industrial manufacturing yields by 18%."))
            )
            "Chemical Engineer" -> ResumeEntity(
                fullName = "Rasheda Akter",
                profession = "Process Chemical Engineer",
                phone = "+880 1617-889911",
                email = "rasheda.chem@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Process-oriented Chemical Engineer with rich experience optimizing industrial reactors, waste purification systems, and oil refining algorithms.",
                skills = listOf("Aspen Plus", "Chemical Reactor Design", "Thermodynamic Separation", "Process Control Systems", "Industrial Waste Treatment"),
                education = listOf(Education("BUET", "B.Sc. in Chemical Engineering", "2015", "3.70")),
                experience = listOf(Experience("PetroBangla Corp", "Process Refinery Engineer", "Dhaka", "2016", "Present", "Formulated custom chemical separation formulas, reducing primary catalytic operational expenses by 12%."))
            )
            "Architect" -> ResumeEntity(
                fullName = "Nabila Rahman",
                profession = "Architectural Designer",
                phone = "+880 1518-990022",
                email = "nabila.arch@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Architect with a passion for designing sustainable eco-friendly structures, spatial planning, and high-fidelity 3D modeling.",
                skills = listOf("Revit Architecture", "Google SketchUp", "V-Ray Rendering", "3D Max", "Urban Spatial Planning", "Sustainable Design"),
                education = listOf(Education("BUET", "Bachelor of Architecture (B.Arch)", "2015", "3.78")),
                experience = listOf(Experience("GreenSpace Architects", "Senior Architectural Designer", "Dhaka", "2016", "Present", "Developed interior and exterior spatial layouts for 4 green housing complexes featuring low carbon outputs."))
            )
            "High School Teacher" -> ResumeEntity(
                fullName = "Selim Al Deen",
                profession = "High School Physics Teacher",
                phone = "+880 1719-001133",
                email = "selim.teacher@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Dedicated Educator with a strong commitment to science learning, interactive student activities, and modern digital tutoring approaches.",
                skills = listOf("Physics Pedagogy", "Curriculum Design", "Classroom Management", "Interactive Teaching", "Zoom/Teams Tutors"),
                education = listOf(Education("Dhaka Teachers Training College", "M.Ed in Science Education", "2015", "3.80")),
                experience = listOf(Experience("Maple Leaf International School", "Physics Teacher", "Dhaka", "2016", "Present", "Designed fun lab experiments that boosted average physics exam grades by 15% across classes."))
            )
            "University Professor" -> ResumeEntity(
                fullName = "Dr. Shafiul Alam",
                profession = "Assistant Professor of CSE",
                phone = "+880 1910-112255",
                email = "shafiul.professor@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Academic Scholar and researcher focused on publication of scientific articles in peer-reviewed journals and instructing graduate computer courses.",
                skills = listOf("Academic Research", "Journal Writing", "Data Science Instruction", "Graduate Advising", "Grant Proposals"),
                education = listOf(Education("University of Tokyo", "Ph.D. in Computer Engineering", "2018", "Passed")),
                experience = listOf(Experience("Brac University", "Assistant Professor", "Dhaka", "2018", "Present", "Instructed over 1200 undergraduate engineers in Data Structures and Algorithms courses, securing research grants of $50k."))
            )
            "Academic Tutor" -> ResumeEntity(
                fullName = "Faisal Ahmed",
                profession = "Senior Academic Tutor",
                phone = "+880 1811-223366",
                email = "faisal.tutor@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Empathetic Tutor offering structured mathematics and chemistry test preparation courses for college entrance assessments.",
                skills = listOf("Advanced Calculus", "Organic Chemistry", "SAT/ACT Prep", "Adaptive Learning Methods", "Student Mentoring"),
                education = listOf(Education("Dhaka College", "B.Sc. in Mathematics", "2019", "3.60")),
                experience = listOf(Experience("Apex Elite Tutors", "Lead Mathematics Tutor", "Dhaka", "2020", "Present", "Mentored 120+ students, helping them raise their average standardized test math scores by 20%."))
            )
            "Librarian" -> ResumeEntity(
                fullName = "Nasrin Sultana",
                profession = "Digital Librarian",
                phone = "+880 1612-334466",
                email = "nasrin.library@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Librarian experienced in maintaining digital cataloging systems, managing archives, and coordinating community literacy projects.",
                skills = listOf("Digital Cataloging", "Archive Management", "Database Systems", "Information Sourcing", "Literacy Outreach"),
                education = listOf(Education("University of Dhaka", "M.A. in Information Science & Library Management", "2016", "3.70")),
                experience = listOf(Experience("Central Public Library", "Chief Archivist", "Dhaka", "2017", "Present", "Led the digital migration of over 45,000 historic documents into searchable cloud-hosted libraries."))
            )
            "School Counselor" -> ResumeEntity(
                fullName = "Zarin Tasnim",
                profession = "Student Counselor",
                phone = "+880 1513-445588",
                email = "zarin.counselor@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Nurturing Student Counselor offering mental health counseling, behavioral alignment plans, and college-bound career guidance.",
                skills = listOf("Student Psychology", "Crisis Counseling", "Career Guidance", "Academic Planning", "Parent-Teacher Conferences"),
                education = listOf(Education("Dhaka University", "M.Sc. in Educational Psychology", "2017", "3.82")),
                experience = listOf(Experience("Scholastica School", "Senior Student Counselor", "Dhaka", "2018", "Present", "Implemented comprehensive socio-emotional mental health programs, lowering disciplinary issues by 30%."))
            )
            "Graphic Designer" -> ResumeEntity(
                fullName = "Imran Khan",
                profession = "Creative Graphic Designer",
                phone = "+880 1714-556699",
                email = "imran.graphics@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Graphic Designer with an eye for clean layouts, logo identities, modern vector arts, and compelling visual typography choices.",
                skills = listOf("Photoshop", "Illustrator", "InDesign", "Vector Art", "Brand Packaging", "Typography Layouts"),
                education = listOf(Education("Charukala (DU)", "BFA in Graphic Design", "2018", "3.70")),
                experience = listOf(Experience("Visual Art Agency", "Senior Brand Designer", "Dhaka", "2018", "Present", "Crafted vector logos and marketing layouts for over 80 business clients globally.")),
                projects = listOf(Project("BrandReborn", "Identity rebuild for custom eco-friendly product packages.", "behance.net/imran", ""))
            )
            "Content Writer" -> ResumeEntity(
                fullName = "Rhea Ahmed",
                profession = "SEO Content Writer",
                phone = "+880 1915-667700",
                email = "rhea.write@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Versatile Copywriter producing engaging technical essays, SEO-optimized web copy, marketing ads, and email campaigns.",
                skills = listOf("SEO Copywriting", "Keyword Research", "Ghostwriting", "WordPress", "Content Strategy", "Email Campaigns"),
                education = listOf(Education("Jahangirnagar University", "BA in English Literature", "2019", "3.65")),
                experience = listOf(Experience("TechInAsia Bangla", "Senior Content Editor", "Dhaka", "2020", "Present", "Wrote and optimized 300+ blog articles, growing organic search traffic by over 200%."))
            )
            "Digital Marketer" -> ResumeEntity(
                fullName = "Arafat Hossain",
                profession = "Digital Marketer",
                phone = "+880 1816-778811",
                email = "arafat.marketing@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Performance Marketer focused on tracking conversion rates, Google ad optimization, and maximizing marketing budgets.",
                skills = listOf("Google AdWords", "Facebook Ads", "Retargeting Systems", "Google Analytics 4", "Email Outreach", "A/B Conversion Testing"),
                education = listOf(Education("North South University", "BBA in Marketing", "2018", "3.48")),
                experience = listOf(Experience("WebGrowth Media", "Ad Operations Specialist", "Dhaka", "2019", "Present", "Managed monthly pay-per-click ad spending of $20k with an average return on ad spend (ROAS) of 4.5x."))
            )
            "Video Editor" -> ResumeEntity(
                fullName = "Farhan Kabir",
                profession = "Senior Video Editor",
                phone = "+880 1717-889922",
                email = "farhan.editor@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Video Editor with exceptional editing speed, custom motion graphic workflows, audio mastering, and color correction abilities.",
                skills = listOf("Premiere Pro", "After Effects", "DaVinci Resolve", "Color Grading", "Motion Graphics", "Audio Mastering"),
                education = listOf(Education("Pathshala South Asian Media Institute", "Diploma in Film & Video Editing", "2018", "Passed")),
                experience = listOf(Experience("Cinematic Media Lab", "Lead Video Editor", "Dhaka", "2019", "Present", "Edited and mastered 140+ cinematic advertisement videos, yielding millions of digital views."))
            )
            "Photographer" -> ResumeEntity(
                fullName = "Sajid Chowdhury",
                profession = "Commercial Photographer",
                phone = "+880 1618-990033",
                email = "sajid.photo@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Creative Photographer with 6+ years of capturing high-fashion products, commercial real estate layout profiles, and studio portraits.",
                skills = listOf("Studio Lighting", "Product Photography", "Lightroom Classic", "Photoshop Retouch", "Composition Layouts"),
                education = listOf(Education("Pathshala", "BSS in Photography", "2016", "3.55")),
                experience = listOf(Experience("Studio Glow Bangladesh", "Lead Studio Photographer", "Dhaka", "2017", "Present", "Photographed premium products for 15+ major fashion brands, designing high-conversion print billboards."))
            )
            "SEO Specialist" -> ResumeEntity(
                fullName = "Mominul Haque",
                profession = "SEO Consultant",
                phone = "+880 1519-001144",
                email = "mominul.seo@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Inbound organic traffic Specialist skilled in Google backlink analysis, technical crawling architectures, and rapid keyword optimization.",
                skills = listOf("Ahrefs & Semrush", "Screaming Frog", "Technical SEO", "Backlink Strategy", "PageSpeed Optimization", "Schema Markup"),
                education = listOf(Education("AIUB", "B.Sc. in CSE", "2018", "3.42")),
                experience = listOf(Experience("Apex Digital Ltd", "SEO Team Lead", "Dhaka", "2019", "Present", "Fixed technical crawl bugs, achieving zero index errors and doubling monthly organic web visitors."))
            )
            "Social Media Manager" -> ResumeEntity(
                fullName = "Tasnim Chowdhury",
                profession = "Social Media Strategist",
                phone = "+880 1710-223355",
                email = "tasnim.social@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Community Manager specialized in building organic digital followings, setting social schedules, and launching viral campaigns.",
                skills = listOf("Instagram / TikTok Growth", "Canva Styling", "Community Moderation", "Social Scheduling Tools", "Copywriting Ads", "Analytics Reports"),
                education = listOf(Education("Independent University, Bangladesh", "BA in Media & Communication", "2019", "3.62")),
                experience = listOf(Experience("GlowUp Cosmetics", "Social Media Coordinator", "Dhaka", "2020", "Present", "Grew brand's combined TikTok and Instagram organic following by 300% in 12 months."))
            )
            "Professional Chef" -> ResumeEntity(
                fullName = "Chef Monjurul",
                profession = "Executive Chef",
                phone = "+880 1911-334466",
                email = "chef.monjurul@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Executive Chef with 10+ years of planning fine dining menus, managing luxury kitchen operations, and reducing inventory waste.",
                skills = listOf("French Cuisine", "Menu Engineering", "Kitchen Inventory Control", "HACCP Safety", "Staff Instruction", "Cost Control"),
                education = listOf(Education("National Hotel & Tourism Training Institute", "Diploma in Culinary Arts", "2013", "Passed")),
                experience = listOf(Experience("Radisson Blu Water Garden", "Sous Chef", "Dhaka", "2016", "Present", "Supervised a high-output kitchen team of 18, cutting food waste costs by 22% while maintaining top Michelin-quality standards."))
            )
            "Sales Associate" -> ResumeEntity(
                fullName = "Rony Ahmed",
                profession = "Senior Sales Representative",
                phone = "+880 1812-445577",
                email = "rony.sales@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Results-driven Sales Professional with deep experience resolving customer objections, tracking CRM parameters, and closing commercial sales deals.",
                skills = listOf("Sales Closing", "CRM (Salesforce)", "Customer Relations", "Product Demonstrations", "B2B Outreach", "Negotiation"),
                education = listOf(Education("Dhaka College", "Bachelor of Business Studies", "2017", "3.40")),
                experience = listOf(Experience("Apex Footwear Ltd", "Sales Team Leader", "Dhaka", "2017", "Present", "Consistently outpaced sales parameters by 125% and onboarded 20+ corporate bulk retail clients."))
            )
            "Legal Counsel" -> ResumeEntity(
                fullName = "Advocate Shamim",
                profession = "Corporate Legal Advisor",
                phone = "+880 1713-556688",
                email = "shamim.legal@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Law Practitioner offering legal safety advisory services, expert commercial contract drafting, and regulatory compliance counseling.",
                skills = listOf("Contract Drafting", "Intellectual Property", "Litigation Defense", "regulatory Audits", "Corporate law", "Legal Research"),
                education = listOf(Education("University of Dhaka", "LL.M / Master of Laws", "2016", "Passed")),
                experience = listOf(Experience("Haque Associates Law Firm", "Senior Legal Associate", "Dhaka", "2017", "Present", "Drafted and verified over 300 vendor contracts and resolved crucial regulatory disputes safely out of court."))
            )
            "Customer Success Manager" -> ResumeEntity(
                fullName = "Mumu Rahman",
                profession = "Customer Success Lead",
                phone = "+880 1614-667799",
                email = "mumu.cs@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Client Advocate focused on reducing churn rates, resolving high-tier support tickets, and ensuring maximum customer retention.",
                skills = listOf("Account Management", "Zendesk", "Churn Reduction", "Customer Retention", "Intercom", "Onboarding guides"),
                education = listOf(Education("NSU", "BBA in Management", "2018", "3.55")),
                experience = listOf(Experience("Pathao Ltd", "Customer Retention Specialist", "Dhaka", "2019", "Present", "Onboarded and managed 60+ corporate enterprise accounts, boosting account expansion revenue by 30%."))
            )
            "Operations Analyst" -> ResumeEntity(
                fullName = "Zubair Al Mamun",
                profession = "Operations Analyst",
                phone = "+880 1515-778800",
                email = "zubair.ops@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Logistics and Operations Analyst specialized in tracking supply chain bottlenecks, mapping workflows, and executing cost reductions.",
                skills = listOf("Process mapping", "Supply Chain Analytics", "SQL Databases", "Six Sigma Basics", "Lean Frameworks"),
                education = listOf(Education("IUT", "B.Sc. in Industrial & Production Engineering", "2017", "3.70")),
                experience = listOf(Experience("Daraz Bangladesh", "Supply Chain Operations Lead", "Dhaka", "2018", "Present", "Redesigned central warehouse parcel layouts, accelerating delivery throughput times by 25%."))
            )
            "Event Coordinator" -> ResumeEntity(
                fullName = "Faria Tasnim",
                profession = "Senior Event Planner",
                phone = "+880 1716-889911",
                email = "faria.events@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Creative Event Coordinator with rich experience organizing large-scale corporate summits, wedding layouts, and industrial trade shows.",
                skills = listOf("Vendor Negotiation", "Budget Allocation", "Catering Coordination", "Visual Layouts", "A/V Systems Management"),
                education = listOf(Education("State University of Bangladesh", "BSS in Journalism", "2017", "3.50")),
                experience = listOf(Experience("Celebrations Event Planner", "Lead Coordinator", "Dhaka", "2018", "Present", "Successfully planned and coordinated 120+ high-profile events with budgets up to $50k."))
            )
            "Gym Trainer" -> ResumeEntity(
                fullName = "Mahfuzur Rahman",
                profession = "Certified Fitness Trainer",
                phone = "+880 1917-990022",
                email = "mahfuz.fitness@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Personal Trainer certified in dietary coaching, custom strength regimens, cardiovascular endurance plans, and injury prevention.",
                skills = listOf("Strength Coaching", "Dietary Nutrition Plans", "Cardiovascular Fitness", "Injury Prevention", "Client Assessment"),
                education = listOf(Education("National Institute of Sports", "Diploma in Sports Science", "2018", "Passed")),
                experience = listOf(Experience("Gold Gym Bangladesh", "Senior Personal Trainer", "Dhaka", "2018", "Present", "Guided over 200 clients, helping them achieve custom muscle-building or weight-loss goals."))
            )
            "Real Estate Agent" -> ResumeEntity(
                fullName = "Kamrul Islam",
                profession = "Commercial Real Estate Agent",
                phone = "+880 1818-001133",
                email = "kamrul.realty@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Licensed Real Estate Agent specialized in structural valuation, premium apartment listings, closing deals, and lease agreements.",
                skills = listOf("Real Estate Valuation", "Contract Negotiations", "Client Sourcing", "Zillow/Local Listings", "Lease Drafting"),
                education = listOf(Education("Dhaka College", "Bachelor of Commerce", "2015", "3.35")),
                experience = listOf(Experience("Bproperty.com", "Senior Property Consultant", "Dhaka", "2016", "Present", "Closed property sale transactions worth over 80M BDT, maintaining an active network of high-net-worth clients."))
            )
            "Electrician" -> ResumeEntity(
                fullName = "Mohammad Ali",
                profession = "Licensed Industrial Electrician",
                phone = "+880 1719-112244",
                email = "mohammad.electrician@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Electrical Specialist with 8+ years of installing high-voltage conduits, industrial breakers, circuit diagnostic checks, and fire safety systems.",
                skills = listOf("High-Voltage Wiring", "Industrial Breakers", "Conduit Installation", "Circuit Diagnostics", "OSHA Safety Rules"),
                education = listOf(Education("Dhaka Polytechnic Institute", "Diploma in Electrical Technology", "2014", "Passed")),
                experience = listOf(Experience("Sikder Electricals Ltd", "Chief Electrician", "Dhaka", "2015", "Present", "Installed industrial power layouts for 3 newly constructed textile manufacturing mills safely."))
            )
            "Plumber" -> ResumeEntity(
                fullName = "Kafil Uddin",
                profession = "Master Plumber",
                phone = "+880 1610-223344",
                email = "kafil.plumber@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Experienced Plumber focused on large-scale drainage designs, pipe diagnostic checks, hydraulic water lines, and water pump repairs.",
                skills = listOf("Hydraulic Piping", "Drainage Design", "Water Pump Repair", "Blueprint Reading", "Pipe Welding"),
                education = listOf(Education("VTTI", "Trade Certificate in Plumbing", "2016", "Passed")),
                experience = listOf(Experience("City Plumbing Services", "Senior Plumber", "Dhaka", "2016", "Present", "Installed water distribution systems for 8 high-rise residential projects with zero leakage complaints."))
            )
            "Flight Attendant" -> ResumeEntity(
                fullName = "Samin Ahmed",
                profession = "Senior Cabin Crew",
                phone = "+880 1511-334455",
                email = "samin.crew@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Customer-focused Cabin Crew member offering elite passenger service, emergency safety evacuations, and dynamic team coordination.",
                skills = listOf("In-flight Safety", "Emergency Triage", "Premium Customer Service", "Conflict Resolution", "Interpersonal Communication"),
                education = listOf(Education("Biman Flight Academy", "Cabin Crew Training Certificate", "2017", "Passed")),
                experience = listOf(Experience("US-Bangla Airlines", "Senior Flight Attendant", "Dhaka", "2017", "Present", "Successfully completed over 450 international and domestic flight operations with perfect safety ratings."))
            )
            "Technical Recruiter" -> ResumeEntity(
                fullName = "Lina Rahman",
                profession = "IT Technical Recruiter",
                phone = "+880 1712-445566",
                email = "lina.recruits@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Recruiter specializing in sourcing elite software engineers, conducting skill screening interviews, and negotiating job offer packages.",
                skills = listOf("LinkedIn Recruiter", "Candidate Sourcing", "Interview Coordination", "Offer Negotiation", "ATS Tracking Software"),
                education = listOf(Education("Brac University", "BBA in HR Management", "2018", "3.65")),
                experience = listOf(Experience("TalentSourcing Ltd", "Technical Talent Recruiter", "Dhaka", "2019", "Present", "Onboarded 50+ Senior DevOps and Backend developers for prominent European tech clients."))
            )
            "Warehouse Manager" -> ResumeEntity(
                fullName = "Siddiqur Rahman",
                profession = "Warehouse Logistics Manager",
                phone = "+880 1913-556677",
                email = "siddiqur.warehouse@email.com",
                address = "Chittagong, Bangladesh",
                professionalSummary = "Resource-conscious Warehouse Manager skilled in optimizing inventory counts, loading safety protocols, and expediting parcel shipments.",
                skills = listOf("Inventory Control", "Forklift Certified", "RF Scanners", "Loading Protocols", "Logistics Software"),
                education = listOf(Education("Chittagong College", "Bachelor of Business Studies", "2015", "3.40")),
                experience = listOf(Experience("AkiZ Shipping Depot", "Chief Warehouse Supervisor", "Chittagong", "2016", "Present", "Supervised storage and shipment schedules for 2 million BDT worth of consumer goods daily."))
            )
            "Logistics Coordinator" -> ResumeEntity(
                fullName = "Imran Khan",
                profession = "Logistics Coordinator",
                phone = "+880 1814-667788",
                email = "imran.logistics@email.com",
                address = "Dhaka, Bangladesh",
                professionalSummary = "Detail-focused Logistics Coordinator specialized in scheduling truck shipping lanes, tracking container shipments, and reducing cargo delays.",
                skills = listOf("Cargo Routing", "Carrier Sourcing", "Shipment Tracking", "Customs clearance Docs", "Excel Pivot Tables"),
                education = listOf(Education("Dhaka University", "BBA in Supply Chain Management", "2018", "3.58")),
                experience = listOf(Experience("FedEx Bangladesh", "Senior Logistics Planner", "Dhaka", "2019", "Present", "Optimized routing of 12 regional distribution trucks, reducing fuel costs by 15% and shipping delays by 22%."))
            )
            else -> ResumeEntity(fullName = "John Doe", profession = jobTitle)
        }
    }
}
