package com.example.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.os.Build
import com.example.data.ResumeEntity
import java.io.OutputStream

object PdfGenerator {
    fun generatePdf(context: Context, resume: ResumeEntity, outputStream: OutputStream) {
        val pdfDocument = PdfDocument()
        
        val pageWidth = 595 // A4 standard width in points
        val pageHeight = 842 // A4 standard height in points
        val margin = 40f
        val rightMargin = pageWidth - margin
        val contentWidth = rightMargin - margin
        
        var pageNumber = 1
        var currentPageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
        var currentPage = pdfDocument.startPage(currentPageInfo)
        var canvas = currentPage.canvas
        
        val titlePaint = Paint().apply {
            color = Color.rgb(30, 41, 59) // Slate 800
            textSize = 22f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            isAntiAlias = true
        }
        
        val subtitlePaint = Paint().apply {
            color = Color.rgb(79, 70, 229) // Indigo 600
            textSize = 12f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            isAntiAlias = true
        }
        
        val sectionPaint = Paint().apply {
            color = Color.rgb(15, 23, 42) // Slate 900
            textSize = 13f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            isAntiAlias = true
        }
        
        val bodyPaint = Paint().apply {
            color = Color.rgb(71, 85, 105) // Slate text
            textSize = 10f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
            isAntiAlias = true
        }
        
        val boldBodyPaint = Paint().apply {
            color = Color.rgb(51, 65, 85)
            textSize = 10f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            isAntiAlias = true
        }

        val italicBodyPaint = Paint().apply {
            color = Color.rgb(100, 116, 139)
            textSize = 10f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
            isAntiAlias = true
        }
        
        val linePaint = Paint().apply {
            color = Color.rgb(226, 232, 240) // Border gray
            strokeWidth = 1f
            style = Paint.Style.STROKE
        }
        
        var yPosition = 50f
        
        fun checkNewPage(neededHeight: Float) {
            if (yPosition + neededHeight > pageHeight - margin) {
                pdfDocument.finishPage(currentPage)
                pageNumber++
                currentPageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
                currentPage = pdfDocument.startPage(currentPageInfo)
                canvas = currentPage.canvas
                yPosition = 50f
                
                // Draw a subtle header on the new page
                val headerPaint = Paint().apply {
                    color = Color.rgb(148, 163, 184)
                    textSize = 8f
                    typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                    isAntiAlias = true
                }
                canvas.drawText("${resume.fullName} - Resume (Page $pageNumber)", margin, 30f, headerPaint)
                canvas.drawLine(margin, 35f, rightMargin, 35f, linePaint)
            }
        }
        
        // Helper function to draw multi-line text cleanly and automatically wrap & manage pages
        fun drawMultilineText(text: String, x: Float, paint: Paint, maxW: Float) {
            val words = text.split(Regex("\\s+"))
            var line = ""
            for (word in words) {
                val testLine = if (line.isEmpty()) word else "$line $word"
                val measure = paint.measureText(testLine)
                if (measure > maxW) {
                    checkNewPage(paint.textSize + 4f)
                    canvas.drawText(line, x, yPosition, paint)
                    yPosition += paint.textSize + 4f
                    line = word
                } else {
                    line = testLine
                }
            }
            if (line.isNotEmpty()) {
                checkNewPage(paint.textSize + 4f)
                canvas.drawText(line, x, yPosition, paint)
                yPosition += paint.textSize + 4f
            }
        }
        
        // 1. Header Section
        checkNewPage(40f)
        canvas.drawText(resume.fullName.uppercase(), margin, yPosition, titlePaint)
        yPosition += 20f
        
        checkNewPage(20f)
        canvas.drawText(resume.profession.uppercase(), margin, yPosition, subtitlePaint)
        yPosition += 24f
        
        // Contact Details Row
        val contactStringBuilder = StringBuilder()
        contactStringBuilder.append(resume.email).append(" | ").append(resume.phone)
        if (resume.address.isNotBlank()) {
            contactStringBuilder.append(" | ").append(resume.address)
        }
        if (resume.dob.isNotBlank()) {
            contactStringBuilder.append(" | ").append(resume.dob)
        }
        if (resume.nationality.isNotBlank()) {
            contactStringBuilder.append(" | ").append(resume.nationality)
        }
        
        checkNewPage(20f)
        canvas.drawText(contactStringBuilder.toString(), margin, yPosition, bodyPaint)
        yPosition += 15f
        
        // Draw horizontal line after header
        canvas.drawLine(margin, yPosition, rightMargin, yPosition, linePaint)
        yPosition += 25f
        
        // 2. Professional Summary
        if (resume.professionalSummary.isNotBlank()) {
            checkNewPage(30f)
            canvas.drawText("PROFESSIONAL SUMMARY", margin, yPosition, sectionPaint)
            yPosition += 14f
            drawMultilineText(resume.professionalSummary, margin, bodyPaint, contentWidth)
            yPosition += 15f
        }
        
        // 3. Work Experience
        if (resume.experience.isNotEmpty()) {
            checkNewPage(30f)
            canvas.drawText("WORK EXPERIENCE", margin, yPosition, sectionPaint)
            yPosition += 14f
            
            for (exp in resume.experience) {
                checkNewPage(35f)
                // Company & Dates Row
                canvas.drawText(exp.company, margin, yPosition, boldBodyPaint)
                val dateText = "${exp.startDate} - ${exp.endDate}"
                val dateWidth = boldBodyPaint.measureText(dateText)
                canvas.drawText(dateText, rightMargin - dateWidth, yPosition, italicBodyPaint)
                yPosition += 14f
                
                // Position & Location Row
                canvas.drawText(exp.position, margin, yPosition, italicBodyPaint)
                if (exp.location.isNotBlank()) {
                    val locWidth = italicBodyPaint.measureText(exp.location)
                    canvas.drawText(exp.location, rightMargin - locWidth, yPosition, italicBodyPaint)
                }
                yPosition += 16f
                
                // Description
                if (exp.description.isNotBlank()) {
                    drawMultilineText(exp.description, margin + 12f, bodyPaint, contentWidth - 12f)
                }
                yPosition += 12f
            }
            yPosition += 10f
        }
        
        // 4. Education
        if (resume.education.isNotEmpty()) {
            checkNewPage(30f)
            canvas.drawText("EDUCATION", margin, yPosition, sectionPaint)
            yPosition += 14f
            
            for (edu in resume.education) {
                checkNewPage(25f)
                canvas.drawText(edu.college, margin, yPosition, boldBodyPaint)
                val yearText = edu.year
                val yearWidth = boldBodyPaint.measureText(yearText)
                canvas.drawText(yearText, rightMargin - yearWidth, yPosition, italicBodyPaint)
                yPosition += 14f
                
                val eduSubtitle = if (edu.gpa.isNotBlank()) "${edu.degree} (GPA: ${edu.gpa})" else edu.degree
                canvas.drawText(eduSubtitle, margin, yPosition, bodyPaint)
                yPosition += 18f
            }
            yPosition += 10f
        }
        
        // 5. Skills
        if (resume.skills.isNotEmpty()) {
            checkNewPage(30f)
            canvas.drawText("TECHNICAL SKILLS", margin, yPosition, sectionPaint)
            yPosition += 14f
            val skillsText = resume.skills.joinToString(", ")
            drawMultilineText(skillsText, margin, bodyPaint, contentWidth)
            yPosition += 20f
        }
        
        // 6. Projects
        if (resume.projects.isNotEmpty()) {
            checkNewPage(30f)
            canvas.drawText("PROJECTS", margin, yPosition, sectionPaint)
            yPosition += 14f
            
            for (project in resume.projects) {
                checkNewPage(25f)
                canvas.drawText(project.projectName, margin, yPosition, boldBodyPaint)
                yPosition += 14f
                
                var projDesc = project.description
                val links = mutableListOf<String>()
                if (project.github.isNotBlank()) links.add("Github: ${project.github}")
                if (project.liveDemo.isNotBlank()) links.add("Live: ${project.liveDemo}")
                if (links.isNotEmpty()) {
                    projDesc += " (${links.joinToString(" | ")})"
                }
                
                drawMultilineText(projDesc, margin + 12f, bodyPaint, contentWidth - 12f)
                yPosition += 12f
            }
            yPosition += 10f
        }

        // 7. Certifications
        if (resume.certificates.isNotEmpty()) {
            checkNewPage(30f)
            canvas.drawText("CERTIFICATIONS", margin, yPosition, sectionPaint)
            yPosition += 14f
            val certsText = resume.certificates.joinToString(", ")
            drawMultilineText(certsText, margin, bodyPaint, contentWidth)
            yPosition += 20f
        }

        // 8. Languages & Interests
        if (resume.languages.isNotEmpty() || resume.interests.isNotEmpty()) {
            if (resume.languages.isNotEmpty()) {
                checkNewPage(30f)
                canvas.drawText("LANGUAGES", margin, yPosition, sectionPaint)
                yPosition += 14f
                val langText = resume.languages.joinToString(", ")
                drawMultilineText(langText, margin, bodyPaint, contentWidth)
                yPosition += 20f
            }
            if (resume.interests.isNotEmpty()) {
                checkNewPage(30f)
                canvas.drawText("INTERESTS", margin, yPosition, sectionPaint)
                yPosition += 14f
                val interestText = resume.interests.joinToString(", ")
                drawMultilineText(interestText, margin, bodyPaint, contentWidth)
                yPosition += 20f
            }
        }
        
        pdfDocument.finishPage(currentPage)
        pdfDocument.writeTo(outputStream)
        pdfDocument.close()
    }

