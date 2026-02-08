package com.example.lib

fun main(){
    // Shoe
    val shoe: Product = Shoe("Addidas", 40, 103)
    println(shoe.identifyProductCategory())

    // Tshirt
    val tshirt: Product = Tshirt("Brandy Melville", 320, 1)
    println(tshirt.identifyProductCategory())

    // Book
    val book: Product = Book("Hunger Games", 410, 3)
    println(book.identifyProductCategory())
}