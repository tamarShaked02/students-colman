package com.example.students_colman.model

data class Student(
    var id: String,
    var name: String,
    var avatarUrl: String,
    var phone: String = "",
    var address: String = "",
    var isChecked: Boolean = false
)
