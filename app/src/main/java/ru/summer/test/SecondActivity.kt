package ru.summer.test

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import ru.summer.test.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding
    private var showPass = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.edLogin.setOnClickListener {
            if (binding.edLogin.text.isNullOrBlank()) {
                binding.edLogin.setText("+7")
                binding.edLogin.setSelection(2)
            }
        }

        binding.btSeePass.setOnClickListener {
            showPass = !showPass
            binding.edPass.transformationMethod = if (showPass) {
                HideReturnsTransformationMethod.getInstance()
            } else {
                PasswordTransformationMethod.getInstance()
            }
            binding.edPass.setSelection(binding.edPass.text?.length ?: 0)
        }

        binding.bt.setOnClickListener {
            val login = binding.edLogin.text?.toString().orEmpty()
            val pass = binding.edPass.text?.toString().orEmpty()

            val userLevel = when (login) {
                Constance.user_1 -> if (pass == Constance.user_1_pass) 1 else null
                Constance.user_2 -> if (pass == Constance.user_2_pass) 2 else null
                Constance.user_3 -> if (pass == Constance.user_3_pass) 3 else null
                else -> null
            }

            if (userLevel == null) {
                binding.tverr.visibility = View.VISIBLE
                binding.tverr.text = "Неверный логин или пароль"
            } else {
                val openIntent = Intent(this, ThirdActivity::class.java)
                openIntent.putExtra(ThirdActivity.TOTAL_COUNT, userLevel)
                startActivity(openIntent)
            }
        }
    }
}