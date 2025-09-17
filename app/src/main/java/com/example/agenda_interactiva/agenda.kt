package com.example.agenda_interactiva

class agenda {

    private val contacto = mutableListOf<cls_contacto>()

    fun agregarContacto (nombre: String, numero: String) {
        contacto.add(cls_contacto(nombre, numero))
    }

    fun mostrarTodosLosContactos () {
        if (contacto.isEmpty()) {
            println("No existe contacto")
        } else {
            println("Contactos:")
            contacto.forEachIndexed { index, contacto ->
                println("${index + 1}. Nombre: ${contacto.nombre} - Teléfono: ${contacto.numero}")
            }
        }
    }

    fun buscarContacto(nombre: String) {
        var encontrar = false;

        for (i in contacto){
            if (i.nombre.equals(nombre, ignoreCase = true)) {
                println("Nombre: " + i.nombre + " Numero: " + i.numero)
                encontrar = true
            }
        }
        if(!encontrar){
            println("No existe")
        }
    }
}