/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import modelo.Eventos;
import util.GerenciadorConexao;

/**
 *
 * @author Aluno
 */
public class ControleEventos {

    public void adicionar(Eventos eventos) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        gerente.getTransaction().begin();
        gerente.persist(eventos);
        gerente.getTransaction().commit();
        gerente.close();

    }

    public List<Eventos> getTodosEventos() {

        EntityManager gerente = GerenciadorConexao.getGerente();

        TypedQuery<Eventos> consulta = gerente.createNamedQuery("Eventos.todos", Eventos.class);

        return consulta.getResultList();

    }

    public void remover(Eventos eventos) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        Eventos eventoExcluir = gerente.find(Eventos.class, eventos.getIdeventos());
        gerente.getTransaction().begin();
        gerente.remove(eventoExcluir);
        gerente.getTransaction().commit();
        gerente.close();
    }

    public void alterar(Eventos eventos) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        gerente.getTransaction().begin();
        gerente.merge(eventos);
        gerente.getTransaction().commit();
        gerente.close();

    }

    public void alterarqtd(Eventos eventos) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            gerente.getTransaction().begin();

            Eventos eventoPersistido = gerente.find(Eventos.class, eventos.getIdeventos());

            if (eventoPersistido != null) {
                eventoPersistido.setQtdeinscrito(eventos.getQtdeinscrito());

                eventoPersistido.setSemanas(eventoPersistido.getSemanas()); 

                gerente.merge(eventoPersistido);

                gerente.flush();
            } else {
                throw new RuntimeException("Evento não encontrado no banco.");
            }

            gerente.getTransaction().commit();
        } catch (Exception e) {
            gerente.getTransaction().rollback();
            e.printStackTrace();
            throw new RuntimeException("Erro ao atualizar o evento: " + e.getMessage());
        } finally {
            gerente.close();
        }
    }

}
