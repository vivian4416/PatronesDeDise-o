/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package co.edu.unicauca.DesingPatterns;

import co.edu.unicauca.DesingPatterns.domain.adapter.AdaptadorServicioExterno;
import co.edu.unicauca.DesingPatterns.domain.adapter.Company;
import co.edu.unicauca.DesingPatterns.domain.adapter.CompanyDataProvider;
import co.edu.unicauca.DesingPatterns.domain.decorator.PriorityProject;
import co.edu.unicauca.DesingPatterns.domain.decorator.Project;
import co.edu.unicauca.DesingPatterns.domain.state.ProjectDegree;
import co.edu.unicauca.DesingPatterns.domain.state.ProjectStateContext;
import co.edu.unicauca.DesingPatterns.domain.facade.FacadeGestionAcademica;
/**
 *
 * @author crist
 */
public class Main {

    public static void main(String[] args) {
        //1. STATE
        probarState();
        //DECORATOR
        probarDecorator();
        //4 ADAPTER  
        probarAdapter();
        
        // Prueba del patrón Facade
        FacadeGestionAcademica fachada = new FacadeGestionAcademica();
        fachada.gestionarProyectoCompleto();
    }

    public static void probarAdapter() {
        System.out.println("\n4. ADAPTER \n");
        System.out.println("_Empresa obtenida con adaptador:");
        CompanyDataProvider adapter = new AdaptadorServicioExterno();
        Company empresa = adapter.getCompany();
        System.out.println("Empresa obtenida: " + empresa.getNombre());
        Company empresaDirecta = new Company();
        System.out.println("_Empresa creada directamente (sin adaptador):");
        empresaDirecta.setNombre("Universidad del cauca");
        System.out.println(empresaDirecta.getNombre());
        System.out.println("\n-------------------------------");
    }

    public static void probarDecorator() {
        System.out.println("\n3. DECORATOR \n");
        // Proyecto normal
        Project project1 = new Project("Sistema de Ventas", "Implementacion del backend");
        // Proyecto decorado como de alta prioridad
        Project project2 = new PriorityProject(project1);

        System.out.println("Normal: " + project1.getDescription());
        System.out.println("Alta Prioridad: " + project2.getDescription());
    }

