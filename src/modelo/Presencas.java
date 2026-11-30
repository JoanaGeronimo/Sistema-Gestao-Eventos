/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "presencas")
@IdClass(PresencasID.class)
@NamedQueries({
    @NamedQuery(
            name = "Presencas.somarHorasPorMatricula",
            query = "SELECT COALESCE(SUM(p.qtdehoras), 0) FROM Presencas p WHERE p.matriculas.idmatriculas = :matriculaId"
    ),
    @NamedQuery(
            name = "Presencas.buscarPorProntuario",
            query = "SELECT p FROM Presencas p WHERE p.matriculas.participantes.prontuario = :prontuario"
    ),
    @NamedQuery(
        name = "Presencas.buscarPresencaPorMatricula ",
        query = "SELECT p FROM Presencas p WHERE p.matriculas.idmatriculas = :matriculaId")

})
public class Presencas implements Serializable {

    @Id
    @Column(name = "idpresenca")
    private int idpresenca;

    @Temporal(TemporalType.DATE)
    @Column(name = "data")
    private Date date;

    @Column(name = "qtdehoras")
    private int qtdehoras;

    @Id
    @ManyToOne
    @JoinColumn(name = "idmatriculas", referencedColumnName = "idmatriculas")
    private Matriculas matriculas;

    public Presencas() {
    }

    public Matriculas getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(Matriculas matriculas) {
        this.matriculas = matriculas;
    }

    public int getIdpresenca() {
        return idpresenca;
    }

    public void setIdpresenca(int idpresenca) {
        this.idpresenca = idpresenca;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getQtdehoras() {
        return qtdehoras;
    }

    public void setQtdehoras(int qtdehoras) {
        this.qtdehoras = qtdehoras;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 89 * hash + Objects.hashCode(this.matriculas);
        hash = 89 * hash + this.idpresenca;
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
        final Presencas other = (Presencas) obj;
        if (this.idpresenca != other.idpresenca) {
            return false;
        }
        return Objects.equals(this.matriculas, other.matriculas);
    }

}
