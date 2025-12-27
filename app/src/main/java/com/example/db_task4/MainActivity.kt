package com.example.db_task4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.db_task4.data.AbstractCarFactory
import com.example.db_task4.data.BMWFactory
import com.example.db_task4.data.Car

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { }
        val car = Car.builder()
            .brand("BMW")
            .model("X7")
            .color("Pink")
            .build()

        val factory: AbstractCarFactory = BMWFactory()
        val car2 = factory.createCar()
        println("$car2, $car")
    }
}
