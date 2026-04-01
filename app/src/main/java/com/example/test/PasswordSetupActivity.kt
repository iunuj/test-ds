package com.example.test

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class PasswordSetupActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_password_setup)

        // Firebase 초기화
        auth = Firebase.auth

        val btnBack = findViewById<TextView>(R.id.btnBack)
        val btnComplete = findViewById<Button>(R.id.btnComplete)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etPasswordConfirm = findViewById<EditText>(R.id.etPasswordConfirm)

        btnBack.setOnClickListener {
            finish()
        }

        btnComplete.setOnClickListener {
            val pw = etPassword.text.toString()
            val pwConfirm = etPasswordConfirm.text.toString()

            if (pw.isEmpty() || pwConfirm.isEmpty()) {
                Toast.makeText(this, "비밀번호를 입력해주세요.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pw != pwConfirm) {
                Toast.makeText(this, "비밀번호가 일치하지 않습니다.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pw.length < 6) {
                Toast.makeText(this, "비밀번호는 6자 이상이어야 합니다.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Firebase 회원가입 실행
            // 실제 앱에서는 이전 화면들로부터 이메일을 넘겨받아야 합니다.
            // 여기서는 테스트를 위해 임시 이메일을 생성합니다.
            val tempEmail = "user_" + System.currentTimeMillis() + "@example.com"

            auth.createUserWithEmailAndPassword(tempEmail, pw)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        // 가입 성공
                        Toast.makeText(this, "회원가입 성공!", Toast.LENGTH_SHORT).show()
                        // 로그인 화면으로 이동하거나 메인 화면으로 이동
                        finishAffinity()
                    } else {
                        // 가입 실패
                        Toast.makeText(this, "가입 실패: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                    }
                }
        }
    }
}
