/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import modelo.Admins;
import util.GerenciadorConexao;

/**
 *
 * @author Aluno
 */
public class ControleAdmins {


    public boolean verificarLoginAdmin(String usuario, String senha) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            TypedQuery<Admins> query = gerente.createNamedQuery("AdminLogin", Admins.class);
            query.setParameter("login", usuario);
            query.setParameter("senha", senha);
            return !query.getResultList().isEmpty();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            gerente.close();
        }
    }

    public void alterar(Admins admins) {
        // crio um gerente de entidades para fazer a alteração no
        // banco de dados
        EntityManager gerente = GerenciadorConexao.getGerente();

        // inicio uma transação com o banco de dados
        gerente.getTransaction().begin();

        // alterar a categoria no banco de dados
        gerente.merge(admins);

        // finalizar a transação
        gerente.getTransaction().commit();

        // finalizo a conexao
        gerente.close();

    }

    public Admins getAdminsPorUsuario(String usuario) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            TypedQuery<Admins> query = gerente.createNamedQuery("Admins.findByUsuario", Admins.class);
            query.setParameter("usuario", usuario); 
            List<Admins> admins = query.getResultList();
            return admins.isEmpty() ? null : admins.get(0);  
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            gerente.close();
        }
    }

}
