/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaescuela;

/**
 *
 * @author camper
 */
public class Boletin {
        private double nota1;
        private double nota2;
        private double notaFinal;
        
        public Boletin(double nota1, double nota2){
                actualizarNotas(nota1, nota2);
        }
        
        private void calcularPromedio(){
                double sumaNotas = nota1 + nota2;
                sumaNotas /= 2;
                notaFinal = sumaNotas;
        }
        
        public void actualizarNotas(double nota1, double nota2){
            this.nota1 = nota1;
            this.nota2 = nota2;
            calcularPromedio();
            
        }
        
        public double getNota1(){
                return nota1;
        }
        
        public double getNota2(){
                return nota2;
        }
        
        public double getNotaFinal(){
                return notaFinal;
        }
}