    fun generateTxt(resume: ResumeEntity, outputStream: OutputStream) {
        val writer = java.io.BufferedWriter(java.io.OutputStreamWriter(outputStream))
        writer.write("====================================================\n")
        writer.write("                ${resume.fullName.uppercase()}\n")
        writer.write("                ${resume.profession.uppercase()}\n")
        writer.write("====================================================\n\n")
        
        writer.write("CONTACT INFORMATION\n")
        writer.write("Email: ${resume.email}\n")
        writer.write("Phone: ${resume.phone}\n")
        if (resume.address.isNotBlank()) writer.write("Address: ${resume.address}\n")
        if (resume.dob.isNotBlank()) writer.write("Date of Birth: ${resume.dob}\n")
        if (resume.nationality.isNotBlank()) writer.write("Nationality: ${resume.nationality}\n")
        writer.write("\n")
        
        if (resume.professionalSummary.isNotBlank()) {
            writer.write("PROFESSIONAL SUMMARY\n")
            writer.write("---------------------\n")
            writer.write("${resume.professionalSummary}\n\n")
        }
        
        if (resume.experience.isNotEmpty()) {
            writer.write("WORK EXPERIENCE\n")
            writer.write("----------------\n")
            for (exp in resume.experience) {
                writer.write("${exp.position} at ${exp.company} (${exp.startDate} - ${exp.endDate})\n")
                if (exp.location.isNotBlank()) writer.write("Location: ${exp.location}\n")
                if (exp.description.isNotBlank()) writer.write("${exp.description}\n")
                writer.write("\n")
            }
        }
        
        if (resume.education.isNotEmpty()) {
            writer.write("EDUCATION\n")
            writer.write("----------\n")
            for (edu in resume.education) {
                writer.write("${edu.degree} - ${edu.college} (${edu.year})\n")
                if (edu.gpa.isNotBlank()) writer.write("GPA: ${edu.gpa}\n")
                writer.write("\n")
            }
        }
        
        if (resume.skills.isNotEmpty()) {
            writer.write("SKILLS\n")
            writer.write("------\n")
            writer.write("${resume.skills.joinToString(", ")}\n\n")
        }
        
        if (resume.projects.isNotEmpty()) {
            writer.write("PROJECTS\n")
            writer.write("--------\n")
            for (project in resume.projects) {
                writer.write("${project.projectName}\n")
                if (project.description.isNotBlank()) writer.write("Description: ${project.description}\n")
                if (project.github.isNotBlank()) writer.write("Github: ${project.github}\n")
                if (project.liveDemo.isNotBlank()) writer.write("Live Demo: ${project.liveDemo}\n")
                writer.write("\n")
            }
        }
        
        if (resume.certificates.isNotEmpty()) {
            writer.write("CERTIFICATIONS\n")
            writer.write("--------------\n")
            writer.write("${resume.certificates.joinToString(", ")}\n\n")
        }
        
        if (resume.languages.isNotEmpty()) {
            writer.write("LANGUAGES\n")
            writer.write("---------\n")
            writer.write("${resume.languages.joinToString(", ")}\n\n")
        }
        
        if (resume.interests.isNotEmpty()) {
            writer.write("INTERESTS\n")
            writer.write("---------\n")
            writer.write("${resume.interests.joinToString(", ")}\n\n")
        }
        
        writer.flush()
    }

