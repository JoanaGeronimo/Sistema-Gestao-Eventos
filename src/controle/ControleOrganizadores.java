/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import modelo.Cursos;
import modelo.Organizadores;
import modelo.OrganizadoresID;
import util.GerenciadorConexao;

/**
 *
 * @author Aluno
 */
public class ControleOrganizadores {

    public void adicionar(Organizadores organizadores) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        gerente.getTransaction().begin();
        gerente.persist(organizadores);
        gerente.getTransaction().commit();
        gerente.close();

    }

    public List<Organizadores> getTodosOrganizadores() {

        EntityManager gerente = GerenciadorConexao.getGerente();

        TypedQuery<Organizadores> consulta = gerente.createNamedQuery("Organizadores.todos", Organizadores.class);

        return consulta.getResultList();

    }

    public void remover(Organizadores organizadores) {
        EntityManager gerente = GerenciadorConexao.getGerente();

        OrganizadoresID organizadoresID = new OrganizadoresID();
        organizadoresID.setSemana(organizadores.getSemana().getIdsemana());
        organizadoresID.setIdorganizador(organizadores.getIdorganizador());

        Organizadores organizadoresExcluir = gerente.find(Organizadores.class, organizadoresID);

        if (organizadoresExcluir != null) {
            gerente.getTransaction().begin();
            gerente.remove(organizadoresExcluir);
            gerente.getTransaction().commit();
        } else {
            System.out.println("Organizador não encontrado para exclusão.");
        }

        gerente.close();
    }

    public void alterar(Organizadores organizadores) {
        // crio um gerente de entidades para fazer a alteração no
        // banco de dados
        EntityManager gerente = GerenciadorConexao.getGerente();

        // inicio uma transação com o banco de dados
        gerente.getTransaction().begin();

        // alterar a categoria no banco de dados
        gerente.merge(organizadores);

        // finalizar a transação
        gerente.getTransaction().commit();

        // finalizo a conexao
        gerente.close();

    }

    public Organizadores buscarPorIdSemana(int idsemana) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        TypedQuery<Organizadores> consulta = gerente.createNamedQuery("Organizadores.buscarPorIdSemana", Organizadores.class);
        consulta.setParameter("idsemana", idsemana);
        List<Organizadores> organizadoresList = consulta.getResultList();
        if (organizadoresList.isEmpty()) {
            System.out.println("Nenhum organizador encontrado para a semana com id: " + idsemana);
            return null;
        }
        return organizadoresList.get(0);
    }

}
