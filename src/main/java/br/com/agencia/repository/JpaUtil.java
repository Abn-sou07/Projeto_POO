package br.com.agencia.repository;
import jakarta.persistence.*;
public final class JpaUtil { private static final EntityManagerFactory FACTORY=Persistence.createEntityManagerFactory("agencia-turismo"); private JpaUtil(){} public static EntityManager getEntityManager(){return FACTORY.createEntityManager();} public static void fechar(){if(FACTORY.isOpen())FACTORY.close();} }
