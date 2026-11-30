/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import modelo.Admins;
import modelo.Participantes;
import util.GerenciadorConexao;

/**
 *
 * @author Aluno
 */
public class ControleParticipantes {

    public void adicionar(Participantes participantes) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        gerente.getTransaction().begin();
        gerente.persist(participantes);
        gerente.getTransaction().commit();
        gerente.close();

    }

    public List<Participantes> getTodosParticipantes() {

        EntityManager gerente = GerenciadorConexao.getGerente();

        TypedQuery<Participantes> consulta = gerente.createNamedQuery("Participantes.todos", Participantes.class);

        return consulta.getResultList();

    }

    public boolean verificarLogin(String usuario, String senha) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            TypedQuery<Participantes> query = gerente.createNamedQuery("ParticipantesLogin", Participantes.class);
            query.setParameter("usuario", usuario);
            query.setParameter("senha", senha);
            return !query.getResultList().isEmpty();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            gerente.close();
        }
    }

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

    public void remover(Participantes participantes) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        Participantes participantesExcluir = gerente.find(Participantes.class, participantes.getProntuario());
        gerente.getTransaction().begin();
        gerente.remove(participantesExcluir);
        gerente.getTransaction().commit();
        gerente.close();
    }

    public void alterar(Participantes participantes) {
        // crio um gerente de entidades para fazer a alteração no
        // banco de dados
        EntityManager gerente = GerenciadorConexao.getGerente();

        // inicio uma transação com o banco de dados
        gerente.getTransaction().begin();

        // alterar a categoria no banco de dados
        gerente.merge(participantes);

        // finalizar a transação
        gerente.getTransaction().commit();

        // finalizo a conexao
        gerente.close();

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

    public Participantes getParticipantePorUsuario(String usuario) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            TypedQuery<Participantes> query = gerente.createNamedQuery("Participantes.findByUsuario", Participantes.class);
            query.setParameter("usuario", usuario);  // Definindo o parâmetro
            List<Participantes> participantes = query.getResultList();
            return participantes.isEmpty() ? null : participantes.get(0);  // Retorna o primeiro participante ou null
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            gerente.close();
        }
    }

}
