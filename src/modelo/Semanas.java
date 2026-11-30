package modelo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "semanas")
@NamedQueries({
    @NamedQuery(name = "Semanas.todasAtivas", query = "SELECT s FROM Semanas s WHERE s.ativa = 'A'"),
    @NamedQuery(name = "Semanas.todasDesativadas", query = "SELECT s FROM Semanas s WHERE s.ativa = 'D'"),
    @NamedQuery(name = "Semanas.buscar", query = "SELECT s FROM Semanas s WHERE LOWER(s.nome) LIKE :termoBusca"),
    @NamedQuery(name = "Semana.buscarPorNome",
            query = "SELECT s FROM Semanas s WHERE s.nome = :nome")
})
public class Semanas implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idsemana")
    private int idsemana;

    @Column(name = "ativa", length = 1)
    private String ativa;

    @Temporal(TemporalType.DATE)
    @Column(name = "fim")
    private Date fim;

    @Temporal(TemporalType.DATE)
    @Column(name = "inicio")
    private Date inicio;

    @Column(name = "local", length = 80)
    private String local;

    @Column(name = "nome", length = 80)
    private String nome;

    @Column(name = "observacao", length = 255)
    private String observacao;

    @OneToMany(mappedBy = "semana", orphanRemoval = true, cascade = CascadeType.ALL)
    List<Organizadores> listaOrganizadores;
    @OneToMany(mappedBy = "semanas", orphanRemoval = true, cascade = CascadeType.ALL)
    List<Eventos> listaEventos;

    public Semanas() {
    }

    public int getIdsemana() {
        return idsemana;
    }

    public void setIdsemana(int idsemana) {
        this.idsemana = idsemana;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public Date getInicio() {
        return inicio;
    }

    public void setInicio(Date inicio) {
        this.inicio = inicio;
    }

    public Date getFim() {
        return fim;
    }

    public void setFim(Date fim) {
        this.fim = fim;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getAtiva() {
        return ativa;
    }

    public void setAtiva(String ativa) {
        this.ativa = ativa;
    }

    public List<Organizadores> getListaOrganizadores() {
        return listaOrganizadores;
    }

    public void setListaOrganizadores(List<Organizadores> listaOrganizadores) {
        this.listaOrganizadores = listaOrganizadores;
    }

    public List<Eventos> getListaEventos() {
        return listaEventos;
    }

    public void setListaEventos(List<Eventos> listaEventos) {
        this.listaEventos = listaEventos;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 71 * hash + Objects.hashCode(this.idsemana);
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
        final Semanas other = (Semanas) obj;
        return Objects.equals(this.idsemana, other.idsemana);
    }

}
