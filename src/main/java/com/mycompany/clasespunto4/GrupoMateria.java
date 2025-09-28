/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clasespunto4;

/**
 *
 * @author tomas
 */
public class GrupoMateria {
   
    private final int codGrupo;          
    private String profesor;       
    private double promGrupo;      
    private final int numEstudiantes;    
    private final int ganaron;           

    
    public GrupoMateria(int codGrupo, String profesor, double promGrupo, int numEstudiantes, int ganaron) {
        this.codGrupo = codGrupo;
        this.profesor = profesor;
        this.promGrupo = promGrupo;
        this.numEstudiantes = numEstudiantes;
        this.ganaron = ganaron;
    }

    
    public int getCodGrupo() { return codGrupo; }
    public String getProfesor() { return profesor; }
    public double getPromGrupo() { return promGrupo; }
    public int getNumEstudiantes() { return numEstudiantes; }
    public int getGanaron() { return ganaron; }

    public void setProfesor(String profesor) { this.profesor = profesor; }
    public void setPromGrupo(double promGrupo) { this.promGrupo = promGrupo; }

    
    public double porcentajeQuePerdio() {
        if (numEstudiantes == 0) return 0;
        return ((numEstudiantes - ganaron) * 100.0) / numEstudiantes;
    }

    @Override
    public String toString() {
        return "Grupo: " + codGrupo +
                " | Profesor: " + profesor +
                " | Promedio: " + promGrupo +
                " | Estudiantes: " + numEstudiantes +
                " | Ganaron: " + ganaron +
                " | % Perdió: " + String.format("%.2f", porcentajeQuePerdio()) + "%";
    }
}


