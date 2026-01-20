package org.hlanz;

import org.hlanz.dao.PersonajeDAO;
import org.hlanz.dao.RazaDAO;
import org.hlanz.model.Personaje;
import org.hlanz.model.Raza;
import org.hlanz.util.HibernateUtil;

import java.time.LocalDate;
import java.util.List;

/**
 * Clase principal para demostrar el sistema de gestión de la Tierra Media
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Inicializar Hibernate
            System.out.println("=== SISTEMA DE GESTIÓN DE LA TIERRA MEDIA ===\n");

            // Crear instancias de los DAOs
            RazaDAO razaDAO = new RazaDAO();
            PersonajeDAO personajeDAO = new PersonajeDAO();

            // PASO 1: Crear y guardar razas
            System.out.println("\n=== CREANDO RAZAS ===");

            Raza hobbit = new Raza("Hobbit", "Resistencia al anillo", "La Comarca", 100);
            Raza elfo = new Raza("Elfo", "Inmortalidad", "Rivendel", 999999);
            Raza humano = new Raza("Humano", "Versatilidad", "Gondor", 80);
            Raza enano = new Raza("Enano", "Forja maestra", "Moria", 250);
            Raza mago = new Raza("Mago", "Magia antigua", "Valinor", 999999);

            razaDAO.guardar(hobbit);
            razaDAO.guardar(elfo);
            razaDAO.guardar(humano);
            razaDAO.guardar(enano);
            razaDAO.guardar(mago);

            // PASO 2: Crear y guardar personajes
            System.out.println("\n=== CREANDO PERSONAJES ===");

            // Hobbits
            Personaje frodo = new Personaje("Frodo Bolsón", 50, "Dardo", 65.5, LocalDate.of(2968, 9, 22));
            frodo.setRaza(hobbit);
            personajeDAO.guardar(frodo);

            Personaje sam = new Personaje("Samsagaz Gamyi", 38, "Espada corta", 55.0, LocalDate.of(2980, 4, 6));
            sam.setRaza(hobbit);
            personajeDAO.guardar(sam);

            // Elfos
            Personaje legolas = new Personaje("Legolas", 2931, "Arco élfico", 88.0, LocalDate.of(87, 1, 1));
            legolas.setRaza(elfo);
            personajeDAO.guardar(legolas);

            Personaje galadriel = new Personaje("Galadriel", 7000, "Nenya", 98.5, LocalDate.of(-5000, 1, 1));
            galadriel.setRaza(elfo);
            personajeDAO.guardar(galadriel);

            // Humanos
            Personaje aragorn = new Personaje("Aragorn", 87, "Andúril", 92.0, LocalDate.of(2931, 3, 1));
            aragorn.setRaza(humano);
            personajeDAO.guardar(aragorn);

            Personaje boromir = new Personaje("Boromir", 41, "Espada y escudo", 78.0, LocalDate.of(2978, 1, 1));
            boromir.setRaza(humano);
            personajeDAO.guardar(boromir);

            // Enanos
            Personaje gimli = new Personaje("Gimli", 139, "Hacha de guerra", 82.0, LocalDate.of(2879, 1, 1));
            gimli.setRaza(enano);
            personajeDAO.guardar(gimli);

            // Magos
            Personaje gandalf = new Personaje("Gandalf", 2019, "Glamdring", 99.5, LocalDate.of(1000, 1, 1));
            gandalf.setRaza(mago);
            personajeDAO.guardar(gandalf);

            Personaje saruman = new Personaje("Saruman", 2000, "Bastón de poder", 95.0, LocalDate.of(1000, 1, 1));
            saruman.setRaza(mago);
            personajeDAO.guardar(saruman);

            // PASO 3: Listar todos los personajes
            System.out.println("\n=== LISTADO DE TODOS LOS PERSONAJES ===");
            List<Personaje> todosPersonajes = personajeDAO.obtenerTodos();
            if (todosPersonajes != null) {
                todosPersonajes.forEach(System.out::println);
            }

            // PASO 4: Buscar personajes por raza (Hobbits)
            System.out.println("\n=== PERSONAJES DE LA RAZA HOBBIT ===");
            List<Personaje> hobbits = personajeDAO.buscarPorRaza(hobbit.getId());
            if (hobbits != null) {
                hobbits.forEach(System.out::println);
            }

            // PASO 5: Buscar personajes por rango de poder (80-95)
            System.out.println("\n=== PERSONAJES CON NIVEL DE PODER ENTRE 80 Y 95 ===");
            List<Personaje> poderososMedios = personajeDAO.buscarPorRangoNivelPoder(80.0, 95.0);
            if (poderososMedios != null) {
                poderososMedios.forEach(System.out::println);
            }

            // PASO 6: Buscar personajes por arma
            System.out.println("\n=== PERSONAJES CON ESPADA ===");
            List<Personaje> conEspada = personajeDAO.buscarPorArma("Espada");
            if (conEspada != null) {
                conEspada.forEach(System.out::println);
            }

            // PASO 7: Actualizar nivel de poder de un personaje
            System.out.println("\n=== ACTUALIZANDO NIVEL DE PODER DE FRODO ===");
            frodo.setNivelPoder(70.0);
            personajeDAO.actualizar(frodo);

            // PASO 8: Obtener los 5 personajes más poderosos
            System.out.println("\n=== TOP 5 PERSONAJES MÁS PODEROSOS ===");
            List<Personaje> masPoderosos = personajeDAO.obtenerMasPoderosos(5);
            if (masPoderosos != null) {
                for (int i = 0; i < masPoderosos.size(); i++) {
                    System.out.println((i + 1) + ". " + masPoderosos.get(i));
                }
            }

            // PASO 9: Buscar personajes antiguos (más de 1000 años)
            System.out.println("\n=== PERSONAJES ANTIGUOS (MÁS DE 1000 AÑOS) ===");
            List<Personaje> antiguos = personajeDAO.buscarPersonajesAntiguos(1000);
            if (antiguos != null) {
                antiguos.forEach(System.out::println);
            }

            // PASO 10: Obtener estadísticas por raza
            System.out.println("\n=== ESTADÍSTICAS DE PERSONAJES POR RAZA ===");
            List<Object[]> estadisticas = razaDAO.obtenerEstadisticasPorRaza();
            if (estadisticas != null) {
                for (Object[] stat : estadisticas) {
                    System.out.println("Raza: " + stat[0] + " - Cantidad de personajes: " + stat[1]);
                }
            }

            // PASO 11: Obtener raza más numerosa
            System.out.println("\n=== RAZA MÁS NUMEROSA ===");
            String razaMasNumerosa = razaDAO.obtenerRazaMasNumerosa();
            System.out.println("La raza más numerosa es: " + razaMasNumerosa);

            // PASO 12: Eliminar un personaje (Saruman, como ejemplo)
            System.out.println("\n=== ELIMINANDO PERSONAJE (SARUMAN) ===");
            personajeDAO.eliminar(saruman.getId());

            // PASO 13: Verificar eliminación
            System.out.println("\n=== VERIFICANDO ELIMINACIÓN - LISTADO ACTUALIZADO ===");
            List<Personaje> personajesActualizados = personajeDAO.obtenerTodos();
            if (personajesActualizados != null) {
                personajesActualizados.forEach(System.out::println);
            }

            // PASO 14: Buscar razas por reino
            System.out.println("\n=== RAZAS DEL REINO DE RIVENDEL ===");
            List<Raza> razasRivendel = razaDAO.buscarPorReino("Rivendel");
            if (razasRivendel != null) {
                razasRivendel.forEach(System.out::println);
            }

            // PASO 15: Obtener raza con sus personajes
            System.out.println("\n=== RAZA HOBBIT CON TODOS SUS PERSONAJES ===");
            Raza hobbitConPersonajes = razaDAO.obtenerConPersonajes(hobbit.getId());
            if (hobbitConPersonajes != null) {
                System.out.println(hobbitConPersonajes);
                System.out.println("Personajes de esta raza:");
                hobbitConPersonajes.getPersonajes().forEach(p ->
                    System.out.println("  - " + p.getNombre())
                );
            }

            System.out.println("\n=== DEMOSTRACIÓN COMPLETADA EXITOSAMENTE ===");

        } catch (Exception e) {
            System.err.println("Error en la aplicación: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Cerrar SessionFactory
            HibernateUtil.shutdown();
        }
    }
}
