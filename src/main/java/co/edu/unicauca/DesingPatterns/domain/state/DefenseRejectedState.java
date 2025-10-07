package co.edu.unicauca.DesingPatterns.domain.state;

public class DefenseRejectedState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        System.out.println("Fin del flujo: sustentacion rechazada.");
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Ya fue rechazada.");
    }

    @Override
    public String nombre() { return "SustentacionRechazada"; }
}