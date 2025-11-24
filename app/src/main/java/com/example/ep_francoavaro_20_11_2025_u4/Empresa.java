package com.example.ep_francoavaro_20_11_2025_u4;

public class Empresa {
    private int id;
    private int id_remoto;
    private String nombre;
    private String telefonos;
    private String domicilio;
    private String observaciones;
    private String contacto;
    private String abreviatura;
    private int estado;

    public Empresa() {}

    public Empresa(int id, int id_remoto, String nombre, String telefonos, String domicilio, String observaciones, String contacto, String abreviatura, int estado) {
        this.id = id;
        this.id_remoto = id_remoto;
        this.nombre = nombre;
        this.telefonos = telefonos;
        this.domicilio = domicilio;
        this.observaciones = observaciones;
        this.contacto = contacto;
        this.abreviatura = abreviatura;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getId_remoto() { return id_remoto; }
    public void setId_remoto(int id_remoto) { this.id_remoto = id_remoto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefonos() { return telefonos; }
    public void setTelefonos(String telefonos) { this.telefonos = telefonos; }

    public String getDomicilio() { return domicilio; }
    public void setDomicilio(String domicilio) { this.domicilio = domicilio; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }

    public String getAbreviatura() { return abreviatura; }
    public void setAbreviatura(String abreviatura) { this.abreviatura = abreviatura; }

    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }
}