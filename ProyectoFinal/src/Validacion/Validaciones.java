/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Validacion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author Dell
 */
public class Validaciones {
   
    // en la ventana de guardado 
    
   public boolean consultaProducto (String codigo ){
       try {
            FileReader fr = new FileReader ("archivoProductos.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[2].equals(codigo)){

                   return true;
                    
                 }
       
            }
            
            br.close();
         
        }    
        catch( IOException e ) {
            JOptionPane.showMessageDialog(null, " lo sentimos no funciono   CONSULTA PRODUCTOS " + e );
        }
      return false ; 
    }     

   
   public boolean validacionNumero( String numero ){
       if ( (Integer.parseInt(numero))>0) {
       return true;
       }
       return false ;
   }
   
   // validacion cantidad de productos comprados 
   
  
   
   
     public boolean consultaCantidadProducto(String codigo,String cantidadComprar ){
         boolean hay = false ;
       try {
            FileReader fr = new FileReader ("archivoProductos.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[2].equals(codigo)){

                 hay = buscadorCantidadProductos (partes [3],cantidadComprar ); 
                    
                 }
       
            }
            
            br.close();
         
        }    
        catch( IOException e ) {
            JOptionPane.showMessageDialog(null, " lo sentimos no funciono   CONSULTA PRODUCTOS " + e );
        }
      return hay ; 
    }     
    
     public boolean buscadorCantidadProductos ( String cantidadStock, String cantidadComprar ){
       if ( Integer.parseInt(cantidadStock)> Integer.parseInt( cantidadComprar)){
           return true ;
       }
       return false ;
   }
    
    public boolean consultaClientes (String cedula ){
        boolean exite= false ;
       try {
            FileReader fr = new FileReader ("archivoClientes.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[1].equals(cedula)){

                   exite = true ;
                    
                 }
       
            }
            
            br.close();
         
        }    
        catch( IOException e ) {
            JOptionPane.showMessageDialog(null, " lo sentimos no funciono   CONSULTA PRODUCTOS " + e );
        }
      return false ; 
    }     
    
    public boolean buquedaCliente( String cedula){

         boolean existe =false;
         
       try {
            FileReader fr = new FileReader ("archivoClientes.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())!=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[1].equals(cedula)){
                     
                    existe= true;
                    
                 }
         
            }
            
            br.close();
          
            
        } 
        catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
       return existe ;
    }    
    
    
    
    
}
