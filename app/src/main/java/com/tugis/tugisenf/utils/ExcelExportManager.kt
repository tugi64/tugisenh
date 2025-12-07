package com.tugis.tugisenf.utils

import android.content.Context
import android.os.Environment
import com.tugis.tugisenf.data.repository.MaterialCatalog
import org.apache.poi.ss.usermodel.*
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

object ExcelExportManager {

    fun exportMaterialCatalog(context: Context): File {
        val fileName = "Malzeme_Katalog_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.xlsx"
        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)

        val workbook = XSSFWorkbook()

        // Create header style
        val headerStyle = workbook.createCellStyle() as XSSFCellStyle
        headerStyle.apply {
            fillForegroundColor = IndexedColors.GREY_25_PERCENT.index
            fillPattern = FillPatternType.SOLID_FOREGROUND
            alignment = HorizontalAlignment.CENTER
            val font = workbook.createFont()
            font.bold = true
            setFont(font)
        }

        // Cables Sheet
        createCablesSheet(workbook, headerStyle)

        // Breakers Sheet
        createBreakersSheet(workbook, headerStyle)

        // Motors Sheet
        createMotorsSheet(workbook, headerStyle)

        // Capacitors Sheet
        createCapacitorsSheet(workbook, headerStyle)

        // Transformers Sheet
        createTransformersSheet(workbook, headerStyle)

        // Luminaires Sheet
        createLuminairesSheet(workbook, headerStyle)

        // RCDs Sheet
        createRCDsSheet(workbook, headerStyle)

        // Write to file
        FileOutputStream(file).use { workbook.write(it) }
        workbook.close()

