/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import modelo.Cursos;
import util.GerenciadorConexao;

/**
 *
 * @author Aluno
 */
public class ControleCursos {
    
    public void adicionar(Cursos cursos) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        gerente.getTransaction().begin();
        gerente.persist(cursos);
        gerente.getTransaction().commit();
        gerente.close();

    }
    public List<Cursos> getTodosCursos() {

        EntityManager gerente = GerenciadorConexao.getGerente();

        TypedQuery<Cursos> consulta = gerente.createNamedQuery("Cursos.todos", Cursos.class);

        return consulta.getResultList();

    }
    
    public void remover(Cursos cursos) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        Cursos cursoExcluir = gerente.find(Cursos.class, cursos.getIdcursos());
        gerente.getTransaction().begin();
        gerente.remove(cursoExcluir);
        gerente.getTransaction().commit();
        gerente.close();
    }
    
    public void alterar(Cursos cursos) {
        // crio um gerente de entidades para fazer a alteração no
        // banco de dados
        EntityManager gerente = GerenciadorConexao.getGerente();

        // inicio uma transação com o banco de dados
        gerente.getTransaction().begin();

        // alterar a categoria no banco de dados
        gerente.merge(cursos);

        // finalizar a transação
        gerente.getTransaction().commit();

        // finalizo a conexao
        gerente.close();

    }
}
