/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entiadades;


public class Productos {
  private String IdProductos ="";
  private String nombreProductos="";
  private String tipoProductos="";
  private String cantidad ="";
  private String  precioUnidad = "";
  private String descripcion = "";

  

    public Productos(String tipoproductos,String  nombreproductos , String idproductos , String cantidad , String preciounidad,String descripcion ) {
        setTipoProductos( tipoproductos);
        setNombreProductos( nombreproductos) ;
        setIdProductos( idproductos);
        setCantidad( cantidad) ;
        setPrecioUnidad(preciounidad);
        setDescripcion ( descripcion );
        
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    

    public String getPrecioUnidad() {
        return precioUnidad;
    }

    public void setPrecioUnidad(String precioUnidad) {
        this.precioUnidad = precioUnidad;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }
          
    public String getIdProductos() {
        return IdProductos;
    }

    public void setIdProductos(String IdProductos) {
        this.IdProductos = IdProductos;
    }

    public String getNombreProductos() {
        return nombreProductos;
    }

    public void setNombreProductos(String nombreProductos) {
        this.nombreProductos = nombreProductos;
    }

    public String getTipoProductos() {
        return tipoProductos;
    }

    public void setTipoProductos(String tipoProductos) {
        this.tipoProductos = tipoProductos;
    }

 
    
}
