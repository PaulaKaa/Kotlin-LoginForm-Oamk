package com.example.loginform

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.loginform.ui.theme.LoginformTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginformTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginformTrial(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
@Composable
fun LoginformTrial(modifier: Modifier = Modifier){
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val reusableModifier = Modifier
        .padding(8.dp)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
    ) {
        Text(text = "Login", modifier = reusableModifier.padding(top = 8.dp), color = Color(0xFF6200EE), fontSize = 18.sp)
        OutlinedTextField(
            modifier = reusableModifier.fillMaxWidth().padding(horizontal = 8.dp),
            value= username,
            onValueChange = { username = it},
            singleLine = true,
            label = {Text("Username")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            trailingIcon = { Icon(imageVector = Icons.Default.Email, contentDescription = "Email") }
            )
        OutlinedTextField(
            modifier = reusableModifier.fillMaxWidth().padding(horizontal = 8.dp),
            value= password,
            onValueChange = { password = it},
            singleLine = true,
            label = {Text( "Password")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "Password") },
            visualTransformation = PasswordVisualTransformation()
        )
        Button( {}, modifier = reusableModifier) {Text(text = "Submit") }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoginformTheme {
        LoginformTrial(modifier = Modifier)
    }
}