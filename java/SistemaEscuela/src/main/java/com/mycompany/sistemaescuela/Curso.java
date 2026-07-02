/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaescuela;

/**
 *
 * @author camper
 */
import java.util.List;
import java.util.ArrayList;

public class Curso {
        private String nombre;
        private Profesor profesor;
        private List<Estudiante> estudiantes;
        
        public Curso(String nombre){
            this.nombre = nombre;
            this.estudiantes = new ArrayList<>();
        }
        
        public void asignarProfesor(Profesor profesor){
            this.profesor = profesor;
        }
        
        public void agregarEstudiante(Estudiante estudiante){
            estudiantes.add(estudiante);
        }
        
        public void eliminarEstudiante(Estudiante estudiante){
            estudiantes.remove(estudiante);
        }
        
        public String getNombre(){
                return nombre;
        }
        
        public void setNombre(String nombre){
                this.nombre = nombre;
        }
        
        public Profesor getProfesor(){
            return profesor;
        }
        
        public List<Estudiante> getEstudiantes(){
            return estudiantes;
        }
        
        public double calcularPromedioGeneral(){
            if (estudiantes.isEmpty()) { 
                return 0.0;
            }
            double sumaNotas = 0;
            for(Estudiante e : estudiantes){
                sumaNotas += e.getNotaFinal();
            }
            
            return sumaNotas/estudiantes.size();
        }
}
