/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import modelo.Cursos;
import modelo.Semanas;
import util.GerenciadorConexao;

/**
 *
 * @author Aluno
 */
public class ControleSemanas {

    public void adicionar(Semanas semanas) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        gerente.getTransaction().begin();
        gerente.persist(semanas);
        gerente.getTransaction().commit();
        gerente.close();
    }

    public void remover(Semanas semanas) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        Semanas semanasExcluir = gerente.find(Semanas.class, semanas.getIdsemana());
        gerente.getTransaction().begin();
        gerente.remove(semanasExcluir);
        gerente.getTransaction().commit();
        gerente.close();
    }
    
    public void alterar(Semanas semanas) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        gerente.getTransaction().begin();
        gerente.merge(semanas);
        gerente.getTransaction().commit();
        gerente.close();
    }
    
    public List<Semanas> buscarSemanasAtivas() {
        EntityManager gerente = GerenciadorConexao.getGerente();
        List<Semanas> semanasAtivas = gerente.createNamedQuery("Semanas.todasAtivas", Semanas.class)
                .getResultList();
        gerente.close();
        return semanasAtivas;
    }

    public List<Semanas> buscarSemanasDesativadas() {
        EntityManager gerente = GerenciadorConexao.getGerente();
        List<Semanas> semanasDesativadas = gerente.createNamedQuery("Semanas.todasDesativadas", Semanas.class)
                .getResultList();
        gerente.close();
        return semanasDesativadas;
    }
    
    public Semanas buscarSemanaPorNome(String nomeSemana) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        TypedQuery<Semanas> consulta = gerente.createNamedQuery("Semana.buscarPorNome", Semanas.class);
        consulta.setParameter("nome", nomeSemana); 

        try {
            return consulta.getSingleResult();  
        } catch (Exception e) {
            System.out.println("Semana não encontrada para o nome " + nomeSemana);
            return null;
        } finally {
            gerente.close();
        }
    }

}
