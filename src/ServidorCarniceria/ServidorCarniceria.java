/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package ServidorCarniceria;

import java.io.*;
import java.net.*;

public class ServidorCarniceria {
   
    static Carniceria tienda1 = new Carniceria("carnicería 'La carniceria del pueblo'", 10);
    static Carniceria tienda2 = new Carniceria("carnicería 'El del sombrero'", 10);
    static Carniceria tienda3 = new Carniceria("carnicería 'El toro bravo '", 10);
 
    public static void main(String[] args) {
        int puerto = 5000; 

        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("====================================");
            System.out.println("   SERVIDOR CARNICERÍA INICIADO");
            System.out.println("   Esperando clientes en puerto " + puerto + "...");
            System.out.println("====================================");

            while (true) {
               
                Socket clienteSocket = servidor.accept();
                System.out.println("--> Nuevo cliente conectado: " + clienteSocket.getInetAddress());

                
                new Thread(new ManejadorCliente(clienteSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    
    static Carniceria getTienda(int id) {
        switch (id) {
            case 1: return tienda1;
            case 2: return tienda2;
            case 3: return tienda3;
            default: return null;
        }
    }
}

// HILO QUE ATIENDE A CADA CLIENTE INDIVIDUALMENTE
class ManejadorCliente implements Runnable {
    private Socket socket;

    public ManejadorCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
            DataInputStream entrada = new DataInputStream(socket.getInputStream());
            DataOutputStream salida = new DataOutputStream(socket.getOutputStream())
        ) {
            
            String mensaje = entrada.readUTF();
            String[] partes = mensaje.split(" ");
            String comando = partes[0];

            String respuesta = "ERROR";

            if (comando.equals("ESTADO")) {
                
                respuesta = "1." + ServidorCarniceria.tienda1.getEstado() + "\n" +
                            "2." + ServidorCarniceria.tienda2.getEstado() + "\n" +
                            "3." + ServidorCarniceria.tienda3.getEstado();
            } 
            else if (comando.equals("COMPRAR")) {
                int idTienda = Integer.parseInt(partes[1]);
                int cantidad = Integer.parseInt(partes[2]);
                Carniceria tienda = ServidorCarniceria.getTienda(idTienda);
                
                if (tienda != null) {
                    
                    boolean exito = tienda.comprarCarne(cantidad);
                    respuesta = exito ? "COMPRA EXITOSA" : "ERROR EN COMPRA";
                }
            } 
            else if (comando.equals("SURTIR")) {
                int idTienda = Integer.parseInt(partes[1]);
                int cantidad = Integer.parseInt(partes[2]);
                Carniceria tienda = ServidorCarniceria.getTienda(idTienda);
                
                if (tienda != null) {
                    tienda.resurtirCarne(cantidad);
                    respuesta = "SURTIDO EXITOSO";
                }
            }

           
            salida.writeUTF(respuesta);

        } catch (IOException e) {
            System.out.println("Cliente desconectado.");
        }
    }
}


class Carniceria {
    private String nombre;
    private int stock;
    
    public Carniceria(String nombre, int stock) { this.nombre = nombre; this.stock = stock; }

    public String getEstado() { return String.format("[%s] Stock: %d", nombre, stock); }

    public synchronized boolean comprarCarne(int cantidad) {
       
        while (stock < cantidad) {
            try {
                System.out.println("   [ESPERA] Stock insuficiente en " + nombre);
                wait(); 
            } catch (InterruptedException e) { return false; }
        }
        stock -= cantidad;
        notifyAll();
        System.out.println("   [VENTA] Se vendieron " + cantidad + "kg en " + nombre);
        return true;
    }

    public synchronized void resurtirCarne(int cantidad) {
        stock += cantidad;
        System.out.println("   [SURTIDO] Llegaron " + cantidad + "kg a " + nombre);
        notifyAll();
    }
}
