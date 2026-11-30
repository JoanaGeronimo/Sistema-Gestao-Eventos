/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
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
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "matriculas")
@NamedQueries({
    @NamedQuery(
        name = "Matriculas.porEvento",
        query = "SELECT m FROM Matriculas m WHERE m.eventos = :evento"
    ),
    @NamedQuery(
        name = "Matriculas.porParticipanteEEvento",
        query = "SELECT m FROM Matriculas m WHERE m.eventos = :evento AND m.participantes = :participante"
    ),
    @NamedQuery(
        name = "Matriculas.proximoId",
        query = "SELECT MAX(m.idmatriculas) FROM Matriculas m"
    )
})
public class Matriculas implements Serializable {

    @Id
    @Column(name = "idmatriculas")
    private int idmatriculas;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "data")
    private Date data;

    @Column(name = "status", length = 1)
    private String status;
    
    @ManyToOne
    @JoinColumn(name = "ideventos", referencedColumnName = "ideventos")
    private Eventos eventos;

    @ManyToOne
    @JoinColumn(name = "prontuario", referencedColumnName = "prontuario")
    private Participantes participantes;

    @OneToMany(mappedBy = "matriculas", orphanRemoval = true, cascade = CascadeType.ALL)
    List<Presencas> listaPresencas;
    
    public Matriculas() {
    }

    public Eventos getEventos() {
        return eventos;
    }

    public void setEventos(Eventos eventos) {
        this.eventos = eventos;
    }

    public int getIdmatriculas() {
        return idmatriculas;
    }

    public void setIdmatriculas(int idmatriculas) {
        this.idmatriculas = idmatriculas;
    }

    public Participantes getParticipantes() {
        return participantes;
    }

    public void setParticipantes(Participantes participantes) {
        this.participantes = participantes;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Presencas> getListaPresencas() {
        return listaPresencas;
    }

    public void setListaPresencas(List<Presencas> listaPresencas) {
        this.listaPresencas = listaPresencas;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + this.idmatriculas;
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
        final Matriculas other = (Matriculas) obj;
        return this.idmatriculas == other.idmatriculas;
    }
    

    

    
}
