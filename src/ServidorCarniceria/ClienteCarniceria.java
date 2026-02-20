/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package ServidorCarniceria;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClienteCarniceria {
    public static void main(String[] args) {
        String host = "localhost"; 
        int puerto = 5000;
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CLIENTE DE CARNICERÍA REMOTA ===");

        while (true) {
            try {
              
                System.out.println("\n--- CONSULTANDO TIENDAS REMOTAS ---");
                enviarMensaje(host, puerto, "ESTADO"); 

                System.out.println("-----------------------------------");
                System.out.println("[C]omprar carne (c 1 5)");
                System.out.println("[S]urtir carne  (s 1 10)");
                System.out.println("[X] Salir");
                System.out.print(">> ");
                
                String entrada = scanner.nextLine();
                String[] partes = entrada.split(" ");
                String cmd = partes[0].toLowerCase();

                if (cmd.equals("x")) break;

                String mensajeAEnviar = "";
                
                if (cmd.equals("c")) {
                   
                    mensajeAEnviar = "COMPRAR " + partes[1] + " " + partes[2];
                } else if (cmd.equals("s")) {
                    mensajeAEnviar = "SURTIR " + partes[1] + " " + partes[2];
                }

                if (!mensajeAEnviar.isEmpty()) {
                   
                    enviarMensaje(host, puerto, mensajeAEnviar);
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

  
    private static void enviarMensaje(String host, int puerto, String mensaje) {
    try (Socket socket = new Socket(host, puerto)) { 
        
       
        socket.setSoTimeout(5000); 

        DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
        DataInputStream entrada = new DataInputStream(socket.getInputStream());

        salida.writeUTF(mensaje); 

        try {
            String respuesta = entrada.readUTF(); 
            System.out.println("El servicio muestra: \n" + respuesta);
        } catch (SocketTimeoutException e) {
           
            System.err.println("------------------------------------------------");
            System.err.println("¡TIEMPO AGOTADO! El servidor tarda demasiado.");
            System.err.println("no hay stock y no se confirmo tu compra.");
            System.err.println("------------------------------------------------");
        }

    } catch (IOException e) {
        System.out.println("¡Ocurrío un error vuelva a ejecutar el comando por favor!");
    }
}
}
