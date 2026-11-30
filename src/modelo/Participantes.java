package modelo;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "participantes")
@NamedQueries({
    @NamedQuery(name = "ParticipantesLogin", query = "SELECT p FROM Participantes p WHERE p.usuario = :usuario AND p.senha = :senha"),
    @NamedQuery(name = "Participantes.todos", query = "SELECT p FROM Participantes p"),
    @NamedQuery(name = "Participantes.findByUsuario", query = "SELECT p FROM Participantes p WHERE p.usuario = :usuario"),})
public class Participantes implements Serializable {

    @Id
    @Column(name = "prontuario", length = 9)
    private String prontuario;
    
    @Column(name = "cep", length = 9)
    private String cep;
    
    @Column(name = "cidade", length = 45)
    private String cidade;
    
    @Column(name = "cpf", length = 14)
    private String cpf;

    @Column(name = "email", length = 60)
    private String email;
    
    @Column(name = "endereco", length = 60)
    private String endereco;

    @Column(name = "nome", length = 45)
    private String nome;
    
    @Column(name = "senha", length = 15)
    private String senha;
    
    @Column(name = "telefone", length = 25)
    private String telefone;

    @Column(name = "uf", length = 2)
    private String uf;

    @Column(name = "usuario", length = 15)
    private String usuario;

    @ManyToOne(optional = true)
    @JoinColumn(name = "idcursos", referencedColumnName = "idcursos", nullable = true)
    private Cursos cursos;

    @OneToMany(mappedBy = "participantes", orphanRemoval = true, cascade = CascadeType.ALL)
    List<Matriculas> listaMatriculas;

    public Participantes() {
    }

    public String getProntuario() {
        return prontuario;
    }

    public void setProntuario(String prontuario) {
        this.prontuario = prontuario;
    }

    public Cursos getCursos() {
        return cursos;
    }

    public void setCursos(Cursos cursos) {
        this.cursos = cursos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public List<Matriculas> getListaMatriculas() {
        return listaMatriculas;
    }

    public void setListaMatriculas(List<Matriculas> listaMatriculas) {
        this.listaMatriculas = listaMatriculas;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 73 * hash + Objects.hashCode(this.prontuario);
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
        final Participantes other = (Participantes) obj;
        return Objects.equals(this.prontuario, other.prontuario);
    }

}
