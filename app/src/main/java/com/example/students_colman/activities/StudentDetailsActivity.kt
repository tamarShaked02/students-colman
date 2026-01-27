package com.example.students_colman.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import com.example.students_colman.R
import com.example.students_colman.model.StudentModel

class StudentDetailsActivity : AppCompatActivity() {

    private lateinit var nameTextView: TextView
    private lateinit var idTextView: TextView
    private lateinit var avatarImageView: ImageView
    private lateinit var checkedCheckBox: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_details)

        nameTextView = findViewById(R.id.tv_student_name)
        idTextView = findViewById(R.id.tv_student_id)
        avatarImageView = findViewById(R.id.iv_student_avatar)
        checkedCheckBox = findViewById(R.id.cb_student_checked)

        val studentId = intent.getStringExtra("student_id")
        val student = studentId?.let { StudentModel.getStudentById(it) }

        student?.let {
            nameTextView.text = it.name
            idTextView.text = it.id
            checkedCheckBox.isChecked = it.isChecked
            checkedCheckBox.isEnabled = false
        }

        val editButton: Button = findViewById(R.id.btn_edit)
        editButton.setOnClickListener {
            val intent = Intent(this, EditStudentActivity::class.java)
            intent.putExtra("student_id", studentId)
            startActivity(intent)
        }
    }
    override fun onResume() {
        super.onResume()
        val studentId = intent.getStringExtra("student_id")
        val student = studentId?.let { StudentModel.getStudentById(it) }

        student?.let {
            nameTextView.text = it.name
            idTextView.text = it.id
            checkedCheckBox.isChecked = it.isChecked
        }
    }
}
