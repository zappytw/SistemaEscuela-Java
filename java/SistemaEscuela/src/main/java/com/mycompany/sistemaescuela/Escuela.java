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

public class Escuela {
        private String nombre;
        private List<Curso> cursos;
        
        public Escuela(String nombre){
            this.nombre = nombre;
            this.cursos = new ArrayList<>();
        }
        
        public void agregarCurso(Curso curso){
            cursos.add(curso);
        }
        
        public void eliminarCurso(Curso curso){
            cursos.remove(curso);
        }
        
        public Curso buscarCurso(String nombre){
            for(Curso c : cursos){
                if(c.getNombre().equals(nombre)){
                    return c;
                }
            }
            return null;
        }
        
          public String getNombre(){
                return nombre;
        }
        
        public void setNombre(String nombre){
                this.nombre = nombre;
        }
        
        public List<Curso> getCursos(){
            return cursos;
        }
}
