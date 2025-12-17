package com.example.getresultfromactivity

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.BundleCompat
import com.example.getresultfromactivity.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var user: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("ДЗ_6", "MainActivity onCreate")
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        user = savedInstanceState?.let { BundleCompat.getParcelable(it, USER, User::class.java) }
        updateTextView(user)

        val userLauncher = registerForActivityResult(AuthActivity.AuthResultContract())
        { user ->
            this.user = user
            updateTextView(user)
        }

        binding.buttonAction.setOnClickListener {
            val checkBoxState = binding.checkboxMiddleName.isChecked
            userLauncher.launch(checkBoxState)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("ДЗ_6", "MainActivity onStart")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        Log.d("ДЗ_6", "MainActivity onRestoreInstanceState")
    }

    override fun onResume() {
        super.onResume()
        Log.d("ДЗ_6", "MainActivity onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("ДЗ_6", "MainActivity onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("ДЗ_6", "MainActivity onStop")
    }

    private fun updateTextView(user: User?) {
        binding.textName.text = if (user != null) {
            "${user.lastName} ${user.firstName} ${user.middleName}"
        } else {
            "Введите ФИО"
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("ДЗ_6", "MainActivity onSaveInstanceState")
        outState.putParcelable(USER, user)
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("ДЗ_6", "MainActivity onDestroy")
    }

    companion object {
        private const val USER = "user"
    }
}

/**
 * Вызов методов жизненного цикла
 *
 * При запуске приложения:
 *      MainActivity: onCreate - onStart - onResume
 *
 * При нажатии на кнопку перехода на второй экран:
 *      MainActivity: createIntent - onPause
 *      AuthActivity: onCreate - onStart - onResume
 *      MainActivity: onStop, onSaveInstanceState
 *
 * При заполнении ФИО и нажатии на кнопку "Сохранить":
 *      AuthActivity: onPause
 *      MainActivity: onStart
 *      AuthActivity: parseResult
 *      MainActivity: onResume
 *      AuthActivity: onStop - onDestroy
 *
 * При повороте экрана:
 *      MainActivity: onPause - onStop - onSaveInstanceState - onDestroy -
 *                    onCreate - onStart - onRestoreInstanceState - onResume
 *
 * При сворачивании приложения:
 *      MainActivity: onPause - onStop - onSaveInstanceState
 *
 * При возвращении к приложению:
 *      MainActivity: onStart - onResume
 *
 * При закрытии приложения:
 *      MainActivity: onPause - onStop - onSaveInstanceState - onDestroy
 *
 * */