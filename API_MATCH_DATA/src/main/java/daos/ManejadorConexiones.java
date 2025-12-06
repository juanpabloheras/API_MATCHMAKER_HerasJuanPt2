/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 *
 * @author Juan Pablo Heras
 */


public class ManejadorConexiones {
    public static EntityManager getEntityManager(){
         EntityManagerFactory emFactory = Persistence.createEntityManagerFactory("com_API_MATCH_DATA_jar_1.0-SNAPSHOTPU");
         EntityManager entityManager = emFactory.createEntityManager();
         return entityManager;
         
         
    }
    public static void main(String[] args) {
        System.out.println("Iniciando JPA...");

        EntityManager em = ManejadorConexiones.getEntityManager();

        em.getTransaction().begin();
        em.getTransaction().commit();

        em.close();

        System.out.println("Base construida correctamente.");
    }
}
