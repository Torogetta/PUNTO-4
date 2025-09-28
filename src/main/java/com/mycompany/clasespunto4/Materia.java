/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clasespunto4;

/**
 *
 * @author tomas
 */
public class Materia {
    private final String codMat;      
    private final String nomMat;      
    private final int numGrupos;      
    private final GrupoMateria[] grupos;

    
    public Materia(String codMat, String nomMat, int numGrupos) {
        this.codMat = codMat;
        this.nomMat = nomMat;
        this.numGrupos = numGrupos;
        this.grupos = new GrupoMateria[numGrupos];
    }

    
    public String getCodMat() { return codMat; }
    public String getNomMat() { return nomMat; }
    public int getNumGrupos() { return numGrupos; }

    
    public void agregarGrupo(int indice, GrupoMateria g) {
        if (indice >= 0 && indice < numGrupos) {
            grupos[indice] = g;
        }
    }

    
    public void reporte() {
        System.out.println("Materia: " + codMat + " - " + nomMat);
        for (GrupoMateria g : grupos) {
            if (g != null) {
                System.out.println(g);
            }
        }
    }

    
    public String buscarGrupo(int codGrupo) {
        for (GrupoMateria g : grupos) {
            if (g != null && g.getCodGrupo() == codGrupo) {
                return g.toString();
            }
        }
        return "No existe un grupo con este código de grupo";
    }

    
    public double mayorPromedio() {
        double mayor = 0;
        for (GrupoMateria g : grupos) {
            if (g != null && g.getPromGrupo() > mayor) {
                mayor = g.getPromGrupo();
            }
        }
        return mayor;
    }

    
    public void modificarProfesor(int codGrupo, String nuevoProfesor) {
        for (GrupoMateria g : grupos) {
            if (g != null && g.getCodGrupo() == codGrupo) {
                g.setProfesor(nuevoProfesor);
                System.out.println("Profesor modificado en grupo " + codGrupo);
                return;
            }
        }
        System.out.println("No existe un grupo con este código de grupo");
    }
}
