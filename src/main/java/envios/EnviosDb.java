/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package envios;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author eduardx_2
 */
@Entity
@Table(name = "envios", schema = "paquetes_system")
public class EnviosDb implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_envio;
    @Column(name = "codigo_seguimiento")
    private String codigo_seguimiento;
    @Column(name = "id_paquete")
    private int id_paquete;
    @Column(name = "id_usuario")
    private int id_usuario;
    @Enumerated(EnumType.STRING)
    private Envios.Estado estado;
    @Column(name = "fecha_envio")
    private LocalDate fecha_envio;
    @Column(name = "fecha_entrega")
    private LocalDate fecha_entrega;

    public EnviosDb(){
        
    }
    
    public EnviosDb(String codigo_seguimiento, int id_paquete, int id_usuario, Envios.Estado estado, LocalDate fecha_envio, LocalDate fecha_entrega) {
        this.codigo_seguimiento = codigo_seguimiento;
        this.id_paquete = id_paquete;
        this.id_usuario = id_usuario;
        this.estado = estado;
        this.fecha_envio = fecha_envio;
        this.fecha_entrega = fecha_entrega;
    }

    public int getId_envio() {
        return id_envio;
    }

    public void setId_envio(int id_envio) {
        this.id_envio = id_envio;
    }

    public String getCodigo_seguimiento() {
        return codigo_seguimiento;
    }

    public void setCodigo_seguimiento(String codigo_seguimiento) {
        this.codigo_seguimiento = codigo_seguimiento;
    }

    public int getId_paquete() {
        return id_paquete;
    }

    public void setId_paquete(int id_paquete) {
        this.id_paquete = id_paquete;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public Envios.Estado getEstado() {
        return estado;
    }

    public void setEstado(Envios.Estado estado) {
        this.estado = estado;
    }

    public LocalDate getFecha_envio() {
        return fecha_envio;
    }

    public void setFecha_envio(LocalDate fecha_envio) {
        this.fecha_envio = fecha_envio;
    }

    public LocalDate getFecha_entrega() {
        return fecha_entrega;
    }

    public void setFecha_entrega(LocalDate fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
    }

    

   
    
   
    
    
    
    
}
