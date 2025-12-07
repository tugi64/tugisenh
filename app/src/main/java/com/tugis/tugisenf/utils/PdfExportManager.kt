package com.tugis.tugisenf.utils

import android.content.Context
import android.os.Environment
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Paragraph
import com.itextpdf.layout.element.Table
import com.itextpdf.layout.properties.TextAlignment
import com.itextpdf.layout.properties.UnitValue
import com.tugis.tugisenf.data.model.*
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

object PdfExportManager {

    fun exportCableCalculation(
        context: Context,
        params: Map<String, String>,
        result: CableCalculationResult,
        projectName: String = "Kablo Hesabı"
    ): File {
        val fileName = "Kablo_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.pdf"
        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)

        val pdfWriter = PdfWriter(file)
        val pdfDocument = PdfDocument(pdfWriter)
        val document = Document(pdfDocument)

        // Title
        document.add(
            Paragraph("TUGİS ENH - KABLO KESİT HESABI")
                .setTextAlignment(TextAlignment.CENTER)
                .setFontSize(18f)
                .setBold()
        )

        document.add(Paragraph("Proje: $projectName").setFontSize(12f))
        document.add(Paragraph("Tarih: ${SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date())}").setFontSize(10f))
        document.add(Paragraph("\n"))

        // Input Parameters Table
        document.add(Paragraph("GİRDİ PARAMETRELERİ").setBold().setFontSize(14f))
        val inputTable = Table(UnitValue.createPercentArray(floatArrayOf(1f, 2f)))
        inputTable.setWidth(UnitValue.createPercentValue(100f))

        params.forEach { (key, value) ->
            inputTable.addCell(Paragraph(key).setBold())
            inputTable.addCell(Paragraph(value))
        }
        document.add(inputTable)
        document.add(Paragraph("\n"))

        // Results Table
        document.add(Paragraph("HESAPLAMA SONUÇLARI").setBold().setFontSize(14f))
        val resultTable = Table(UnitValue.createPercentArray(floatArrayOf(1f, 2f)))
        resultTable.setWidth(UnitValue.createPercentValue(100f))

        resultTable.addCell(Paragraph("Önerilen Kesit").setBold())
        resultTable.addCell(Paragraph(result.recommendedCrossSection.displayText))

        resultTable.addCell(Paragraph("Gerilim Düşümü").setBold())
        resultTable.addCell(Paragraph("%.2f V (%.2f%%)".format(result.voltageDrop, result.voltageDropPercentage)))

        resultTable.addCell(Paragraph("Maksimum Akım").setBold())
        resultTable.addCell(Paragraph("%.2f A".format(result.maxCurrent)))

        resultTable.addCell(Paragraph("Güç Kaybı").setBold())
        resultTable.addCell(Paragraph("%.2f W".format(result.powerLoss)))

        resultTable.addCell(Paragraph("Durum").setBold())
        resultTable.addCell(Paragraph(if (result.isAcceptable) "UYGUN ✓" else "UYGUN DEĞİL ✗"))

        document.add(resultTable)

        // Warnings
        if (result.warnings.isNotEmpty()) {
            document.add(Paragraph("\n"))
            document.add(Paragraph("UYARILAR").setBold().setFontSize(14f))
            result.warnings.forEach { warning ->
                document.add(Paragraph("• $warning").setFontSize(10f))
            }
        }

        // Details
        if (result.details.isNotEmpty()) {
            document.add(Paragraph("\n"))
            document.add(Paragraph("DETAYLAR").setBold().setFontSize(14f))
            val detailTable = Table(UnitValue.createPercentArray(floatArrayOf(1f, 2f)))
            detailTable.setWidth(UnitValue.createPercentValue(100f))

            result.details.forEach { (key, value) ->
                detailTable.addCell(Paragraph(key))
                detailTable.addCell(Paragraph(value))
            }
            document.add(detailTable)
        }

