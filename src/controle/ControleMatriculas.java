package controle;

import java.util.List;
import javax.persistence.EntityManager;
import modelo.Eventos;
import modelo.Matriculas;
import modelo.Participantes;
import util.GerenciadorConexao;

public class ControleMatriculas {

    public void adicionar(Matriculas matriculas) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            matriculas.setIdmatriculas(calcularProximoIdMatricula());

            gerente.getTransaction().begin();
            gerente.persist(matriculas);

            Eventos evento = gerente.find(Eventos.class, matriculas.getEventos().getIdeventos());
            if (evento != null) {
                evento.setQtdeinscrito(evento.getQtdeinscrito() + 1);
                gerente.merge(evento);
            }

            gerente.getTransaction().commit();
        } catch (Exception e) {
            if (gerente.getTransaction().isActive()) {
                gerente.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            gerente.close();
        }
    }

    public void remover(Matriculas matriculas) {
    EntityManager gerente = GerenciadorConexao.getGerente();
    try {
        gerente.getTransaction().begin();

        Matriculas matriculasExcluir = gerente.find(Matriculas.class, matriculas.getIdmatriculas());

        if (matriculasExcluir != null) {
            Eventos evento = matriculasExcluir.getEventos();
            if (evento != null) {
                evento.setQtdeinscrito(Math.max(0, evento.getQtdeinscrito() - 1)); 
                gerente.merge(evento); 
            }

            gerente.remove(matriculasExcluir);
        } else {
            System.out.println("Matrícula não encontrada para exclusão.");
        }

        gerente.getTransaction().commit();
    } catch (Exception e) {
        e.printStackTrace();
        if (gerente.getTransaction().isActive()) {
            gerente.getTransaction().rollback();
        }
    } finally {
        gerente.close();
    }
}


    public void alterar(Matriculas matriculas) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            gerente.getTransaction().begin();
            gerente.merge(matriculas);
            gerente.getTransaction().commit();
        } catch (Exception e) {
            if (gerente.getTransaction().isActive()) {
                gerente.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            gerente.close();
        }
    }

    public List<Matriculas> getMatriculasPorEvento(Eventos evento) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            return gerente.createNamedQuery("Matriculas.porEvento", Matriculas.class)
                    .setParameter("evento", evento)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            gerente.close();
        }
    }

    public Matriculas getMatriculaPorParticipanteEvento(Participantes participante, Eventos evento) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            return gerente.createNamedQuery("Matriculas.porParticipanteEEvento", Matriculas.class)
                    .setParameter("evento", evento)
                    .setParameter("participante", participante)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            gerente.close();
        }
    }

    public int calcularProximoIdMatricula() {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            Integer maxId = gerente.createNamedQuery("Matriculas.proximoId", Integer.class)
                    .getSingleResult();

            System.out.println("Maior ID encontrado: " + maxId);

            return (maxId == null) ? 1 : (maxId + 1);
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        } finally {
            gerente.close();
        }
    }

    public boolean verificarInscricaoExistente(Eventos evento, Participantes participante) {
        List<Matriculas> matriculasDoEvento = getMatriculasPorEvento(evento);
        return matriculasDoEvento.stream()
                .anyMatch(m -> m.getParticipantes().equals(participante));
    }
}
