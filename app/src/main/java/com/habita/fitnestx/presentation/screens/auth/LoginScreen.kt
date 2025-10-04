package com.habita.fitnestx.presentation.screens.auth

import android.content.Context
import android.graphics.drawable.Icon
import android.graphics.drawable.ShapeDrawable
import android.provider.CalendarContract
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.habita.fitnestx.R

@Composable
fun LoginScreen(navController: NavController) {

val regularFontFamily = FontFamily(Font(R.font.poppins_regular))
val boldFontFamily = FontFamily(Font(R.font.poppins_bold))
    Column(Modifier.padding(top= 20.dp),
        verticalArrangement = Arrangement.SpaceEvenly
        , horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hey There,", color = Color.Black, fontFamily = regularFontFamily, textAlign = TextAlign.Center, style = TextStyle(fontSize = 16.sp))
        Text("Create an Account", color = Color.Black, fontFamily = boldFontFamily, textAlign = TextAlign.Center,style = TextStyle(fontSize = 20.sp))
        MainFormField("Email", R.drawable.message, null, false)
        MainFormField("Password", R.drawable.lock, R.drawable.hide, true)

    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen(navController = rememberNavController())
}

@Composable
fun MainFormField(label: String, leadingIcon: Int, trailingIcon: Int?, isPasswordField: Boolean) {

    val fieldColor = colorResource(R.color.LIGHT_GREY)
    val borderColor = colorResource(R.color.SEMI_LIGHT_GREY)
    val errorColor = Color.Red
    val text = remember { mutableStateOf("") }
    val obscure: MutableState<Boolean> = remember { mutableStateOf(true) }
    val maxLength = 60


    OutlinedTextField(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp).fillMaxWidth(),
        value = text.value,
        onValueChange = { value ->
            if (value.length <= maxLength) {
                text.value = value
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            errorBorderColor = errorColor,
            errorContainerColor = fieldColor,
            errorTextColor = errorColor,
            errorCursorColor = errorColor,
            errorLabelColor = errorColor,
            focusedContainerColor = fieldColor,
            unfocusedContainerColor = fieldColor,
            focusedBorderColor = borderColor,
            unfocusedBorderColor = fieldColor,
            cursorColor = borderColor,
        ),

        shape = CircleShape.copy(CornerSize(10.dp)),
        textStyle = TextStyle(
            textAlign = TextAlign.Start,
            color = borderColor
        ),
        leadingIcon = {

            Icon(
                painterResource(leadingIcon), contentDescription = "leading Icon",
                tint = borderColor
            )
        },
        trailingIcon = {
            if (isPasswordField) {
                IconButton(
                    onClick = {
                         obscure.value = !obscure.value
                    },

                    ) {
                    Icon(
                        painterResource(if (obscure.value) R.drawable.arrow_down_square else trailingIcon!!), contentDescription = "trailing",
                        tint = borderColor,

                        )
                }
            }

        },

        placeholder = {
            Text(
                label,
                color = borderColor,
                fontFamily = FontFamily(
                    Font(R.font.poppins_regular)
                )
            )
        },
        visualTransformation = if (isPasswordField) if (obscure.value) PasswordVisualTransformation() else VisualTransformation.None else VisualTransformation.None,


        )
}