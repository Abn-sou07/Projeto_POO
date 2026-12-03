package br.com.agencia.repository;
import br.com.agencia.model.Reserva; import jakarta.persistence.*; import java.util.*;
public class ReservaRepository {
 public void salvar(Reserva r){EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();try{tx.begin();em.persist(r);tx.commit();}catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}}
 public List<Reserva> listarTodas(){EntityManager em=JpaUtil.getEntityManager();try{return em.createQuery("SELECT r FROM Reserva r JOIN FETCH r.cliente JOIN FETCH r.pacote ORDER BY r.codigoReserva",Reserva.class).getResultList();}finally{em.close();}}
}
