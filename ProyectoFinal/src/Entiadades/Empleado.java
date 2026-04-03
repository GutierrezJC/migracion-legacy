/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entiadades;


public class Empleado {
    String nombre= "";
    String cedula ="";
    String departamento ="";
    String codigo = ""; 
    
    public Empleado ( String nombre , String cedula , String departamento , String codigo ){
        setNombre ( nombre );
        setCedula ( cedula );
        setDepartamento ( departamento);
        setCodigo ( codigo );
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

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
 
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}


