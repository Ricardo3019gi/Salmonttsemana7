package duoc.salmontt.ui;

import data.GestorUnidades;


public class Main {
    public static void main(String[] args) {
        GestorUnidades gestor = new GestorUnidades();

        // Opción A: llamar al método que recorre y muestra todo
        System.out.println("Mostrar todas las unidades (método del gestor):\n");
        gestor.mostrarTodas();

        // Opción B: obtener la lista y recorrer desde aquí (también polimórfico)
        System.out.println("Mostrar todas las unidades (recorrido desde Main):\n");
        gestor.getUnidades().forEach(u -> u.mostrarInformacion());

        System.out.println("Ejecución finalizada.");
    }
}