        return file
    }

    private fun createCablesSheet(workbook: XSSFWorkbook, headerStyle: XSSFCellStyle) {
        val sheet = workbook.createSheet("Kablolar")
        val headerRow = sheet.createRow(0)

        val headers = arrayOf("Tip", "Kod", "İletken Sayısı", "Kesit (mm²)", "Max Akım (A)", "Marka")
        headers.forEachIndexed { index, header ->
            val cell = headerRow.createCell(index)
            cell.setCellValue(header)
            cell.cellStyle = headerStyle
        }

        MaterialCatalog.CABLES.forEachIndexed { index, cable ->
            val row = sheet.createRow(index + 1)
            row.createCell(0).setCellValue(cable.type)
            row.createCell(1).setCellValue(cable.code)
            row.createCell(2).setCellValue(cable.cores.toDouble())
            row.createCell(3).setCellValue(cable.section)
            row.createCell(4).setCellValue(cable.maxCurrent)
            row.createCell(5).setCellValue(cable.brand)
        }

        // Auto-size columns
        for (i in 0..5) {
            sheet.autoSizeColumn(i)
        }
    }

    private fun createBreakersSheet(workbook: XSSFWorkbook, headerStyle: XSSFCellStyle) {
        val sheet = workbook.createSheet("Sigortalar")
        val headerRow = sheet.createRow(0)

        val headers = arrayOf("Tip", "Model", "Nominal Akım (A)", "Kutup", "Kesme Kapasitesi (kA)", "Eğri", "Marka")
        headers.forEachIndexed { index, header ->
            val cell = headerRow.createCell(index)
            cell.setCellValue(header)
            cell.cellStyle = headerStyle
        }

        MaterialCatalog.BREAKERS.forEachIndexed { index, breaker ->
            val row = sheet.createRow(index + 1)
            row.createCell(0).setCellValue(breaker.type)
            row.createCell(1).setCellValue(breaker.model)
            row.createCell(2).setCellValue(breaker.ratedCurrent)
            row.createCell(3).setCellValue(breaker.poles.toDouble())
            row.createCell(4).setCellValue(breaker.breakingCapacity)
            row.createCell(5).setCellValue(breaker.curve)
            row.createCell(6).setCellValue(breaker.brand)
        }

        for (i in 0..6) {
            sheet.autoSizeColumn(i)
        }
    }

    private fun createMotorsSheet(workbook: XSSFWorkbook, headerStyle: XSSFCellStyle) {
        val sheet = workbook.createSheet("Motorlar")
        val headerRow = sheet.createRow(0)

        val headers = arrayOf("Model", "Güç (kW)", "Gerilim (V)", "Kutup", "Devir (rpm)", "Akım (A)", "Kalkış Akımı (A)", "Verim", "cos φ", "Marka")
        headers.forEachIndexed { index, header ->
            val cell = headerRow.createCell(index)
            cell.setCellValue(header)
            cell.cellStyle = headerStyle
        }

        MaterialCatalog.MOTORS.forEachIndexed { index, motor ->
            val row = sheet.createRow(index + 1)
            row.createCell(0).setCellValue(motor.model)
            row.createCell(1).setCellValue(motor.power)
            row.createCell(2).setCellValue(motor.voltage.toDouble())
            row.createCell(3).setCellValue(motor.poles.toDouble())
            row.createCell(4).setCellValue(motor.rpm.toDouble())
            row.createCell(5).setCellValue(motor.current)
            row.createCell(6).setCellValue(motor.startingCurrent)
            row.createCell(7).setCellValue(motor.efficiency)
            row.createCell(8).setCellValue(motor.powerFactor)
            row.createCell(9).setCellValue(motor.brand)
        }

        for (i in 0..9) {
            sheet.autoSizeColumn(i)
        }
    }

    private fun createCapacitorsSheet(workbook: XSSFWorkbook, headerStyle: XSSFCellStyle) {
        val sheet = workbook.createSheet("Kondansatörler")
        val headerRow = sheet.createRow(0)

        val headers = arrayOf("Model", "Güç (kVAR)", "Gerilim (V)", "Kademe", "Tip", "Marka")
        headers.forEachIndexed { index, header ->
            val cell = headerRow.createCell(index)
            cell.setCellValue(header)
            cell.cellStyle = headerStyle
        }

        MaterialCatalog.CAPACITORS.forEachIndexed { index, capacitor ->
            val row = sheet.createRow(index + 1)
            row.createCell(0).setCellValue(capacitor.model)
            row.createCell(1).setCellValue(capacitor.power)
            row.createCell(2).setCellValue(capacitor.voltage.toDouble())
            row.createCell(3).setCellValue(capacitor.steps.toDouble())
            row.createCell(4).setCellValue(capacitor.type)
            row.createCell(5).setCellValue(capacitor.brand)
        }

        for (i in 0..5) {
            sheet.autoSizeColumn(i)
        }
    }

    private fun createTransformersSheet(workbook: XSSFWorkbook, headerStyle: XSSFCellStyle) {
        val sheet = workbook.createSheet("Trafolar")
        val headerRow = sheet.createRow(0)

        val headers = arrayOf("Model", "Güç (kVA)", "Primer (V)", "Sekonder (V)", "Bağlantı", "Empedans (%)", "Verim", "Marka")
        headers.forEachIndexed { index, header ->
            val cell = headerRow.createCell(index)
            cell.setCellValue(header)
            cell.cellStyle = headerStyle
        }

        MaterialCatalog.TRANSFORMERS.forEachIndexed { index, transformer ->
            val row = sheet.createRow(index + 1)
            row.createCell(0).setCellValue(transformer.model)
            row.createCell(1).setCellValue(transformer.power)
            row.createCell(2).setCellValue(transformer.primaryVoltage.toDouble())
            row.createCell(3).setCellValue(transformer.secondaryVoltage.toDouble())
            row.createCell(4).setCellValue(transformer.connectionType)
            row.createCell(5).setCellValue(transformer.impedance)
            row.createCell(6).setCellValue(transformer.efficiency)
            row.createCell(7).setCellValue(transformer.brand)
        }

        for (i in 0..7) {
            sheet.autoSizeColumn(i)
        }
    }

    private fun createLuminairesSheet(workbook: XSSFWorkbook, headerStyle: XSSFCellStyle) {
        val sheet = workbook.createSheet("Aydınlatma")
        val headerRow = sheet.createRow(0)

        val headers = arrayOf("Model", "Tip", "Güç (W)", "Akı (lm)", "Renk Sıcaklığı (K)", "CRI", "Verim", "Marka")
        headers.forEachIndexed { index, header ->
            val cell = headerRow.createCell(index)
            cell.setCellValue(header)
            cell.cellStyle = headerStyle
        }

        MaterialCatalog.LUMINAIRES.forEachIndexed { index, luminaire ->
            val row = sheet.createRow(index + 1)
            row.createCell(0).setCellValue(luminaire.model)
            row.createCell(1).setCellValue(luminaire.type)
            row.createCell(2).setCellValue(luminaire.power)
            row.createCell(3).setCellValue(luminaire.flux)
            row.createCell(4).setCellValue(luminaire.colorTemp.toDouble())
            row.createCell(5).setCellValue(luminaire.cri.toDouble())
            row.createCell(6).setCellValue(luminaire.efficiency)
            row.createCell(7).setCellValue(luminaire.brand)
        }

        for (i in 0..7) {
            sheet.autoSizeColumn(i)
        }
    }

    private fun createRCDsSheet(workbook: XSSFWorkbook, headerStyle: XSSFCellStyle) {
        val sheet = workbook.createSheet("Kaçak Akım Röleleri")
        val headerRow = sheet.createRow(0)

        val headers = arrayOf("Model", "Nominal Akım (A)", "Hassasiyet (mA)", "Kutup", "Tip", "Marka")
        headers.forEachIndexed { index, header ->
            val cell = headerRow.createCell(index)
            cell.setCellValue(header)
            cell.cellStyle = headerStyle
        }

        MaterialCatalog.RCDS.forEachIndexed { index, rcd ->
            val row = sheet.createRow(index + 1)
            row.createCell(0).setCellValue(rcd.model)
            row.createCell(1).setCellValue(rcd.ratedCurrent)
            row.createCell(2).setCellValue(rcd.sensitivity.toDouble())
            row.createCell(3).setCellValue(rcd.poles.toDouble())
            row.createCell(4).setCellValue(rcd.type)
            row.createCell(5).setCellValue(rcd.brand)
        }

        for (i in 0..5) {
            sheet.autoSizeColumn(i)
        }
    }

    fun exportCalculationHistory(
        context: Context,
        calculations: List<Pair<String, Map<String, String>>>
    ): File {
        val fileName = "Hesaplama_Gecmisi_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.xlsx"
        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)

        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Hesaplama Geçmişi")

        val headerStyle = workbook.createCellStyle().apply {
            fillForegroundColor = IndexedColors.GREY_25_PERCENT.index
            fillPattern = FillPatternType.SOLID_FOREGROUND
            alignment = HorizontalAlignment.CENTER
            val font = workbook.createFont()
            font.bold = true
            setFont(font)
        }

        val headerRow = sheet.createRow(0)
        headerRow.createCell(0).apply {
            setCellValue("Hesaplama Tipi")
            cellStyle = headerStyle
        }
        headerRow.createCell(1).apply {
            setCellValue("Parametreler")
            cellStyle = headerStyle
        }
        headerRow.createCell(2).apply {
            setCellValue("Sonuçlar")
            cellStyle = headerStyle
        }

        calculations.forEachIndexed { index, (type, data) ->
            val row = sheet.createRow(index + 1)
            row.createCell(0).setCellValue(type)
            row.createCell(1).setCellValue(data.entries.joinToString("\n") { "${it.key}: ${it.value}" })
            row.createCell(2).setCellValue("Detaylar için PDF bakınız")
        }

        for (i in 0..2) {
            sheet.autoSizeColumn(i)
        }

        FileOutputStream(file).use { workbook.write(it) }
        workbook.close()

        return file
    }
}





