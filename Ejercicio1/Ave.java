/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author ASUS
 */
public class Ave implements Volador, Cantante {

    @Override // Obligatorio cumplir el contrato de Volador
    public void volar() {
        System.out.println("El ave extiende sus alas y comienza a volar por el cielo.");
    }

    @Override // Obligatorio cumplir el contrato de Cantante
    public void cantar() {
        System.out.println("El ave empieza a silbar una hermosa melodía.");
    }
}
