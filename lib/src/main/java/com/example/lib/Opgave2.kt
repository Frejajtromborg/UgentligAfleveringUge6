package com.example.lib

/*
Create a new class called Computer. Before you add any more code,
know that you will need to add two additional classes: Laptop and SmartPhone
For a parent class add 3 properties, 2 methods, and a constructor.
For a child class add at least 1 additional property and 1 additional method.
In the main method create a Laptop and a SmartPhone
*/

//Base class
 open class Computer(
    // 3 properties
    val brand: String,
    var price: Int,
    var color: String
){
     // 2 methods
     open fun checkBattery(): String{
        return "Checking battery"
    }

    fun calculateDiscount(): String{
        return "Calculating the discount"
    }
 }
    // Subclass
    // 1 ny properties
    open class laptop(
        brand: String,
        price: Int,
        color: String,
        val size: Float): Computer(brand, price, color){

        fun changeColor(): String{
            color == "Green"
            return "The color is now Green"
        }
        override fun checkBattery(): String {
            return "Checking the battery"
        }
    }

    // Subclass
    class SmartPhone(
        brand: String,
        price: Int,
        color: String,
        ): Computer(brand, price, color){

        val isLocked: Boolean = true

        override fun checkBattery(): String{
            return "Checking the battery again"
        }

        fun changeBackground(): String{
            return "The background is now Justin Drew Bieber kissing me"
        }
    }
