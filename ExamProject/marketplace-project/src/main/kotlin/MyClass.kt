package ru.project.app

class MyClass {
    fun PrintMessage(message: String):String
    {
        return "${this::class.qualifiedName}: ${message}";
    }
}