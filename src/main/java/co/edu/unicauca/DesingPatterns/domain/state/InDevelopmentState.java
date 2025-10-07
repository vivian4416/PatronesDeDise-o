package co.edu.unicauca.DesingPatterns.domain.state;

public class InDevelopmentState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        ctx.setEstadoActual(new CompletedState());
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Se requiere ajuste en desarrollo.");
    }

    @Override
    public String nombre() { return "EnDesarrollo"; }
}