package com.example.lib

fun main(){
    // Laptop
    val laptop: Computer = laptop("Apple",4000, "Light blue", 13.6f)
    println(laptop.checkBattery())

    // Smartphone
    val smartPhone: Computer = SmartPhone("Samsung", 3400, "Green")
    println(smartPhone.checkBattery())
}

