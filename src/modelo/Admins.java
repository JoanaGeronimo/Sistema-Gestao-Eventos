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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "admins")
@NamedQueries({
    @NamedQuery(name = "AdminLogin", query = "SELECT a FROM Admins a WHERE a.login = :login AND a.senha = :senha"),
    @NamedQuery(name = "Admins.findByUsuario", query = "SELECT a FROM Admins a WHERE a.login = :usuario")
})
public class Admins implements Serializable {

    @Id
    @Column(name = "login", length = 15)
    private String login;

    @Column(name = "senha", length = 15)
    private String senha;

    public Admins() {
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.login);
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
        final Admins other = (Admins) obj;
        return Objects.equals(this.login, other.login);
    }

}
