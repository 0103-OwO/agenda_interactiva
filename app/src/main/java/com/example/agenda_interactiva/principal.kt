package com.example.agenda_interactiva

import android.R
import kotlin.system.exitProcess

fun main(){

    var agenda = agenda()
    var salir : Boolean = true
    while (salir != false) {
    println("Mi agenda")
    println("1.- Añadir nuevo contacto")
    println("2.- Mostrar todos los contactos")
    println("3.- Buscar comtacto")
    println("4.- Salir")
    println("Elige una opcion")
    var opc= readln().toInt()


        when (opc) {
            1 -> {
                println("Ingresa el nombre")
                val nombre = readln().toString()
                println("Ingresa el numero")
                val numero = readln().toString()
                agenda.agregarContacto(nombre, numero)

            }

            2 -> {
                agenda.mostrarTodosLosContactos()

            }

            3 -> {
                println("Ingresa el nombre")
                var nombre = readln().toString()
                agenda.buscarContacto(nombre)

            }

            4 -> {
                println("Saliendo...")
                salir = false;
            }

            else -> {
                println("No existe esa opcion")
            }
        }
    }

}