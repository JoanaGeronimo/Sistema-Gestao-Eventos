package controle;

import java.math.BigDecimal;
import javax.persistence.EntityManager;
import modelo.Presencas;
import util.GerenciadorConexao;
import java.util.List;
import java.util.Collections;

public class ControlePresenca {

    public void adicionar(Presencas presenca) {
        if (presenca == null) {
            throw new IllegalArgumentException("Presença não pode ser nula");
        }

        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            presenca.setIdpresenca(calcularProximoIdPresenca());
            gerente.getTransaction().begin();
            gerente.persist(presenca);
            gerente.getTransaction().commit();
        } catch (Exception e) {
            if (gerente.getTransaction().isActive()) {
                gerente.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao adicionar presença", e);
        } finally {
            gerente.close();
        }
    }

    public void remover(Presencas presenca) {
        if (presenca == null) {
            throw new IllegalArgumentException("Presença não pode ser nula");
        }

        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            Presencas presencaExcluir = gerente.find(Presencas.class, presenca.getMatriculas().getIdmatriculas());
            if (presencaExcluir != null) {
                gerente.getTransaction().begin();
                gerente.remove(presencaExcluir);
                gerente.getTransaction().commit();
            }
        } catch (Exception e) {
            if (gerente.getTransaction().isActive()) {
                gerente.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao remover presença", e);
        } finally {
            gerente.close();
        }
    }

    public void alterar(Presencas presenca) {
        if (presenca == null) {
            throw new IllegalArgumentException("Presença não pode ser nula");
        }

        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            gerente.getTransaction().begin();
            gerente.merge(presenca);
            gerente.getTransaction().commit();
        } catch (Exception e) {
            if (gerente.getTransaction().isActive()) {
                gerente.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao alterar presença", e);
        } finally {
            gerente.close();
        }
    }

    public int calcularProximoIdPresenca() {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            Integer maxId = (Integer) gerente.createQuery("SELECT MAX(p.idpresenca) FROM Presencas p")
                    .getSingleResult();
            return (maxId == null) ? 1 : (maxId + 1);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao calcular próximo ID de presença", e);
        } finally {
            gerente.close();
        }
    }

    public int somarHorasPorMatricula(int matriculaId) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            System.out.println("Somando horas para matrícula com id: " + matriculaId);

            List<BigDecimal> result = gerente.createNamedQuery("Presencas.somarHorasPorMatricula", BigDecimal.class)
                    .setParameter("matriculaId", matriculaId)
                    .getResultList();

            if (result.isEmpty()) {
                System.out.println("Nenhuma presença encontrada para esta matrícula.");
                return 0; 
            }

            return result.get(0).intValue();
        } catch (Exception e) {
            System.err.println("Erro ao somar horas por matrícula: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao somar horas por matrícula", e);
        } finally {
            gerente.close();
        }
    }

    public List<Presencas> buscarPorMatricula(int matriculaId) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            return gerente.createNamedQuery("Presencas.buscarPresencaPorMatricula", Presencas.class)
                    .setParameter("matriculaId", matriculaId)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar presenças por matrícula", e);
        } finally {
            gerente.close();
        }
    }

    public List<Presencas> getPresencasComHoras(String prontuario) {
        EntityManager gerente = GerenciadorConexao.getGerente();
        try {
            return gerente.createNamedQuery("Presencas.buscarPorProntuario", Presencas.class)
                    .setParameter("prontuario", prontuario)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar presenças com horas para o participante.", e);
        } finally {
            gerente.close();
        }
    }

}
