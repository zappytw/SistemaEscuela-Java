/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaescuela;

/**
 *
 * @author camper
 */
public class Estudiante {
        private String nombre;
        private int edad;
        private Boletin boletin;
        
        public Estudiante(String nombre, int edad, double nota1, double nota2){
                this.nombre = nombre;
                this.edad = edad;
                
                this.boletin = new Boletin(nota1, nota2);
        }
        
        
        public String getNombre(){
                return nombre;
        }
        
        public void setNombre(String nombre){
                this.nombre = nombre;
        }
        
        public int getEdad(){
                return edad;
        }
        
        public void setEdad(int edad){
                this.edad = edad;
        }
        
        public Boletin getBoletin(){
            return this.boletin;
        }
        
        public double getNotaFinal(){
            return boletin.getNotaFinal();
        }
        
        public boolean estaAprobado(double notaMinima){
            if(getNotaFinal() >= notaMinima){
                return true;
            } else {
                return false;
            }
        }
}
