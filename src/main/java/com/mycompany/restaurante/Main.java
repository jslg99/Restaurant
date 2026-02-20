package com.mycompany.restaurante;
public class Main {
    public static void main(String[] args) {
        
        System.out.println("--- SISTEMA DE PEDIDOS DE HAMBURGUESAS ---\n");

        // 1. Creación de una hamburguesa básica (Solo atributos obligatorios)
        Hamburguesa hamburguesaSencilla = new Hamburguesa.HamburguesaBuilder("Pan Blanco", "Carne de Res")
                // No llamamos a los métodos opcionales
                .build();

        // 2. Creación de una hamburguesa completa (Atributos obligatorios + opcionales encadenados)
        Hamburguesa hamburguesaEspecial = new Hamburguesa.HamburguesaBuilder("Pan Brioche", "Doble Carne Angus")
                .agregarQueso(true)
                .agregarIngredientesAdicionales("Lechuga, Tomate, Tocineta, Salsa BBQ")
                .build();

        // 3. Creación de una opción vegetariana
        Hamburguesa hamburguesaVegetariana = new Hamburguesa.HamburguesaBuilder("Pan Integral", "Proteína de Lentejas")
                .agregarIngredientesAdicionales("Cebolla caramelizada, Champiñones")
                .build(); // Omitimos el queso explícitamente

        // Mostrar los resultados por consola
        System.out.println("Pedido 1: " + hamburguesaSencilla.toString());
        System.out.println("Pedido 2: " + hamburguesaEspecial.toString());
        System.out.println("Pedido 3: " + hamburguesaVegetariana.toString());
    }
}