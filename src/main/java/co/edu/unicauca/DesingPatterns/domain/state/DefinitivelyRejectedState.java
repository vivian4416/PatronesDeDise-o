package co.edu.unicauca.DesingPatterns.domain.state;

public class DefinitivelyRejectedState implements ProjectDegreeState {
    @Override
    public void avanzar(ProjectStateContext ctx) {
        System.out.println("Proyecto rechazado definitivamente – fin.");
    }

    @Override
    public void rechazar(ProjectStateContext ctx, String obs) {
        System.out.println("Imposible, ya esta rechazado.");
    }

    @Override
    public String nombre() { return "RechazadoDefinitivo"; }
}