package com.example.students_colman.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import com.example.students_colman.R
import com.example.students_colman.model.Student
import com.example.students_colman.model.StudentModel

class NewStudentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_student)

        val nameEditText: EditText = findViewById(R.id.et_student_name)
        val idEditText: EditText = findViewById(R.id.et_student_id)
        val phoneEditText: EditText = findViewById(R.id.et_student_phone)
        val addressEditText: EditText = findViewById(R.id.et_student_address)
        val checkedCheckBox: CheckBox = findViewById(R.id.cb_checked)
        val saveButton: Button = findViewById(R.id.btn_save)
        val cancelButton: Button = findViewById(R.id.btn_cancel)

        saveButton.setOnClickListener {
            val name = nameEditText.text.toString()
            val id = idEditText.text.toString()
            val phone = phoneEditText.text.toString()
            val address = addressEditText.text.toString()

            if (name.isEmpty()) {
                nameEditText.error = "Name cannot be empty"
                return@setOnClickListener
            }

            if (id.isEmpty()) {
                idEditText.error = "ID cannot be empty"
                return@setOnClickListener
            }

            val isChecked = checkedCheckBox.isChecked
            val newStudent = Student(id, name, "", phone, address, isChecked)
            StudentModel.addStudent(newStudent)
            finish()
        }

        cancelButton.setOnClickListener {
            finish()
        }
    }
}
