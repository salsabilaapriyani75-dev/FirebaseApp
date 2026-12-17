package com.example.firebaseapp

import org.junit.Assert.*
import org.junit.Test
import org.valiktor.ConstraintViolationException
import org.valiktor.i18n.mapToMessage
import java.util.Locale

class ExampleUnitTest {
    @Test
    fun employeeModel_validData_succeeds() {
        val employee = EmployeeModel(
            empID = "emp001",
            empName = "Budi Santoso",
            empEmail = "budi@example.com",
            empAge = 25,
            empSalary = 5000000L
        )
        assertNotNull(employee)
        assertEquals("Budi Santoso", employee.empName)
    }

    @Test
    fun employeeModel_invalidData_throwsValiktorException_withIndonesianMessages() {
        try {
            EmployeeModel(
                empID = "emp002",
                empName = "De", // min 3
                empEmail = "de@a", // invalid email
                empAge = 12, // between 17 and 55
                empSalary = -9L // positive and min 6 digits
            )
            fail("Harus melempar ConstraintViolationException")
        } catch (ex: ConstraintViolationException) {
            val messages = ex.constraintViolations
                .mapToMessage(baseName = "messages", locale = Locale.forLanguageTag("id"))
                .map { "${it.property}: ${it.message}" }

            messages.forEach { println("Pesan Validasi: $it") }

            assertTrue(messages.any { it.contains("empName") && it.contains("karakter") })
            assertTrue(messages.any { it.contains("empEmail") && it.contains("email yang valid") })
            assertTrue(messages.any { it.contains("empAge") && it.contains("berada di antara") })
            assertTrue(messages.any { it.contains("empSalary") })
        }
    }
}
