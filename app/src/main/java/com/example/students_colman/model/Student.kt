package com.example.students_colman.model

data class Student(
    val id: String,
    val name: String,
    val avatarUrl: String,
    var isChecked: Boolean = false
)
