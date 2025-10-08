package co.edu.unicauca.DesingPatterns.domain.state;

import lombok.Getter;

@Getter
public class ProjectStateContext {
    private final ProjectDegree proyecto;
    private ProjectDegreeState estadoActual;
    private int intentosCorreccion = 0;

    public ProjectStateContext(ProjectDegree p) {
        this.proyecto = p;
        this.estadoActual = new InitialState();
        sincronizarEstado();
    }

    public void avanzar() {
        getEstadoActual().avanzar(this);
        sincronizarEstado();
    }

    public void rechazar(String obs) {
        getEstadoActual().rechazar(this, obs);
        sincronizarEstado();
    }

    // Metodo clave para que los State cambien el estado
    public void setEstadoActual(ProjectDegreeState nuevoEstado) {
        this.estadoActual = nuevoEstado;
        sincronizarEstado();
    }

    private void sincronizarEstado() {
        getProyecto().setEstadoActual(getEstadoActual().nombre());
    }

    public void mostrar() {
        System.out.println("[" + getProyecto().getTitulo() + "] Estado -> " + getEstadoActual().nombre());
    }

    /**
     * @return the proyecto
     */
    public ProjectDegree getProyecto() {
        return proyecto;
    }

    /**
     * @return the estadoActual
     */
    public ProjectDegreeState getEstadoActual() {
        return estadoActual;
    }

    /**
     * @return the intentosCorreccion
     */
    public int getIntentosCorreccion() {
        return intentosCorreccion;
    }

    /**
     * @param intentosCorreccion the intentosCorreccion to set
     */
    public void setIntentosCorreccion(int intentosCorreccion) {
        this.intentosCorreccion = intentosCorreccion;
    }
    
}