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
    private lateinit var phoneTextView: TextView
    private lateinit var addressTextView: TextView
    private lateinit var avatarImageView: ImageView
    private lateinit var checkedCheckBox: CheckBox
    private var studentId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_details)

        nameTextView = findViewById(R.id.tv_student_name)
        idTextView = findViewById(R.id.tv_student_id)
        phoneTextView = findViewById(R.id.tv_student_phone)
        addressTextView = findViewById(R.id.tv_student_address)
        avatarImageView = findViewById(R.id.iv_student_avatar)
        checkedCheckBox = findViewById(R.id.cb_student_checked)

        studentId = intent.getStringExtra("student_id")
        
        loadStudentData()

        val editButton: Button = findViewById(R.id.btn_edit)
        editButton.setOnClickListener {
            val intent = Intent(this, EditStudentActivity::class.java)
            intent.putExtra("student_id", studentId)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadStudentData()
    }

    private fun loadStudentData() {
        val student = studentId?.let { StudentModel.getStudentById(it) }

        student?.let {
            nameTextView.text = it.name
            idTextView.text = it.id
            phoneTextView.text = it.phone
            addressTextView.text = it.address
            checkedCheckBox.isChecked = it.isChecked
            checkedCheckBox.isEnabled = false
        } ?: finish() // If student not found (e.g. deleted), close the activity
    }
}
