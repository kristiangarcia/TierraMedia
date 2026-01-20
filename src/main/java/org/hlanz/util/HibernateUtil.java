package org.hlanz.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Clase de utilidad para gestionar la SessionFactory de Hibernate
 * Implementa el patrón Singleton
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    // Constructor privado para evitar instanciación
    private HibernateUtil() {
    }

    /**
     * Obtiene la SessionFactory de Hibernate
     * @return SessionFactory configurada
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                // Crear SessionFactory desde hibernate.cfg.xml
                sessionFactory = new Configuration()
                        .configure("hibernate.cfg.xml")
                        .buildSessionFactory();

                System.out.println("SessionFactory creada exitosamente");
            } catch (Exception e) {
                System.err.println("Error al crear SessionFactory: " + e.getMessage());
                e.printStackTrace();
                throw new ExceptionInInitializerError(e);
            }
        }
        return sessionFactory;
    }

    /**
     * Cierra la SessionFactory
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("SessionFactory cerrada");
        }
    }
}
