package Repository;

import entity.manufacturer;
import jakarta.persistence.EntityManager;
import untils.EntityManagerUtils;

import java.util.List;

public class ManufacturerRepository {
    public List<manufacturer> getManufacturers() {
        try (EntityManager em = EntityManagerUtils.getEntityManager()) {
            return em.createQuery("SELECT m FROM manufacturer m", manufacturer.class).getResultList();
        }

    }

    public manufacturer getFindById(Long manafacturerId) {
        try (EntityManager em = EntityManagerUtils.getEntityManager()) {
            return em.find(manufacturer.class,manafacturerId);
        }
    }
}
