/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaescuela;

/**
 *
 * @author camper
 */
public class Profesor {
        private String nombre;
        private String especialidad;
        
        public Profesor(String nombre, String especialidad){
            this.nombre = nombre;
            this.especialidad = especialidad;
            
        }
        
        //get y set n y esp
        
        public String getNombre(){
                return nombre;
        }
        
        public void setNombre(String nombre){
                this.nombre = nombre;
        }
        
        public String getEspecialidad(){
            return especialidad;
        }
        
        public void setEspecialidad(String especialidad){
            this.especialidad = especialidad;
        }
}
