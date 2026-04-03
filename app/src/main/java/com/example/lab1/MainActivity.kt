package com.example.lab1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab1.ui.theme.Lab1Theme

// Основной класс приложения, наследуется от ComponentActivity
class MainActivity : ComponentActivity() {
    // onCreate - вызывается при запуске приложения
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContent - задаём содержимое экрана в стиле Jetpack Compose
        setContent {
            Lab1Theme { // применяем тему оформления
                Surface(
                    modifier = Modifier.fillMaxSize(), // занимаем весь экран
                    color = MaterialTheme.colorScheme.background
                ) {
                    MyUI() // вызываем функцию построения интерфейса
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable // аннотация - функция является элементом интерфейса Jetpack Compose
fun MyUI() {
    // remember сохраняет значение при перерисовке экрана.
    // mutableStateOf делает переменную реактивной - когда она меняется интерфейс сам обновляется
    var value1 by remember { mutableStateOf("") }
    var value2 by remember { mutableStateOf("") }
    var value3 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    // контекст - нужен для всплывающих сообщений Toast
    val context = LocalContext.current

    // Column - вертикальный контейнер, элементы сверху вниз
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Перемножение 3-х чисел", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))

        // TextField - поле ввода текста
        TextField(
            value = value1,
            onValueChange = { value1 = it },
            //onValueChange срабатывает при каждом нажатии клавиши и записывает новый текст в переменную
            //it - это введённый текст
            textStyle = TextStyle(fontSize = 24.sp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Число 1") },
            modifier = Modifier.padding(8.dp)
        )
        TextField(
            value = value2,
            onValueChange = { value2 = it },
            textStyle = TextStyle(fontSize = 24.sp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Число 2") },
            modifier = Modifier.padding(8.dp)
        )
        TextField(
            value = value3,
            onValueChange = { value3 = it },
            textStyle = TextStyle(fontSize = 24.sp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Число 3") },
            modifier = Modifier.padding(8.dp)
        )

        // Кнопка вычисления
        Button(
            modifier = Modifier.padding(16.dp),
            onClick = {
                // try-catch - обработка ошибки если введено не число
                try {
                    val a = value1.toDouble() // преобразуем строку в число
                    val b = value2.toDouble()
                    val c = value3.toDouble()
                    result = (a * b * c).toString() // перемножаем и сохраняем
                    //текст внизу экрана обновляется автоматически благодаря реактивности
                    // Toast - всплывающее сообщение с результатом
                    Toast.makeText(context, "$a × $b × $c = ${a*b*c}", Toast.LENGTH_LONG).show()
                } catch (_: NumberFormatException) {
                    Toast.makeText(context, "Введите числа!", Toast.LENGTH_SHORT).show()
                }
            }
        ) {
            Text("Вычислить", fontSize = 24.sp) // надпись на кнопке
        }

        // Вывод результата
        Text(
            text = "Результат = $result",
            color = Color.Green,
            fontSize = 24.sp
        )
    }
}