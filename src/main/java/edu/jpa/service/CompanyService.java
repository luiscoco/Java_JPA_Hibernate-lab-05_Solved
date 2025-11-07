package edu.jpa.service;

import edu.jpa.entity.Company;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class CompanyService {
    private static EntityManagerFactory emf = null;

    static {
        // Create EntityManagerFactory once for the application
        emf = Persistence.createEntityManagerFactory("persistenceUnits.lab05");
    }

    // Finds and returns a company by id
    public Company getCompany(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Company res = em.find(Company.class, id);
            em.getTransaction().rollback();
            return res;
        } finally {
            em.close();
        }
    }

    // Saves the state of the given company
    public void saveCompany(Company company) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(company);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    // Initializes database with a single company "Microsoft"
    public void init() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            final Company company = new Company();
            company.setName("Microsoft");
            em.persist(company);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }
}
