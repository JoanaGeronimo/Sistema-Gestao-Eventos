/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import modelo.Participantes;
import modelo.Responsaveis;
import util.GerenciadorConexao;

public class ControleResponsaveis {

    public void adicionar(Responsaveis responsaveis) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        gerente.getTransaction().begin();
        gerente.persist(responsaveis);
        gerente.getTransaction().commit();
        gerente.close();

    }

    public void remover(Responsaveis responsaveis) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        Responsaveis orcamentoExcluir = gerente.find(Responsaveis.class, responsaveis.getIdresponsaveis());
        gerente.getTransaction().begin();
        gerente.remove(orcamentoExcluir);
        gerente.getTransaction().commit();
        gerente.close();
    }

    public void alterar(Responsaveis responsaveis) {
        // crio um gerente de entidades para fazer a alteração no
        // banco de dados
        EntityManager gerente = GerenciadorConexao.getGerente();

        // inicio uma transação com o banco de dados
        gerente.getTransaction().begin();

        // alterar a categoria no banco de dados
        gerente.merge(responsaveis);

        // finalizar a transação
        gerente.getTransaction().commit();

        // finalizo a conexao
        gerente.close();

    }

    public List<Responsaveis> getResponsaveisPorParticipante(Participantes participantes) {
        EntityManager gerente = GerenciadorConexao.getGerente();

        try {
            String jpql = "SELECT r FROM Responsaveis r WHERE r.participantes = :participantes";
            TypedQuery<Responsaveis> query = gerente.createQuery(jpql, Responsaveis.class);
            query.setParameter("participantes", participantes);

            return query.getResultList();
        } finally {
            gerente.close();
        }
    }

}
