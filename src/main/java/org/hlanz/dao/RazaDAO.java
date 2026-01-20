package org.hlanz.dao;

import org.hlanz.model.Raza;
import org.hlanz.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * Clase DAO para gestionar operaciones de la entidad Raza
 */
public class RazaDAO {

    /**
     * Guarda una nueva raza en la base de datos
     * @param raza Raza a guardar
     */
    public void guardar(Raza raza) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(raza);
            transaction.commit();
            System.out.println("Raza guardada: " + raza.getNombre());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error al guardar raza: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Obtiene una raza por su ID
     * @param id ID de la raza
     * @return Raza encontrada o null
     */
    public Raza obtenerPorId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Raza.class, id);
        } catch (Exception e) {
            System.err.println("Error al obtener raza por ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Obtiene todas las razas
     * @return Lista de todas las razas
     */
    public List<Raza> obtenerTodas() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Raza";
            Query<Raza> query = session.createQuery(hql, Raza.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al obtener todas las razas: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Actualiza una raza existente
     * @param raza Raza a actualizar
     */
    public void actualizar(Raza raza) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(raza);
            transaction.commit();
            System.out.println("Raza actualizada: " + raza.getNombre());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error al actualizar raza: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Elimina una raza por su ID
     * @param id ID de la raza a eliminar
     */
    public void eliminar(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Raza raza = session.get(Raza.class, id);
            if (raza != null) {
                session.delete(raza);
                System.out.println("Raza eliminada: " + raza.getNombre());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error al eliminar raza: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Busca razas por reino de origen
     * @param reino Reino a buscar
     * @return Lista de razas del reino especificado
     */
    public List<Raza> buscarPorReino(String reino) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Raza r WHERE r.reinoOrigen = :reino";
            Query<Raza> query = session.createQuery(hql, Raza.class);
            query.setParameter("reino", reino);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al buscar razas por reino: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Obtiene una raza con sus personajes (eager loading)
     * @param id ID de la raza
     * @return Raza con personajes cargados
     */
    public Raza obtenerConPersonajes(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Raza r LEFT JOIN FETCH r.personajes WHERE r.id = :id";
            Query<Raza> query = session.createQuery(hql, Raza.class);
            query.setParameter("id", id);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error al obtener raza con personajes: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Obtiene estadísticas de personajes por raza
     * @return Mapa con nombre de raza y cantidad de personajes
     */
    public List<Object[]> obtenerEstadisticasPorRaza() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT r.nombre, COUNT(p) FROM Raza r LEFT JOIN r.personajes p GROUP BY r.nombre";
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            return query.list();
        } catch (Exception e) {
            System.err.println("Error al obtener estadísticas: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Obtiene la raza con más personajes
     * @return Nombre de la raza más numerosa
     */
    public String obtenerRazaMasNumerosa() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT r.nombre FROM Raza r LEFT JOIN r.personajes p " +
                    "GROUP BY r.nombre ORDER BY COUNT(p) DESC";
            Query<String> query = session.createQuery(hql, String.class);
            query.setMaxResults(1);
            return query.uniqueResult();
        } catch (Exception e) {
            System.err.println("Error al obtener raza más numerosa: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
