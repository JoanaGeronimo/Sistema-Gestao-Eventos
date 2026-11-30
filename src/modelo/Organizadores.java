/*
* To change this license header, choose License Headers in Project Properties.
* To change this template file, choose Tools | Templates
* and open the template in the editor.
*/
package modelo;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;


@Entity
@Table(name = "organizadores")
@IdClass(OrganizadoresID.class)
@NamedQueries({
@NamedQuery(name = "Organizadores.todos", query = "SELECT o FROM Organizadores o"),
@NamedQuery(name = "Organizadores.buscarPorIdSemana", 
            query = "SELECT o FROM Organizadores o WHERE o.semana.idsemana = :idsemana")
})public class Organizadores implements Serializable {

@Id
@Column(name="idorganizador")
private int idorganizador;

@Column(name="nome", length = 60)
private String nome;

@Id
@ManyToOne(cascade = CascadeType.REMOVE) 
@JoinColumn(name="idsemana", referencedColumnName = "idsemana")
private Semanas semana;

@ManyToOne(optional = true, cascade = CascadeType.REMOVE)  
@JoinColumn(name = "idcursos", referencedColumnName = "idcursos", nullable = true)  
private Cursos cursos;

public Organizadores() {
}

public Semanas getSemana() {
    return semana;
}

public void setSemana(Semanas semana) {
    this.semana = semana;
}

public int getIdorganizador() {
    return idorganizador;
}

public void setIdorganizador(int idorganizador) {
    this.idorganizador = idorganizador;
}

public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}

public Cursos getCursos() {
    return cursos;
}

public void setCursos(Cursos cursos) {
    this.cursos = cursos;
}

@Override
public int hashCode() {
    int hash = 7;
    hash = 79 * hash + Objects.hashCode(this.semana);
    hash = 79 * hash + this.idorganizador;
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
    final Organizadores other = (Organizadores) obj;
    if (this.idorganizador != other.idorganizador) {
        return false;
    }
    return Objects.equals(this.semana, other.semana);
}



}
