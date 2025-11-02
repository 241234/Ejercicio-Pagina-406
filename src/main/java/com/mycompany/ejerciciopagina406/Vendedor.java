/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopagina406;


public class Vendedor {
    String nombre; 
    String apellidos; 
    int edad;
    double positivo = 0;
    double negativo = 1;
    double no_valido = -1;
    
    Vendedor(String nombre, String apellidos) {
    this.nombre = nombre;
    this.apellidos = apellidos;
    }
    public double verificarEdad(int edad) {            
    if (edad < 18) { 
        return negativo;
        
    } if (edad > 120) {
        return no_valido;
        
    } else {
        this.edad = edad;
        return positivo;
    }
    }
}
