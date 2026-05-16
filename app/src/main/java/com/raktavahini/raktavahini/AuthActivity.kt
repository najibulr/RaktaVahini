package com.raktavahini.raktavahini

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth

class AuthActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                AuthScreen()

            }
        }
    }
}

@Composable
fun AuthScreen() {

    val auth = FirebaseAuth.getInstance()

    val context = LocalContext.current

    var isLogin by remember {
        mutableStateOf(true)
    }

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var confirmPassword by remember {
        mutableStateOf("")
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var confirmPasswordVisible by remember {
        mutableStateOf(false)
    }

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                brush = Brush.verticalGradient(

                    colors = listOf(
                        Color(0xFF0F172A),
                        Color(0xFF111827),
                        Color(0xFF1E293B)
                    )
                )
            ),

        contentAlignment = Alignment.Center

    ) {

        Card(

            shape = RoundedCornerShape(32.dp),

            colors = CardDefaults.cardColors(
                containerColor =
                    Color.White.copy(alpha = 0.08f)
            ),

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)

        ) {

            Column(

                modifier = Modifier.padding(24.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally

            ) {

                Text(

                    text =
                        if (isLogin)
                            "Sign In"
                        else
                            "Sign Up",

                    color = Color.White,

                    fontSize = 34.sp,

                    fontWeight = FontWeight.ExtraBold

                )

                Spacer(
                    modifier = Modifier.height(30.dp)
                )

                // EMAIL

                OutlinedTextField(

                    value = email,

                    onValueChange = {

                        email = it

                    },

                    label = {

                        Text("Email")

                    },

                    singleLine = true,

                    shape = RoundedCornerShape(24.dp),

                    colors = authFieldColors(),

                    modifier = Modifier.fillMaxWidth()

                )

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                // PASSWORD

                OutlinedTextField(

                    value = password,

                    onValueChange = {

                        password = it

                    },

                    label = {

                        Text("Password")

                    },

                    singleLine = true,

                    visualTransformation =

                        if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),

                    trailingIcon = {

                        IconButton(

                            onClick = {

                                passwordVisible =
                                    !passwordVisible

                            }

                        ) {

                            Icon(

                                imageVector =

                                    if (passwordVisible)
                                        Icons.Default.Visibility
                                    else
                                        Icons.Default.VisibilityOff,

                                contentDescription = null,

                                tint = Color(0xFFFF5252)

                            )
                        }
                    },

                    shape = RoundedCornerShape(24.dp),

                    colors = authFieldColors(),

                    modifier = Modifier.fillMaxWidth()

                )

                // CONFIRM PASSWORD

                if (!isLogin) {

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    OutlinedTextField(

                        value = confirmPassword,

                        onValueChange = {

                            confirmPassword = it

                        },

                        label = {

                            Text("Confirm Password")

                        },

                        singleLine = true,

                        visualTransformation =

                            if (confirmPasswordVisible)
                                VisualTransformation.None
                            else
                                PasswordVisualTransformation(),

                        trailingIcon = {

                            IconButton(

                                onClick = {

                                    confirmPasswordVisible =
                                        !confirmPasswordVisible

                                }

                            ) {

                                Icon(

                                    imageVector =

                                        if (confirmPasswordVisible)
                                            Icons.Default.Visibility
                                        else
                                            Icons.Default.VisibilityOff,

                                    contentDescription = null,

                                    tint = Color(0xFFFF5252)

                                )
                            }
                        },

                        shape = RoundedCornerShape(24.dp),

                        colors = authFieldColors(),

                        modifier = Modifier.fillMaxWidth()

                    )
                }

                Spacer(
                    modifier = Modifier.height(32.dp)
                )

                // LOGIN / SIGNUP BUTTON

                Button(

                    onClick = {

                        if (

                            email.isEmpty() ||

                            password.isEmpty()

                        ) {

                            Toast.makeText(

                                context,

                                "Fill all details",

                                Toast.LENGTH_SHORT

                            ).show()

                            return@Button
                        }

                        if (isLogin) {

                            auth.signInWithEmailAndPassword(

                                email,
                                password

                            )

                                .addOnSuccessListener {

                                    Toast.makeText(

                                        context,

                                        "Login Successful",

                                        Toast.LENGTH_SHORT

                                    ).show()

                                    context.startActivity(

                                        Intent(

                                            context,

                                            MainActivity::class.java

                                        )
                                    )
                                }

                                .addOnFailureListener {

                                    Toast.makeText(

                                        context,

                                        it.message,

                                        Toast.LENGTH_LONG

                                    ).show()
                                }

                        } else {

                            if (
                                password != confirmPassword
                            ) {

                                Toast.makeText(

                                    context,

                                    "Passwords do not match",

                                    Toast.LENGTH_SHORT

                                ).show()

                                return@Button
                            }

                            auth.createUserWithEmailAndPassword(

                                email,
                                password

                            )

                                .addOnSuccessListener {

                                    Toast.makeText(

                                        context,

                                        "Account Created",

                                        Toast.LENGTH_SHORT

                                    ).show()

                                    context.startActivity(

                                        Intent(

                                            context,

                                            MainActivity::class.java

                                        )
                                    )
                                }

                                .addOnFailureListener {

                                    Toast.makeText(

                                        context,

                                        it.message,

                                        Toast.LENGTH_LONG

                                    ).show()
                                }
                        }
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFFFF1744)
                    ),

                    shape = RoundedCornerShape(26.dp),

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(62.dp)

                ) {

                    Text(

                        text =
                            if (isLogin)
                                "Sign In"
                            else
                                "Create Account",

                        fontWeight = FontWeight.Bold,

                        color = Color.White,

                        fontSize = 18.sp

                    )
                }

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                // SWITCH BUTTON

                TextButton(

                    onClick = {

                        isLogin = !isLogin

                    }

                ) {

                    Text(

                        text =
                            if (isLogin)
                                "Don't have an account? Sign Up"
                            else
                                "Already have an account? Sign In",

                        color = Color(0xFFFF5252),

                        fontSize = 16.sp,

                        fontWeight = FontWeight.Bold

                    )
                }
            }
        }
    }
}

@Composable
fun authFieldColors() = OutlinedTextFieldDefaults.colors(

    focusedContainerColor =
        Color.White.copy(alpha = 0.06f),

    unfocusedContainerColor =
        Color.White.copy(alpha = 0.04f),

    focusedBorderColor =
        Color(0xFFFF5252),

    unfocusedBorderColor =
        Color.Gray,

    focusedTextColor = Color.White,

    unfocusedTextColor = Color.White,

    focusedLabelColor =
        Color(0xFFFF5252),

    unfocusedLabelColor =
        Color.LightGray,

    cursorColor = Color(0xFFFF5252)

)