package com.example.students_colman.model

object StudentModel {
    val students = mutableListOf<Student>()

    init {
        // Add some initial data
        students.add(Student("123", "Hillel", "", false))
        students.add(Student("456", "John", "", true))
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

    fun updateStudent(student: Student) {
        val index = students.indexOfFirst { it.id == student.id }
        if (index != -1) {
            students[index] = student
        }
    }

    fun deleteStudent(id: String) {
        students.removeAll { it.id == id }
    }
}
