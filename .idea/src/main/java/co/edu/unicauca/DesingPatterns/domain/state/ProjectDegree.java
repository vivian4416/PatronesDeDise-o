package co.edu.unicauca.DesingPatterns.domain.state;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class ProjectDegree {
    private Integer idProyecto;
    private String titulo;
    private String modalidad;
    private String estadoActual = "Inicio";
    private int numeroIntento = 1;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private LocalDateTime fechaUltimaActualizacion = LocalDateTime.now();
    private String observacionesEvaluacion;

    // Constructor vacío
    public ProjectDegree() {}

    // Constructor básico
    public ProjectDegree(String titulo, String modalidad) {
        this.titulo = titulo;
        this.modalidad = modalidad;
        this.estadoActual = "Inicio";
    }

    // toString opcional
    @Override
    public String toString() {
        return "ProyectoGrado{" +
                "id=" + getIdProyecto() +
                ", titulo='" + getTitulo() + '\'' +
                ", estado='" + getEstadoActual() + '\'' +
                ", intento=" + getNumeroIntento() +
                '}';
    }

    /**
     * @return the idProyecto
     */
    public Integer getIdProyecto() {
        return idProyecto;
    }

    /**
     * @param idProyecto the idProyecto to set
     */
    public void setIdProyecto(Integer idProyecto) {
        this.idProyecto = idProyecto;
    }

    /**
     * @return the titulo
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * @param titulo the titulo to set
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * @return the modalidad
     */
    public String getModalidad() {
        return modalidad;
    }

    /**
     * @param modalidad the modalidad to set
     */
    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    /**
     * @return the estadoActual
     */
    public String getEstadoActual() {
        return estadoActual;
    }

    /**
     * @param estadoActual the estadoActual to set
     */
    public void setEstadoActual(String estadoActual) {
        this.estadoActual = estadoActual;
    }

    /**
     * @return the numeroIntento
     */
    public int getNumeroIntento() {
        return numeroIntento;
    }

    /**
     * @param numeroIntento the numeroIntento to set
     */
    public void setNumeroIntento(int numeroIntento) {
        this.numeroIntento = numeroIntento;
    }

    /**
     * @return the fechaCreacion
     */
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     * @param fechaCreacion the fechaCreacion to set
     */
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    /**
     * @return the fechaUltimaActualizacion
     */
    public LocalDateTime getFechaUltimaActualizacion() {
        return fechaUltimaActualizacion;
    }

    /**
     * @param fechaUltimaActualizacion the fechaUltimaActualizacion to set
     */
    public void setFechaUltimaActualizacion(LocalDateTime fechaUltimaActualizacion) {
        this.fechaUltimaActualizacion = fechaUltimaActualizacion;
    }

    /**
     * @return the observacionesEvaluacion
     */
    public String getObservacionesEvaluacion() {
        return observacionesEvaluacion;
    }

    /**
     * @param observacionesEvaluacion the observacionesEvaluacion to set
     */
    public void setObservacionesEvaluacion(String observacionesEvaluacion) {
        this.observacionesEvaluacion = observacionesEvaluacion;
    }
    
}