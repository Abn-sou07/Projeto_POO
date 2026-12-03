package br.com.agencia.repository;
import br.com.agencia.model.Cliente; import jakarta.persistence.*; import java.util.*;
public class ClienteRepository {
 public void salvar(Cliente c){EntityManager em=JpaUtil.getEntityManager();EntityTransaction tx=em.getTransaction();try{tx.begin();em.persist(c);tx.commit();}catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}finally{em.close();}}
 public Optional<Cliente> buscarPorId(Long id){EntityManager em=JpaUtil.getEntityManager();try{return Optional.ofNullable(em.find(Cliente.class,id));}finally{em.close();}}
 public List<Cliente> listarTodos(){EntityManager em=JpaUtil.getEntityManager();try{return em.createQuery("SELECT c FROM Cliente c ORDER BY c.nome",Cliente.class).getResultList();}finally{em.close();}}
}
