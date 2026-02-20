# 🥩 Sistema Distribuido: Carnicería (Arquitectura Cliente-Servidor)

Este proyecto es una implementación en **Java** de un modelo Cliente-Servidor multihilo. Fue desarrollado como parte de la Práctica 2 de la materia de Sistemas Distribuidos, con el objetivo de resolver problemas clásicos de concurrencia.

## 🚀 Arquitectura y Conceptos Clave

El sistema simula múltiples sucursales de una carnicería que reciben peticiones de compra y surtido de forma simultánea. Para evitar la corrupción de datos, se implementaron los siguientes conceptos:

* **Sockets TCP:** Comunicación de red confiable entre los nodos (Cliente y Servidor).
* **Multiconexión (Hilos):** El servidor implementa un modelo *Thread-per-connection*. Cada cliente nuevo es atendido por un hilo (`Runnable`) independiente, permitiendo concurrencia real sin bloquear el hilo principal.
* **Monitores y Exclusión Mutua:** Se utiliza la palabra reservada `synchronized` junto con los métodos `wait()` y `notifyAll()` para crear un **Monitor**. Esto evita las **Condiciones de Carrera (Race Conditions)** asegurando que solo un hilo modifique el inventario a la vez.

## 🛠️ Tecnologías Utilizadas
* **Lenguaje:** Java (JDK 8+)
* **Librerías:** `java.net.*`, `java.io.*`
* **IDE Recomendado:** Apache NetBeans

## ⚙️ Cómo ejecutar el proyecto

Para probar el sistema de forma local, necesitas abrir al menos dos terminales.

**1. Levantar el Servidor:**
Navega a la carpeta de los archivos fuente y compila/ejecuta el servidor:
```bash
javac *.java
java ServidorCarniceria

levantar los clientes:
java ClienteCarniceria

📋 Comandos del Cliente
Una vez conectado, el cliente interactúa mediante una interfaz de texto usando la estructura: [comando] [id_tienda] [cantidad]

Consultar estado automático al iniciar.

c 1 5 : Comprar 5kg en la sucursal 1.

s 2 10 : Surtir 10kg en la sucursal 2.

x : Salir y desconectar.
