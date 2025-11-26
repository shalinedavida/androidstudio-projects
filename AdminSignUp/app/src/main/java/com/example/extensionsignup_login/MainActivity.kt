package com.example.extensionsignup_login.com.example.extensionsignup_login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.extensionsignup_login.ExtensionLogin
import com.example.extensionsignup_login.ExtensionSignUp

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

            setContent {
                      ExtensionLogin()
                      ExtensionSignUp()

                    }
                }
            }




