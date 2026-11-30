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
public class PresencasID implements Serializable{
    
    private int matriculas;;
    private int idpresenca;

    public PresencasID() {
    }

    public int getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(int matriculas) {
        this.matriculas = matriculas;
    }

    
    public int getIdpresenca() {
        return idpresenca;
    }

    public void setIdpresenca(int idpresenca) {
        this.idpresenca = idpresenca;
    }

    public int getIdPresenca() {
        return idpresenca;
    }

    public void setIdPresenca(int idpresenca) {
        this.idpresenca = idpresenca;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 19 * hash + this.matriculas;
        hash = 19 * hash + this.idpresenca;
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
        final PresencasID other = (PresencasID) obj;
        if (this.matriculas != other.matriculas) {
            return false;
        }
        return this.idpresenca == other.idpresenca;
    }

    

   
    
}
