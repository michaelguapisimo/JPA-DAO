package services.dao;

import jakarta.persistence.EntityManager;
import services.interfaces.ICRUD;
import util.JPAConexion;

public class MyDao implements ICRUD {

    @Override
    public<T> List<T>

    @Override
    public <T> void insert (T entity) {
        EntityManager em = JPAConexion.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        }catch(Exception e) {
            ex.printStackTrace();
            em.getTransaction().rollback();
        }
        finally{em.close();}
    }
}

