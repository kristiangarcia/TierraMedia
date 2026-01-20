package org.hlanz.dao;

import org.hlanz.model.Personaje;
import org.hlanz.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * Clase DAO para gestionar operaciones de la entidad Personaje
 */
public class PersonajeDAO {

    /**
     * Guarda un nuevo personaje en la base de datos
     * @param personaje Personaje a guardar
     */
    public void guardar(Personaje personaje) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(personaje);
            transaction.commit();
            System.out.println("Personaje guardado: " + personaje.getNombre());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error al guardar personaje: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Obtiene un personaje por su ID
     * @param id ID del personaje
     * @return Personaje encontrado o null
     */
    public Personaje obtenerPorId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Personaje.class, id);
        } catch (Exception e) {
            System.err.println("Error al obtener personaje por ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Obtiene todos los personajes
     * @return Lista de todos los personajes
     */
    public List<Personaje> obtenerTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Personaje p JOIN FETCH p.raza";
            Query<Personaje> query = session.createQuery(hql, Personaje.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al obtener todos los personajes: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Actualiza un personaje existente
     * @param personaje Personaje a actualizar
     */
    public void actualizar(Personaje personaje) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(personaje);
            transaction.commit();
            System.out.println("Personaje actualizado: " + personaje.getNombre());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error al actualizar personaje: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Elimina un personaje por su ID
     * @param id ID del personaje a eliminar
     */
    public void eliminar(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Personaje personaje = session.get(Personaje.class, id);
            if (personaje != null) {
                session.delete(personaje);
                System.out.println("Personaje eliminado: " + personaje.getNombre());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error al eliminar personaje: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Busca personajes por raza
     * @param razaId ID de la raza
     * @return Lista de personajes de la raza especificada
     */
    public List<Personaje> buscarPorRaza(Long razaId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Personaje p JOIN FETCH p.raza WHERE p.raza.id = :razaId";
            Query<Personaje> query = session.createQuery(hql, Personaje.class);
            query.setParameter("razaId", razaId);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al buscar personajes por raza: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Busca personajes por rango de nivel de poder
     * @param min Nivel mínimo
     * @param max Nivel máximo
     * @return Lista de personajes en el rango especificado
     */
    public List<Personaje> buscarPorRangoNivelPoder(Double min, Double max) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Personaje p JOIN FETCH p.raza WHERE p.nivelPoder BETWEEN :min AND :max";
            Query<Personaje> query = session.createQuery(hql, Personaje.class);
            query.setParameter("min", min);
            query.setParameter("max", max);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al buscar por rango de poder: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Busca personajes por arma
     * @param arma Arma a buscar
     * @return Lista de personajes con el arma especificada
     */
    public List<Personaje> buscarPorArma(String arma) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Personaje p JOIN FETCH p.raza WHERE p.armaPrincipal LIKE :arma";
            Query<Personaje> query = session.createQuery(hql, Personaje.class);
            query.setParameter("arma", "%" + arma + "%");
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al buscar por arma: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Obtiene los personajes más poderosos
     * @param limite Número máximo de personajes a devolver
     * @return Lista de personajes más poderosos
     */
    public List<Personaje> obtenerMasPoderosos(int limite) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Personaje p JOIN FETCH p.raza ORDER BY p.nivelPoder DESC";
            Query<Personaje> query = session.createQuery(hql, Personaje.class);
            query.setMaxResults(limite);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al obtener personajes más poderosos: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Busca personajes antiguos por edad mínima
     * @param años Edad mínima
     * @return Lista de personajes con edad mayor o igual a los años especificados
     */
    public List<Personaje> buscarPersonajesAntiguos(int años) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Personaje p JOIN FETCH p.raza WHERE p.edad >= :años";
            Query<Personaje> query = session.createQuery(hql, Personaje.class);
            query.setParameter("años", años);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al buscar personajes antiguos: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
