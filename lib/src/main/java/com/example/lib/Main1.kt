package com.example.lib


fun main () {
    var employee1 = Employee("Erik", "Poulsen", 20000f)
    println("${employee1.firstName} salary is currently ${employee1.monthlySalary}")

    var employee2 = Employee("Sigurd", "Larsen", 30000f)
    println("${employee2.firstName} salary is currently ${employee2.monthlySalary}")

    println("${employee1.firstName} salary is ${employee1.raiseSalary()} after a raise")
    println("${employee2.firstName} salary is ${employee2.raiseSalary()} after a raise")
}