/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "responsaveis")
@IdClass(ResponsaveisID.class)
public class Responsaveis implements Serializable {
    
    @Id
    @ManyToOne
    @JoinColumn(name="ideventos", referencedColumnName = "ideventos")
    private Eventos eventos;
    
    @Id
    @Column(name="idresponsaveis")
    private int idresponsaveis;
    
    @ManyToOne
    @JoinColumn(name="prontuario", referencedColumnName = "prontuario")
    private Participantes participantes;

    public Responsaveis() {
    }

    public Eventos getEventos() {
        return eventos;
    }

    public void setEventos(Eventos eventos) {
        this.eventos = eventos;
    }

    public int getIdresponsaveis() {
        return idresponsaveis;
    }

    public void setIdresponsaveis(int idresponsaveis) {
        this.idresponsaveis = idresponsaveis;
    }

    public Participantes getParticipantes() {
        return participantes;
    }

    public void setParticipantes(Participantes participantes) {
        this.participantes = participantes;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 61 * hash + Objects.hashCode(this.eventos);
        hash = 61 * hash + this.idresponsaveis;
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
        final Responsaveis other = (Responsaveis) obj;
        if (this.idresponsaveis != other.idresponsaveis) {
            return false;
        }
        return Objects.equals(this.eventos, other.eventos);
    }
    
    
}