    public static void probarState() {
        System.out.println("\n=== PATRON STATE - 18 ESTADOS ===");

        // Crear un proyecto de grado
        ProjectDegree proyecto = new ProjectDegree("Sistema IoT para Agricultura", "Investigacion");
        ProjectStateContext contexto = new ProjectStateContext(proyecto);

        System.out.println("Estado inicial:");
        contexto.mostrar();

        // Simular el flujo completo del proyecto
        System.out.println("\nAvanzando en el flujo del proyecto:");

        // 1. Inicio -> Formato A Diligenciado
        contexto.avanzar();
        contexto.mostrar();

        // 2. Formato A -> Presentado al Coordinador
        contexto.avanzar();
        contexto.mostrar();

        // 3. Coordinador -> En Evaluacion Comite
        contexto.avanzar();
        contexto.mostrar();

        // 4. Evaluacion Comite (puede ir a Aceptado o Correcciones)
        contexto.avanzar();
        contexto.mostrar();

        // Si quedo en CorreccionesComite, probar el rechazo
        if (contexto.getEstadoActual().nombre().equals("CorreccionesComite")) {
            System.out.println("\nProyecto requiere correcciones:");
            contexto.rechazar("Falta marco teorico");
            contexto.mostrar();
            System.out.println("Intentos de correccion: " + contexto.getIntentosCorreccion());

            // Avanzar desde correcciones
            contexto.avanzar();
            contexto.mostrar();
        }

        // Continuar con el flujo normal si fue aceptado
        if (contexto.getEstadoActual().nombre().equals("AceptadoPorComite")) {
            // 5. Aceptado -> Escribiendo Anteproyecto
            contexto.avanzar();
            contexto.mostrar();

            // 6. Anteproyecto -> Presentado Jefatura
            contexto.avanzar();
            contexto.mostrar();

            // 7. Jefatura -> En Desarrollo
            contexto.avanzar();
            contexto.mostrar();

            // 8. Desarrollo -> Finalizado
            contexto.avanzar();
            contexto.mostrar();

            // 9. Finalizado -> Presentado Decanatura
            contexto.avanzar();
            contexto.mostrar();

            // 10. Decanatura -> Fecha Sustentacion Fijada
            contexto.avanzar();
            contexto.mostrar();

            // 11. Fecha Fijada -> Sustentacion Publica
            contexto.avanzar();
            contexto.mostrar();

            // 12. Sustentacion Publica (puede aprobar o rechazar)
            contexto.avanzar();
            contexto.mostrar();

            // Manejar ambos casos de sustentacion
            String estadoSustentacion = contexto.getEstadoActual().nombre();
            if (estadoSustentacion.equals("SustentacionAprobada")) {
                // 13. Sustentacion Aprobada -> Resolucion Aprobada
                contexto.avanzar();
                contexto.mostrar();

                // 14. Resolucion -> Paz y Salvo
                contexto.avanzar();
                contexto.mostrar();

                System.out.println("\nPROYECTO COMPLETADO EXITOSAMENTE!");
            } else if (estadoSustentacion.equals("SustentacionRechazada")) {
                System.out.println("\nSustentacion rechazada - Proyecto no aprobado");
                contexto.mostrar();

                // Intentar avanzar desde estado rechazado
                contexto.avanzar(); // Deberia mostrar mensaje de fin del flujo
            }
        }

        // Probar caso de rechazo definitivo por correcciones
        System.out.println("\n--- Probando caso de rechazo definitivo por 3 correcciones ---");
        ProjectDegree proyecto2 = new ProjectDegree("App Movil Fallida", "Desarrollo");
        ProjectStateContext contexto2 = new ProjectStateContext(proyecto2);

        // Avanzar rapidamente hasta evaluacion de comite
        contexto2.avanzar(); // Inicio -> FormatoA
        contexto2.avanzar(); // FormatoA -> Coordinador
        contexto2.avanzar(); // Coordinador -> EvaluacionComite
        contexto2.mostrar();

        // Forzar que vaya a correcciones
        System.out.println("\nForzando estado de correcciones:");
        contexto2.avanzar(); // EvaluacionComite -> CorreccionesComite (30% probabilidad)

        if (contexto2.getEstadoActual().nombre().equals("CorreccionesComite")) {
            contexto2.mostrar();

            // Simular 3 rechazos consecutivos
            System.out.println("\nSimulando 3 correcciones fallidas:");
            for (int i = 1; i <= 3; i++) {
                contexto2.rechazar("Correccion " + i + " insuficiente");
                contexto2.mostrar();
                System.out.println("Intentos: " + contexto2.getIntentosCorreccion());
            }
        }

        // Probar rechazo directo en evaluacion de comite
        System.out.println("\n--- Probando rechazo directo en evaluacion de comite ---");
        ProjectDegree proyecto3 = new ProjectDegree("Proyecto Rechazado", "Experimental");
        ProjectStateContext contexto3 = new ProjectStateContext(proyecto3);

        contexto3.avanzar(); // Inicio -> FormatoA
        contexto3.avanzar(); // FormatoA -> Coordinador  
        contexto3.avanzar(); // Coordinador -> EvaluacionComite
        contexto3.mostrar();

        // Rechazar directamente
        contexto3.rechazar("No cumple con los lineamientos academicos");
        contexto3.mostrar();

        System.out.println("\nRESUMEN DE ESTADOS PROBADOS:");
        System.out.println("- Flujo exitoso completo");
        System.out.println("- Sustentacion aprobada/rechazada");
        System.out.println("- Correcciones multiples");
        System.out.println("- Rechazo definitivo por correcciones");
        System.out.println("- Rechazo directo en comite");
    }
}
