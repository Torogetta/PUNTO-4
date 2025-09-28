/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clasespunto4;

/**
 *
 * @author tomas
 */
public class Main {
    public static void main(String[] args) {
        
        Materia m = new Materia("ING01", "Ingeniería", 3);

        m.agregarGrupo(0, new GrupoMateria(1, "Profesor A", 4.5, 20, 18));
        m.agregarGrupo(1, new GrupoMateria(2, "Profesor B", 3.8, 25, 20));
        m.agregarGrupo(2, new GrupoMateria(3, "Profesor C", 2.9, 15, 10));

        
        System.out.println("===== REPORTE GENERAL =====");
        m.reporte();

        
        System.out.println("\n% que perdió el grupo 2: " + 
            m.buscarGrupo(2).toString());

        
        System.out.println("\nBuscando grupo 3:");
        System.out.println(m.buscarGrupo(3));
        System.out.println("\nBuscando grupo 5:");
        System.out.println(m.buscarGrupo(5));

        
        System.out.println("\nMayor promedio de grupo: " + m.mayorPromedio());

        
        m.modificarProfesor(1, "Profesor X");
        System.out.println(m.buscarGrupo(1));
    }
}

