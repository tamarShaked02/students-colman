package com.example.students_colman.activities

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.students_colman.R
import com.example.students_colman.model.Student

class StudentRecyclerAdapter(
    private val students: List<Student>,
    private val onItemClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentRecyclerAdapter.StudentViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.student_list_row, parent, false)
        return StudentViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.bind(student)
    }

    override fun getItemCount() = students.size

    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.tv_student_name)
        private val idTextView: TextView = itemView.findViewById(R.id.tv_student_id)
        private val avatarImageView: ImageView = itemView.findViewById(R.id.iv_student_avatar)
        private val checkedCheckBox: CheckBox = itemView.findViewById(R.id.cb_student_checked)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(students[position])
                }
            }
        }

        fun bind(student: Student) {
            nameTextView.text = student.name
            idTextView.text = student.id
            checkedCheckBox.isChecked = student.isChecked
            checkedCheckBox.setOnCheckedChangeListener { _, isChecked ->
                student.isChecked = isChecked
            }
        }
    }
}