    fun savePdfToDownloads(context: Context, resume: ResumeEntity): String? {
        val filename = "${resume.fullName.replace(" ", "_")}_Resume_${System.currentTimeMillis()}.pdf"
        
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val contentValues = android.content.ContentValues().apply {
                    put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, filename)
                    put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
                    put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, android.os.Environment.DIRECTORY_DOWNLOADS)
                }
                
                val resolver = context.contentResolver
                val uri = resolver.insert(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
                if (uri != null) {
                    resolver.openOutputStream(uri)?.use { out ->
                        generatePdf(context, resume, out)
                    }
                    "Saved to Downloads/$filename"
                } else {
                    null
                }
            } else {
                val downloadsDir = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS)
                if (!downloadsDir.exists()) {
                    downloadsDir.mkdirs()
                }
                val file = java.io.File(downloadsDir, filename)
                java.io.FileOutputStream(file).use { out ->
                    generatePdf(context, resume, out)
                }
                "Saved to Downloads/$filename"
            }
        } catch (e: Exception) {
            e.printStackTrace()
            try {
                val file = java.io.File(context.filesDir, filename)
                java.io.FileOutputStream(file).use { out ->
                    generatePdf(context, resume, out)
                }
                "Saved to App Internal Storage: ${file.name}"
            } catch (ex: Exception) {
                ex.printStackTrace()
                null
            }
        }
    }

    fun saveTxtToDownloads(context: Context, resume: ResumeEntity): String? {
        val filename = "${resume.fullName.replace(" ", "_")}_Resume_${System.currentTimeMillis()}.txt"
        
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val contentValues = android.content.ContentValues().apply {
                    put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, filename)
                    put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "text/plain")
                    put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, android.os.Environment.DIRECTORY_DOWNLOADS)
                }
                
                val resolver = context.contentResolver
                val uri = resolver.insert(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
                if (uri != null) {
                    resolver.openOutputStream(uri)?.use { out ->
                        generateTxt(resume, out)
                    }
                    "Saved to Downloads/$filename"
                } else {
                    null
                }
            } else {
                val downloadsDir = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS)
                if (!downloadsDir.exists()) {
                    downloadsDir.mkdirs()
                }
                val file = java.io.File(downloadsDir, filename)
                java.io.FileOutputStream(file).use { out ->
                    generateTxt(resume, out)
                }
                "Saved to Downloads/$filename"
            }
        } catch (e: Exception) {
            e.printStackTrace()
            try {
                val file = java.io.File(context.filesDir, filename)
                java.io.FileOutputStream(file).use { out ->
                    generateTxt(resume, out)
                }
                "Saved to App Internal Storage: ${file.name}"
            } catch (ex: Exception) {
                ex.printStackTrace()
                null
            }
        }
    }
}
