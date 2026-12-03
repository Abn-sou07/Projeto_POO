package br.com.agencia.repository;
import br.com.agencia.model.PacoteTuristico; import jakarta.persistence.*; import java.util.*;
public class PacoteTuristicoRepository {
 public void salvar(PacoteTuristico p){EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();try{tx.begin();em.persist(p);tx.commit();}catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}}
 public List<PacoteTuristico> listarTodos(){EntityManager em=JpaUtil.getEntityManager();try{return em.createQuery("SELECT DISTINCT p FROM PacoteTuristico p JOIN FETCH p.destino",PacoteTuristico.class).getResultList();}finally{em.close();}}
}
