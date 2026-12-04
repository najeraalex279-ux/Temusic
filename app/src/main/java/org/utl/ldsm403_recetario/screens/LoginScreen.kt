package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.utl.ldsm403_recetario.R

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit
) {

    //Variables para guardar los datos
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    //Variable para mostrar el mensaje de error
    var errorLogin by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.Fondo_P))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        //LOGO DE LA APLICACIÓN
        Image(
            painter = painterResource(R.drawable.logo_recetario),
            contentDescription = "Logo de Recetario",
            modifier = Modifier.size(130.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        //NOMBRE DE LA APLICACIÓN
        Text(
            text = "RECETARIO",
            color = colorResource(R.color.Azul_Turquesa),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Tu música en un solo lugar",
            color = colorResource(R.color.Texto_Secundario),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        //CONTENEDOR DEL FORMULARIO
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorResource(R.color.Tarjetas)
            )
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Iniciar sesión",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))

                //CAMPO DE CORREO
                OutlinedTextField(
                    value = correo,
                    onValueChange = {
                        correo = it
                        errorLogin = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Correo electrónico")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = colorResource(R.color.Botones),
                        unfocusedBorderColor = Color.LightGray,
                        focusedLabelColor = colorResource(R.color.Botones),
                        unfocusedLabelColor = Color.LightGray,
                        cursorColor = colorResource(R.color.Botones)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                //CAMPO DE CONTRASEÑA
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        errorLogin = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Contraseña")
                    },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = colorResource(R.color.Botones),
                        unfocusedBorderColor = Color.LightGray,
                        focusedLabelColor = colorResource(R.color.Botones),
                        unfocusedLabelColor = Color.LightGray,
                        cursorColor = colorResource(R.color.Botones)
                    )
                )

                //MENSAJE DE ERROR
                if (errorLogin) {
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "usuario o contraseña incorrectos",
                        color = Color.Red,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                //BOTÓN INGRESAR
                Button(
                    onClick = {

                        if (correo.isNotBlank() && password == "1234") {

                            errorLogin = false
                            onLoginSuccess()

                        } else {

                            errorLogin = true

                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(R.color.Botones),
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text(
                        text = "Ingresar",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen(onLoginSuccess = {})
}
