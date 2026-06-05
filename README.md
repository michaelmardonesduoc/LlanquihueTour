# LlanquihueTour

Sistema de gestión orientado a objetos para la agencia de turismo Llanquihue Tour, ubicada en la comuna de Llanquihue, Región de Los Lagos.

## Propósito

Permite representar y gestionar la información de las personas vinculadas a la organización, aplicando principios de encapsulamiento, composición y herencia.

## Estructura de paquetes y clases

- **model/**
  - `Direccion.java` — Representa la dirección física de una persona (composición)
  - `Persona.java` — Clase base con atributos comunes (nombre, teléfono, dirección)
  - `Guia.java` — Extiende Persona, representa a un guía turístico

- **app/**
  - `Main.java` — Clase principal que crea instancias y muestra resultados por consola

## Instrucciones para compilar y ejecutar

1. Abrir el proyecto en IntelliJ IDEA
2. Verificar que el JDK esté configurado (Java 23)
3. Ejecutar la clase `Main.java` con clic derecho → Run 'Main.main()'

## Autor

Michael Mardones — DUOC UC, Desarrollo Orientado a Objetos, Semana 3
