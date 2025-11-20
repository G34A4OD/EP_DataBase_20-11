package com.example.ep_database_20_11;

public class Empresa {
    private int idEmpresa;
    private int idSucursal;
    private String Nombre;
    private int Telefonos;
    private String Domicilio;
    private String Observaciones;
    private String Contacto;
    private String Abreviatura ;

    public Empresa(int  idEmpresa,int idSucursal, String Nombre, int Telefono,
                   String Domicilio, String Observaciones, String Contacto,
                   String Abreviatura)
    {
        this.idEmpresa = idEmpresa;
        this.idSucursal = idSucursal;
        this.Nombre = Nombre;
        this.Telefonos = Telefono;
        this.Domicilio = Domicilio;
        this.Observaciones = Observaciones;
        this.Contacto = Contacto;
        this.Abreviatura = Abreviatura;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public void setIdSucursal(int idSucursa) {
        this.idSucursa = idSucursa;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public void setTelefonos(int telefonos) {
        Telefonos = telefonos;
    }

    public void setDomicilio(String domicilio) {
        Domicilio = domicilio;
    }

    public void setObservaciones(String observaciones) {
        Observaciones = observaciones;
    }

    public void setContacto(String contacto) {
        Contacto = contacto;
    }

    public void setAbreviatura(String abreviatura) {
        Abreviatura = abreviatura;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public int getIdSucursa() {
        return idSucursa;
    }

    public String getNombre() {
        return Nombre;
    }

    public int getTelefonos() {
        return Telefonos;
    }

    public String getDomicilio() {
        return Domicilio;
    }

    public String getObservaciones() {
        return Observaciones;
    }

    public String getContacto() {
        return Contacto;
    }

    public String getAbreviatura() {
        return Abreviatura;
    }
}
