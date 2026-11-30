/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;

/**
 *
 * @author Aluno
 */
public class OrganizadoresID implements Serializable{
    
    private int semana;
    private int idorganizador;

    public int getSemana() {
        return semana;
    }

    public void setSemana(int semana) {
        this.semana = semana;
    }

    public int getIdorganizador() {
        return idorganizador;
    }

    public void setIdorganizador(int idorganizador) {
        this.idorganizador = idorganizador;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + this.semana;
        hash = 97 * hash + this.idorganizador;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final OrganizadoresID other = (OrganizadoresID) obj;
        if (this.semana != other.semana) {
            return false;
        }
        return this.idorganizador == other.idorganizador;
    }
    
    
    
}
