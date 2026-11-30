/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "eventos")
@NamedQueries({
    @NamedQuery(name = "Eventos.todos", query = "SELECT e FROM Eventos e"),})

public class Eventos implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ideventos")
    private int ideventos;
    
    @Column(name = "cargahoraria")
    private int cargahoraria;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "dataevento")
    private Date dataevento;
    
    @Column(name = "numerovagas")
    private int numerovagas;
    
    @Column(name = "qtdeinscrito")
    private int qtdeinscrito;
    
    @Column(name = "titulo", length = 80)
    private String titulo;
    
    @ManyToOne
    @JoinColumn(name="idsemana", referencedColumnName = "idsemana")
    private Semanas semanas;

    @OneToMany(mappedBy = "eventos", orphanRemoval = true, cascade = CascadeType.ALL)
    List<Matriculas> listaMatriculas = new ArrayList<>();
    
    @OneToMany(mappedBy = "eventos", orphanRemoval = true, cascade = CascadeType.ALL)
    List<Responsaveis> listaResponsaveis;
    
    public Eventos() {
    }

    public Semanas getSemanas() {
        return semanas;
    }

    public void setSemanas(Semanas semanas) {
        this.semanas = semanas;
    }

    public int getIdeventos() {
        return ideventos;
    }

    public void setIdeventos(int ideventos) {
        this.ideventos = ideventos;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getCargahoraria() {
        return cargahoraria;
    }

    public void setCargahoraria(int cargahoraria) {
        this.cargahoraria = cargahoraria;
    }

    public int getNumerovagas() {
        return numerovagas;
    }

    public void setNumerovagas(int numerovagas) {
        this.numerovagas = numerovagas;
    }

    public int getQtdeinscrito() {
        return qtdeinscrito;
    }

    public void setQtdeinscrito(int qtdeinscrito) {
        this.qtdeinscrito = qtdeinscrito;
    }

    public List<Matriculas> getListaMatriculas() {
        return listaMatriculas;
    }

    public void setListaMatriculas(List<Matriculas> listaMatriculas) {
        this.listaMatriculas = listaMatriculas;
    }

    public List<Responsaveis> getListaResponsaveis() {
        return listaResponsaveis;
    }

    public void setListaResponsaveis(List<Responsaveis> listaResponsaveis) {
        this.listaResponsaveis = listaResponsaveis;
    }

    public Date getDataevento() {
        return dataevento;
    }

    public void setDataevento(Date dataevento) {
        this.dataevento = dataevento;
    }
    

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 89 * hash + this.ideventos;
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
        final Eventos other = (Eventos) obj;
        return this.ideventos == other.ideventos;
    }
    
}
