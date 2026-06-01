/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejerccicio2;

/**
 *
 * @author ASUS
 */
public class Pez implements Nadador, Respirador {

    @Override // Implementa Nadador
    public void nadar() {
        System.out.println("El pez mueve sus aletas y nada velozmente.");
    }

    @Override // Implementa Respirador
    public void respirar() {
        System.out.println("El pez absorbe oxígeno del agua a través de sus branquias.");
    }
}