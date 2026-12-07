package com.example.karflex.pages

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.karflex.R
import com.google.android.ads.mediationtestsuite.activities.HomeActivity
import kotlin.random.Random

class VerifyActivity : AppCompatActivity() {

    var generatedOTP: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify)

        generatedOTP = intent.getStringExtra("OTP_CODE") ?: ""

        val btnBack = findViewById<TextView>(R.id.btnBackVerify)
        val etOtp1 = findViewById<EditText>(R.id.etOtp1)
        val etOtp2 = findViewById<EditText>(R.id.etOtp2)
        val etOtp3 = findViewById<EditText>(R.id.etOtp3)
        val etOtp4 = findViewById<EditText>(R.id.etOtp4)
        val tvResend = findViewById<TextView>(R.id.tvResend)
        val btnVerify = findViewById<Button>(R.id.btnVerifyContinue)

        setupOtpAutoMove(etOtp1, etOtp2)
        setupOtpAutoMove(etOtp2, etOtp3)
        setupOtpAutoMove(etOtp3, etOtp4)

        btnBack.setOnClickListener { finish() }

        // kirim ulang kode OTP
        tvResend.setOnClickListener {
            val otp = generateOTP()
            Toast.makeText(this, "Kode OTP baru: ${otp}", Toast.LENGTH_SHORT).show()
            generatedOTP = otp
        }

        // button di klik, dan verifikasi kode otp
        btnVerify.setOnClickListener {

            val code = "${etOtp1.text}${etOtp2.text}${etOtp3.text}${etOtp4.text}"

            if (code.length < 4) {
                // jika kode belum ke-isi semua
                Toast.makeText(
                    this,
                    "Masukkan 4 digit kode verifikasi!",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (code == generatedOTP) {
                // Jika input OTP sama dengan generated OTP
                Toast.makeText(
                    this,
                    "Verifikasi Berhasil!",
                    Toast.LENGTH_SHORT
                ).show()

                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                // jika benar, pindah ke Home Activity
                Toast.makeText(
                    this,
                    "Kode OTP salah",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // function untuk pindah input field otomatis, jika 1 box terisi
    private fun setupOtpAutoMove(current: EditText, next: EditText) {
        current.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s?.length == 1) next.requestFocus()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun generateOTP(): String {
        val temp = StringBuilder()

        for (i in 0 until 4) {
            val randomNum = (0..9).random()
            temp.append(randomNum)
        }

        return temp.toString()
    }
}