        document.close()
        return file
    }

    fun exportPowerCalculation(
        context: Context,
        params: Map<String, String>,
        result: PowerCalculationResult,
        projectName: String = "Güç Hesabı"
    ): File {
        val fileName = "Guc_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.pdf"
        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)

        val pdfWriter = PdfWriter(file)
        val pdfDocument = PdfDocument(pdfWriter)
        val document = Document(pdfDocument)

        document.add(Paragraph("TUGİS ENH - GÜÇ HESAPLAMA").setTextAlignment(TextAlignment.CENTER).setFontSize(18f).setBold())
        document.add(Paragraph("Proje: $projectName").setFontSize(12f))
        document.add(Paragraph("Tarih: ${SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date())}").setFontSize(10f))
        document.add(Paragraph("\n"))

        // Input Parameters
        document.add(Paragraph("GİRDİ PARAMETRELERİ").setBold().setFontSize(14f))
        val inputTable = Table(UnitValue.createPercentArray(floatArrayOf(1f, 2f)))
        inputTable.setWidth(UnitValue.createPercentValue(100f))
        params.forEach { (key, value) ->
            inputTable.addCell(Paragraph(key).setBold())
            inputTable.addCell(Paragraph(value))
        }
        document.add(inputTable)
        document.add(Paragraph("\n"))

        // Results
        document.add(Paragraph("HESAPLAMA SONUÇLARI").setBold().setFontSize(14f))
        val resultTable = Table(UnitValue.createPercentArray(floatArrayOf(1f, 2f)))
        resultTable.setWidth(UnitValue.createPercentValue(100f))

        resultTable.addCell(Paragraph("Aktif Güç (P)").setBold())
        resultTable.addCell(Paragraph("%.2f W".format(result.activePower)))

        resultTable.addCell(Paragraph("Reaktif Güç (Q)").setBold())
        resultTable.addCell(Paragraph("%.2f VAR".format(result.reactivePower)))

        resultTable.addCell(Paragraph("Görünür Güç (S)").setBold())
        resultTable.addCell(Paragraph("%.2f VA".format(result.apparentPower)))

        resultTable.addCell(Paragraph("Güç Faktörü (cos φ)").setBold())
        resultTable.addCell(Paragraph("%.3f".format(result.powerFactor)))

        resultTable.addCell(Paragraph("Akım").setBold())
        resultTable.addCell(Paragraph("%.2f A".format(result.current)))

        resultTable.addCell(Paragraph("Gerilim").setBold())
        resultTable.addCell(Paragraph("%.2f V".format(result.voltage)))

        document.add(resultTable)
        document.close()

        return file
    }

    fun exportGenericCalculation(
        context: Context,
        title: String,
        params: Map<String, String>,
        results: Map<String, String>,
        projectName: String = "Hesaplama"
    ): File {
        val fileName = "${title.replace(" ", "_")}_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.pdf"
        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)

        val pdfWriter = PdfWriter(file)
        val pdfDocument = PdfDocument(pdfWriter)
        val document = Document(pdfDocument)

        document.add(Paragraph("TUGİS ENH - $title").setTextAlignment(TextAlignment.CENTER).setFontSize(18f).setBold())
        document.add(Paragraph("Proje: $projectName").setFontSize(12f))
        document.add(Paragraph("Tarih: ${SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date())}").setFontSize(10f))
        document.add(Paragraph("\n"))

        // Input Parameters
        document.add(Paragraph("GİRDİ PARAMETRELERİ").setBold().setFontSize(14f))
        val inputTable = Table(UnitValue.createPercentArray(floatArrayOf(1f, 2f)))
        inputTable.setWidth(UnitValue.createPercentValue(100f))
        params.forEach { (key, value) ->
            inputTable.addCell(Paragraph(key).setBold())
            inputTable.addCell(Paragraph(value))
        }
        document.add(inputTable)
        document.add(Paragraph("\n"))

        // Results
        document.add(Paragraph("HESAPLAMA SONUÇLARI").setBold().setFontSize(14f))
        val resultTable = Table(UnitValue.createPercentArray(floatArrayOf(1f, 2f)))
        resultTable.setWidth(UnitValue.createPercentValue(100f))
        results.forEach { (key, value) ->
            resultTable.addCell(Paragraph(key).setBold())
            resultTable.addCell(Paragraph(value))
        }
        document.add(resultTable)

        document.close()
        return file
    }
}

