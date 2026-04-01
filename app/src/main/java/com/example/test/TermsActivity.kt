package com.example.test

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class TermsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_terms)

        val btnBack = findViewById<TextView>(R.id.btnBack)
        val btnNext = findViewById<Button>(R.id.btnNext)

        // [수정 필요 부분] LoginActivity에서 넘겨받은 이메일 데이터를 받습니다.
        val userEmail = intent.getStringExtra("USER_EMAIL")

        setupTerm(R.id.tvTerm1, R.id.cbTerm1, "서비스 이용약관", "여기에 서비스 이용약관 내용을 넣으세요...")
        setupTerm(R.id.tvTerm2, R.id.cbTerm2, "알림 분석 동의", "여기에 알림 분석 동의 내용을 넣으세요...")
        setupTerm(R.id.tvTerm3, R.id.cbTerm3, "문자 분석 동의", "여기에 문자 분석 동의 내용을 넣으세요...")
        setupTerm(R.id.tvTerm4, R.id.cbTerm4, "알람 설정 동의", "여기에 알람 설정 동의 내용을 넣으세요...")

        btnBack.setOnClickListener { finish() }

        btnNext.setOnClickListener {
            val cb1 = findViewById<CheckBox>(R.id.cbTerm1)
            val cb2 = findViewById<CheckBox>(R.id.cbTerm2)
            val cb3 = findViewById<CheckBox>(R.id.cbTerm3)
            val cb4 = findViewById<CheckBox>(R.id.cbTerm4)

            if (cb1.isChecked && cb2.isChecked && cb3.isChecked && cb4.isChecked) {
                val intent = Intent(this, PasswordSetupActivity::class.java)
                
                // [수정 필요 부분] 비밀번호 설정 화면으로 이메일 데이터를 계속 전달합니다.
                intent.putExtra("USER_EMAIL", userEmail)
                
                startActivity(intent)
            } else {
                Toast.makeText(this, "모든 필수 약관에 동의해주세요.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupTerm(textViewId: Int, checkBoxId: Int, title: String, content: String) {
        val textView = findViewById<TextView>(textViewId)
        val checkBox = findViewById<CheckBox>(checkBoxId)

        textView.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(content)
                .setPositiveButton("확인") { _, _ ->
                    checkBox.isEnabled = true
                    checkBox.setTextColor(Color.BLACK)
                    checkBox.buttonTintList = ColorStateList.valueOf(Color.BLACK)
                }
                .show()
        }
    }
}
