/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entiadades;

/**
 *
 * @author Dell
 */
public class VentaDiariaBBDD {

    private String cedula = "";
    private String codigo = "";
    private String descripcion = "";
    private String fecha = "";
  
    private String montoTotal= "";
    private String montoMensual = "";
    private String puntos = "";
    private String recargo = "";

    public VentaDiariaBBDD() {
    }
    public VentaDiariaBBDD(String cedula , String codigo , String descripcion , String fecha , String montoTotal  ,String montoMensual , String puntos,String recargo  ) {
    setCedula ( cedula );
    setCodigo ( codigo );
    setDescripcion ( descripcion );
    setFecha( fecha);
 
    setMontoTotal ( montoTotal  );
    setMontoMensual ( montoMensual );
    setPuntos (puntos );
    setRecargo( recargo);
    
    }

    public String getRecargo() {
        return recargo;
    }

    public void setRecargo(String recargo) {
        this.recargo = recargo;
    }
    

    public String getPuntos() {
        return puntos;
    }

    public void setPuntos(String puntos) {
        this.puntos = puntos;
    }
    

    public String getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(String montoTotal) {
        this.montoTotal = montoTotal;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMontoMensual() {
        return montoMensual;
    }

    public void setMontoMensual(String montoMensual) {
        this.montoMensual = montoMensual;
    }

    @Override
    public String toString() {
        return "descripcion=" + descripcion + "\n fecha=" + fecha + "\n montoTotal=" + montoTotal + "\n montoMensual=" + montoMensual + "\n puntos=" + puntos + "\n recargo=" + recargo +"\n";
    }

    
    
    

}
