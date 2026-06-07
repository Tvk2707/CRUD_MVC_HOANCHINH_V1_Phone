package Repository;

import entity.phone;
import jakarta.persistence.EntityManager;
import untils.EntityManagerUtils;

import java.util.List;

public class PhoneRepository {
    public List<phone> getPhone() {
        try (EntityManager em = EntityManagerUtils.getEntityManager()) {
            return em.createQuery("SELECT P FROM phone P", phone.class).getResultList();
        }
    }

    public void InsertPhone(phone phones) {
        try (EntityManager em = EntityManagerUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(phones);
            em.getTransaction().commit();
        }
    }

    public phone getFindById(Long id) {
        try (EntityManager em = EntityManagerUtils.getEntityManager()) {
            return em.find(phone.class, id);

        }
    }

    public void updatePhone(phone phones) {
        try (EntityManager em = EntityManagerUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.merge(phones);
            em.getTransaction().commit();
        }
    }

    public void deletePhone(Long id) {
        try (EntityManager em = EntityManagerUtils.getEntityManager()) {
            em.getTransaction().begin();
            phone phones = em.find(phone.class,id);
            if(phones !=null) {
                em.remove(phones);
            }
            em.getTransaction().commit();
        }
    }
}
