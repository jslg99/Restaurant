package com.mycompany.restaurante;


public class Hamburguesa {
    
    // Atributos privados y 'final' para garantizar la inmutabilidad (Regla 1)
    private final String tipoPan;
    private final String tipoCarne;
    private final boolean conQueso;
    private final String ingredientesAdicionales;

    // Constructor privado que recibe el Builder (Regla 2 y 3)
    private Hamburguesa(HamburguesaBuilder builder) {
        this.tipoPan = builder.tipoPan;
        this.tipoCarne = builder.tipoCarne;
        this.conQueso = builder.conQueso;
        this.ingredientesAdicionales = builder.ingredientesAdicionales;
    }

    // Solo métodos Getters, no hay Setters para mantener la inmutabilidad
    public String getTipoPan() { return tipoPan; }
    public String getTipoCarne() { return tipoCarne; }
    public boolean isConQueso() { return conQueso; }
    public String getIngredientesAdicionales() { return ingredientesAdicionales; }

    @Override
    public String toString() {
        return "Hamburguesa [" +
                "Pan='" + tipoPan + '\'' +
                ", Carne='" + tipoCarne + '\'' +
                ", Queso=" + (conQueso ? "Sí" : "No") +
                ", Adicionales='" + ingredientesAdicionales + '\'' +
                ']';
    }

    // --- CLASE BUILDER (ESTÁTICA INTERNA) ---
    public static class HamburguesaBuilder {
        // Atributos obligatorios
        private final String tipoPan;
        private final String tipoCarne;
        
        // Atributos opcionales (inicializados con valores por defecto)
        private boolean conQueso = false;
        private String ingredientesAdicionales = "Ninguno";

        // Constructor del Builder con atributos obligatorios (Regla 4)
        public HamburguesaBuilder(String tipoPan, String tipoCarne) {
            this.tipoPan = tipoPan;
            this.tipoCarne = tipoCarne;
        }

        // Métodos de configuración para atributos opcionales (Regla 5)
        // Devuelven 'this' para permitir el encadenamiento (Fluent Interface)
        public HamburguesaBuilder agregarQueso(boolean conQueso) {
            this.conQueso = conQueso;
            return this;
        }

        public HamburguesaBuilder agregarIngredientesAdicionales(String ingredientes) {
            this.ingredientesAdicionales = ingredientes;
            return this;
        }

        // Método build para construir y devolver la instancia final (Regla 6)
        public Hamburguesa build() {
            return new Hamburguesa(this);
        }
    }
}