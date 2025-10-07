package co.edu.unicauca.DesingPatterns.domain.state;

public interface ProjectDegreeState {
    void avanzar(ProjectStateContext ctx);
    void rechazar(ProjectStateContext ctx, String observacion);
    String nombre();
}