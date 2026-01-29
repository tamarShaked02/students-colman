package com.example.students_colman.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import com.example.students_colman.R
import com.example.students_colman.model.Student
import com.example.students_colman.model.StudentModel

class EditStudentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_student)

        val nameEditText: EditText = findViewById(R.id.et_student_name)
        val idEditText: EditText = findViewById(R.id.et_student_id)
        val phoneEditText: EditText = findViewById(R.id.et_student_phone)
        val addressEditText: EditText = findViewById(R.id.et_student_address)
        val checkedCheckBox: CheckBox = findViewById(R.id.cb_checked)
        val saveButton: Button = findViewById(R.id.btn_save)
        val cancelButton: Button = findViewById(R.id.btn_cancel)
        val deleteButton: Button = findViewById(R.id.btn_delete)

        val studentId = intent.getStringExtra("student_id")
        val student = studentId?.let { StudentModel.getStudentById(it) }

        student?.let {
            nameEditText.setText(it.name)
            idEditText.setText(it.id)
            phoneEditText.setText(it.phone)
            addressEditText.setText(it.address)
            checkedCheckBox.isChecked = it.isChecked
        }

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
            val updatedStudent = Student(id, name, "", phone, address, isChecked)
            
            if (studentId != null) {
                StudentModel.updateStudent(studentId, updatedStudent)
            }
            finish()
        }

        deleteButton.setOnClickListener {
            studentId?.let { StudentModel.deleteStudent(it) }
            finish()
        }

        cancelButton.setOnClickListener {
            finish()
        }
    }
}
