package br.com.agencia.repository;
import br.com.agencia.model.Destino; import jakarta.persistence.*; import java.util.*;
public class DestinoRepository {
 public void salvar(Destino d){EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();try{tx.begin();em.persist(d);tx.commit();}catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}}
 public List<Destino> listarTodos(){EntityManager em=JpaUtil.getEntityManager();try{return em.createQuery("SELECT d FROM Destino d ORDER BY d.nome",Destino.class).getResultList();}finally{em.close();}}
}
