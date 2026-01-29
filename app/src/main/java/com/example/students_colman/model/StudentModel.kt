package com.example.students_colman.model

object StudentModel {
    private val students = mutableListOf<Student>()

    init {
        // Add some initial data
        students.add(Student("2992929292992", "Kuku", "", "05434534534", "Rishon Lezion", false))
        students.add(Student("123456789", "Hillel", "", "0501234567", "Tel Aviv", true))
    }

    fun getAllStudents(): List<Student> {
        return students
    }

    fun addStudent(student: Student) {
        students.add(student)
    }

    fun getStudentById(id: String): Student? {
        return students.find { it.id == id }
    }

    fun updateStudent(oldId: String, updatedStudent: Student) {
        val index = students.indexOfFirst { it.id == oldId }
        if (index != -1) {
            students[index] = updatedStudent
        } else {
            students.add(updatedStudent)
        }
    }

    fun deleteStudent(id: String) {
        students.removeAll { it.id == id }
    }
}
