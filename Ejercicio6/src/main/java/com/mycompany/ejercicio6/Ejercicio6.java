package com.mycompany.ejercicio6;

import javax.swing.JOptionPane;

/**
 *
 * @author Alan Alvarez
 */
public class Ejercicio6 {

    public static void main(String[] args) {
        /*Realiza un programa que simule la venta de 10 boletos en Cinemax,
        el usuario seleccionará la película a ver, el número de boletos a comprar,
        supongamos que el complejo cuenta con 3 salas de exhibición. Ingresar 0 para salir
        Costo del boleto sala 1  $3
        Costo del boleto sala 1  $4
        Costo del boleto sala 1  $5
        Mostrar el total de la venta*/

        String[] peliculas = {
            "Matrix",
            "Your Name",
            "Interstellar",
            "El Padrino",
            "Titanic"
        };

        String[] salas = {
            "Normal",
            "Premium",
            "Inmersiva",};

        int boletos = 10;

        JOptionPane.showMessageDialog(null, "Bienvenido a Cinemax!!");
        String mensaje = "Elige una película:\n";
        String mensajeSala = "Elige una sala:\n";

        for (int i = 0; i < peliculas.length; i++) {
            mensaje += (i + 1) + ". " + peliculas[i] + "\n";
        }
        for (int i = 0; i < salas.length; i++) {
            mensajeSala += (i + 1) + ". " + salas[i] + "\n";
        }

        String opcion = JOptionPane.showInputDialog(null, mensaje);
        if (opcion == null || opcion.isEmpty()) {
            return;
        }

        int indice = Integer.parseInt(opcion) - 1;

        while (indice < 0 || indice >= peliculas.length) {
            JOptionPane.showMessageDialog(null, "Opción inválida");
            opcion = JOptionPane.showInputDialog(null, mensaje);
            indice = Integer.parseInt(opcion) - 1;
        }

        String pelicula = peliculas[indice];

        JOptionPane.showMessageDialog(null, "Elegiste: " + pelicula);

        String opcionSala = JOptionPane.showInputDialog(null, mensajeSala);
        if (opcionSala == null || opcionSala.isEmpty()) {
            return;
        }

        int indiceSala = Integer.parseInt(opcionSala) - 1;

        while (indiceSala < 0 || indiceSala >= salas.length) {
            JOptionPane.showMessageDialog(null, "Opción inválida");
            opcionSala = JOptionPane.showInputDialog(null, mensajeSala);
            indiceSala = Integer.parseInt(opcionSala) - 1;
        }

        String sala = salas[indiceSala];
        JOptionPane.showMessageDialog(null, "Elegiste sala: " + sala);
        int cantidadBoletos = 0;
        String pedido = JOptionPane.showInputDialog(null, "Ingrese boletos a comprar (0 para salir).\nDisponibles: " + boletos);

        if (pedido == null || pedido.isEmpty()) {
            return;
        }

        int pedidoCantidad = Integer.parseInt(pedido);

        if (pedidoCantidad > boletos) {
            JOptionPane.showMessageDialog(null, "No hay suficientes boletos");
            return;
        }
        boletos -= pedidoCantidad;
        cantidadBoletos += pedidoCantidad;

        while (pedidoCantidad != 0 && boletos > 0) {
            pedido = JOptionPane.showInputDialog(null, "Ingrese boletos a comprar (0 para salir).\nDisponibles: " + boletos);

            if (pedido == null || pedido.isEmpty()) {
                return;
            }

            pedidoCantidad = Integer.parseInt(pedido);

            if (pedidoCantidad > boletos) {
                JOptionPane.showMessageDialog(null, "No hay suficientes boletos");
                return;
            }
            boletos -= pedidoCantidad;
            cantidadBoletos += pedidoCantidad;
        }

        double pago;

        if (indiceSala == 0) {
            pago = 3 * cantidadBoletos;
        } else if (indiceSala == 1) {
            pago = 4 * cantidadBoletos;
        } else if(indiceSala == 2){
            pago = 5 * cantidadBoletos;
        }else{
            pago = 0.0;
        }

        JOptionPane.showMessageDialog(
                null, "Total a pagar: " + pago);

    }
}
