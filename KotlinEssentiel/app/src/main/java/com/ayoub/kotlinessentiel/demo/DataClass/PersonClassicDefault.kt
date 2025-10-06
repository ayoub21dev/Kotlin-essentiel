package com.ayoub.kotlinessentiel.demo.DataClass



class PersonClassicDefault(val name: String, val age: Int)

// Version 2: Manual overrides
class PersonClassicManual(val name: String, val age: Int) {

    fun copy(name: String = this.name, age: Int = this.age): PersonClassicManual {
        return PersonClassicManual(name, age)
    }

    override fun toString(): String {
        return "PersonClassicManual(name=$name, age=$age)"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is PersonClassicManual) return false
        if (name != other.name) return false
        if (age != other.age) return false
        return true
    }

    override fun hashCode(): Int {
        return 31 * name.hashCode() + age
    }
}