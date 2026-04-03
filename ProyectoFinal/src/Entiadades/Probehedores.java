/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entiadades;


public class Probehedores {
    
   String  nombre = "";
    String cedulajuridica="";
    String telefono ="";
    String direccion="" ;
    
    
    public Probehedores(String nombre , String cedulajuridica , String telefono , String direccion ){
         setNombre( nombre);
         setCedulajuridica(cedulajuridica);
         setTelefono(telefono);
         setDireccion( direccion) ;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedulajuridica() {
        return cedulajuridica;
    }

    public void setCedulajuridica(String cedulajuridica) {
        this.cedulajuridica = cedulajuridica;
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
    
    
            
    
    
    
}
