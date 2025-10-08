/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unicauca.DesingPatterns.domain.facade;

/**
 *
 * @author vivia
 */
public class FacadeGestionAcademica {
     private final ServicioGestionProyectos servicioProyectos;
    private final ServicioNotificaciones servicioNotificaciones;
    private final ServicioReportes servicioReportes;

    public FacadeGestionAcademica() {
        servicioProyectos = new ServicioGestionProyectos();
        servicioNotificaciones = new ServicioNotificaciones();
        servicioReportes = new ServicioReportes();
    }

    public void gestionarProyectoCompleto() {
        System.out.println("=== Facade funcionando ===");
        System.out.println("=== Iniciando gestion completa del proyecto ===");
       
        servicioProyectos.crearProyecto();
        servicioNotificaciones.enviarNotificacion();
        servicioReportes.generarReporte();
        System.out.println("=== Proceso finalizado ===");
    }
}
