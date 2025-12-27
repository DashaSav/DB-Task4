package com.example.db_task4.data

interface AbstractCarFactory {
    fun createCar(): Car
}

class BMWFactory : AbstractCarFactory {
    override fun createCar() = BMW()
}

class LadaFactory : AbstractCarFactory {
    override fun createCar() = Lada()
}

class AudiFactory : AbstractCarFactory {
    override fun createCar() = Audi()
}
