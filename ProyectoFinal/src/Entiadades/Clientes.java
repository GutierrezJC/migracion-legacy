/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entiadades;

public class Clientes {
    
    
       private String  nombre ="";
       private String cedula="";
       private String telefono = "";
       private String direccion = "";
       
   

    public Clientes(String nombre, String cedula,String telefono , String direccion  ) {
        setNombre( nombre);
        setCedula( cedula);
        setTelefono( telefono);
        setDireccion ( direccion );
        
        
        
    }

   

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

   
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

   
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    @Override
    public String toString() {
        return  "nombre=" + nombre + "\ncedula=" + cedula + '}';
    }
    
}
