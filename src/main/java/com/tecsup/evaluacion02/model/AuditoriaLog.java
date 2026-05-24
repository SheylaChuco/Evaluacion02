package com.tecsup.evaluacion02.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "auditoria_log")
public class AuditoriaLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accion;
    private String metodo;
    private LocalDateTime fecha;
    private String usuario;

    public AuditoriaLog() {}

    public AuditoriaLog(String accion, String metodo, String usuario) {
        this.accion = accion;
        this.metodo = metodo;
        this.fecha = LocalDateTime.now();
        this.usuario = usuario;
    }

}
