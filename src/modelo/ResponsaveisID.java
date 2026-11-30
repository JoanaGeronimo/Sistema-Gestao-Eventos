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
public class ResponsaveisID implements Serializable{
    private int eventos;
    private int idresponsaveis;

    public int getEventos() {
        return eventos;
    }

    public void setEventos(int eventos) {
        this.eventos = eventos;
    }

    public int getIdresponsaveis() {
        return idresponsaveis;
    }

    public void setIdresponsaveis(int idresponsaveis) {
        this.idresponsaveis = idresponsaveis;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 43 * hash + this.eventos;
        hash = 43 * hash + this.idresponsaveis;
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
        final ResponsaveisID other = (ResponsaveisID) obj;
        if (this.eventos != other.eventos) {
            return false;
        }
        return this.idresponsaveis == other.idresponsaveis;
    }
}
