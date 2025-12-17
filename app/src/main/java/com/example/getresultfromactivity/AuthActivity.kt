package com.example.getresultfromactivity

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContract
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.core.view.isVisible
import com.example.getresultfromactivity.databinding.ActivityAuthBinding

class AuthActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAuthBinding

    companion object {
        private const val KEY_CHECKBOX_STATE = "checkbox_state"
        private const val KEY_USER_NAME = "user_name"
    }

    class AuthResultContract : ActivityResultContract<Boolean, User?>() {
        override fun createIntent(context: Context, input: Boolean): Intent {
            Log.d("ДЗ_6", "${(context as? Activity)?.localClassName} createIntent")
            return Intent(context, AuthActivity::class.java).apply {
                putExtra(KEY_CHECKBOX_STATE, input)
            }
        }

        override fun parseResult(resultCode: Int, intent: Intent?): User? {
            Log.d("ДЗ_6", "AuthActivity parseResult")
            if (resultCode == RESULT_OK) {
                val user: User = intent?.let {
                    IntentCompat.getParcelableExtra(it, KEY_USER_NAME, User::class.java)
                } ?: return null
                return user
            }
            return null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("ДЗ_6", "AuthActivity onCreate")
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val checkBoxState = intent.extras?.getBoolean(KEY_CHECKBOX_STATE)
        if (checkBoxState == false) {
            binding.textInputLayoutUserMiddleName.isVisible = false
        }

        binding.buttonSaveData.setOnClickListener {
            val user = User(
                lastName = binding.userLastName.text.toString(),
                firstName = binding.userFirstName.text.toString(),
                middleName = binding.userMiddleName.text.toString()
            )
            val resultIntent = Intent().apply {
                putExtra(KEY_USER_NAME, user)
            }
            setResult(Activity.RESULT_OK, resultIntent)
            Toast.makeText(applicationContext, "Отправлено", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("ДЗ_6", "AuthActivity onStart")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        Log.d("ДЗ_6", "AuthActivity onRestoreInstanceState")
    }

    override fun onResume() {
        super.onResume()
        Log.d("ДЗ_6", "AuthActivity onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("ДЗ_6", "AuthActivity onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("ДЗ_6", "AuthActivity onStop")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("ДЗ_6", "AuthActivity onSaveInstanceState")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("ДЗ_6", "AuthActivity onDestroy")
    }
}