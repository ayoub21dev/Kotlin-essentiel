package com.ayoub.kotlinessentiel.demo


import com.ayoub.kotlinessentiel.demo.DataClass.PersonClassicDefault
import com.ayoub.kotlinessentiel.demo.DataClass.PersonClassicManual
import com.ayoub.kotlinessentiel.demo.DataClass.PersonData

fun main() {
    println("--- Test depuis MainDemo.kt ---")


    val p1 = PersonData("Ayoub", 30)
    val p2 = PersonClassicDefault("Fatima", 25)

    println("Data Class Object: $p1")
    println("Classic Class Object: $p2")
}