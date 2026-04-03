/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import Entiadades.Clientes;
import Entiadades.Empleado;
import Entiadades.Probehedores;
import Entiadades.Productos;
import Entiadades.VentaDiariaBBDD;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.StringTokenizer;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class AgregarDatos {
    DefaultComboBoxModel modelotiposclean;
    String [] vectorProductosdos  = new String [15];
    
    FileReader archivoLectura;
    BufferedReader buferLectura;
    
    
    
    DefaultComboBoxModel modelotipos;
    DefaultComboBoxModel modeloprimeros ;
    DefaultComboBoxModel modeloCodigos;
    
    
    String fecha = "";
    String extra="";
    
    

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
     String [] vectorIntereses = new String [10];
     String [] vectorSubdiviciaonPrimaria = new String [10] ;
     String [] vectorProductos  = new String [15];
     String [] vectorCodigos= new String [10]; 
    
     
     static int contadorProductosPrimaria =0;
     static int contadorProductos=0;
     static int contadorCodigos =0;
    
     ArrayList <VentaDiariaBBDD> listaCuentas =new   ArrayList <VentaDiariaBBDD>() ; 
     
     
    static int contadorVector=0;
    int []   vector = {100,100,100,100,100,100,100,100,100};
    
    static int contadorVectorDos=0;
    int []   vectorDos= {100,100,100,100,100,100,100,100,100};

   
   public void guardarProductos (Productos producto){
    try {
   FileWriter archivoProducto = new FileWriter ("archivoProductos.txt",true);
   BufferedWriter  bufferEscritura= new BufferedWriter( archivoProducto );
   PrintWriter escritor = new PrintWriter ( bufferEscritura );
   
   escritor.print(producto.getTipoProductos());
   escritor.print("|"+producto.getNombreProductos());
   escritor.print("|"+producto.getIdProductos());
    escritor.print("|"+producto.getCantidad ());
   escritor.print("|"+producto .getPrecioUnidad());
   escritor.println("|"+producto.getDescripcion());
  
   escritor.close();
   bufferEscritura.close();
   
    }catch (IOException e ) {
    JOptionPane.showMessageDialog (  null , " los sentimos no funciono  GUARDAR DATOS "+ e);
           }
    }
   
    public void guardarClientes (Clientes  cliente){
    try {
   FileWriter archivoProducto = new FileWriter ("archivoClientes.txt",true);
   BufferedWriter  bufferEscritura= new BufferedWriter( archivoProducto );
   PrintWriter escritor = new PrintWriter ( bufferEscritura );
   
   escritor.print(cliente.getNombre());
   escritor.print("|"+cliente.getCedula());
   escritor.print("|"+cliente.getTelefono());
   escritor.println("|"+cliente.getDireccion());
   
   
   escritor.close();
   bufferEscritura.close();
   
           }catch (IOException e ) {
    JOptionPane.showMessageDialog (  null , " los sentimos no funciono  GUARDAR Cliente  "+ e);
           }
    }
    
    public Clientes consultarCliente( String cedula){
        Clientes cliente=null;
         try{
            
             String temporal = "";
              archivoLectura = new FileReader("archivoClientes.txt");
              buferLectura = new BufferedReader(archivoLectura);
              
              while ((temporal = buferLectura.readLine()) != null) {
                  
               String [] partes = temporal.split("\\|");
                  if ( partes[1].equals(cedula)){
                     cliente  =new Clientes( partes [0], partes [1], partes [2], partes [3]);
                     break;
                  }
              }
              buferLectura.close();
              
    }catch (IOException e ) {
    JOptionPane.showMessageDialog (  null , " los sentimos no funciono  CONSULTAR CLIENTE  "+ e);
           }
    return cliente ;
    }
    
   public DefaultTableModel listaClientes (){
        Vector cabeceras = new Vector ();
       
        cabeceras.addElement(" Nombre ");
        cabeceras.addElement(" Cedula ");
        cabeceras.addElement(" telefono");
        cabeceras.addElement(" direccion  ");
       
       
        
        DefaultTableModel mtabla= new DefaultTableModel( cabeceras , 0 );
          
        
        try {
            FileReader fr = new FileReader ( "archivoClientes.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 
            while ((temporal = br.readLine())  !=null ){
                
            StringTokenizer dato = new StringTokenizer (  temporal , "|");
            
           
            Vector x = new Vector();
            
         
            while ( dato.hasMoreTokens()==true){
                
                x.addElement(dato.nextToken());
            }
            
            
            mtabla.addRow(x);
            
        }
            
            
        }catch( IOException e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
        return mtabla;
    } 
    
  // DE LA LINEA 60 A LA  250 SON METODOS PARA EL VECTOR DE LA VENTANA DE PRODUCTOS // En la 
    // adelante se hacen calculos para rellenos 
   
   public void  busquedaTodosTipos(){
   
       try {
            FileReader fr = new FileReader ("archivoProductos.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");
             
               if (!buscarPalabraExisteVectorPrimario (partes[0])) {
                
                 rellenoVectorPrimario( partes[0]);
                 
               }
            }
         br .close();
            
       }catch (IOException e ) {
    JOptionPane.showMessageDialog (  null , " los sentimos no funciono  BUSQUEDA TODOS TIPOS  "+ e);
            } 
            
     }         
    
    
    
      public boolean buscarPalabraExisteVectorPrimario (String palabras ){
        
        for ( int i = 0 ; i<vectorSubdiviciaonPrimaria.length;i++){
           if ( contadorProductosPrimaria > 0 && vectorSubdiviciaonPrimaria[i]!=null && vectorSubdiviciaonPrimaria[i].equals(palabras)){
                return true;
            }
        }
      return false ;  
    } 
    
      public void  rellenoVectorPrimario( String palabra ){
        
        for ( int i = 0 ; i<vectorSubdiviciaonPrimaria .length;i++){
            if ( vectorSubdiviciaonPrimaria [i]==null ){ 
                vectorSubdiviciaonPrimaria [contadorProductosPrimaria ] = palabra;
                contadorProductosPrimaria++;
                break; 
                 }
        }
    }
    
     public String ImprimirVectorPrimario (){
        String salida ="";
        for( int i = 0; i<vectorSubdiviciaonPrimaria .length;i++){
            if (vectorSubdiviciaonPrimaria [i]!=null){
                salida+=vectorSubdiviciaonPrimaria[i]+",";
            }
        }
     return salida ;       
    }
     
     
     
     // los productos 
     
  public void  busquedaTodosProductos(String palabra ){
   
       try {
            FileReader fr = new FileReader ("archivoProductos.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");
             
               if ( partes[0].equals(palabra) ){
                
                    if (!busquedaPalabraExisteVectorSecundario (partes[1])) {
                
                    rellenoVectorSecundario( partes[1]);
                    }
                 }
            }
         br .close();
            
       }catch (IOException e ) {
    JOptionPane.showMessageDialog (  null , " los sentimos no funciono BUSQUEDA TODOS PRODUCTOS   "+ e);
            } 
            
     }         
            
   
    
    public void  rellenoVectorSecundario( String palabra ){
        
        for ( int i = 0 ; i<vectorProductos.length;i++){
            if ( vectorProductos[i]==null ){ 
                vectorProductos[contadorProductos ] = palabra;
                contadorProductos++;
                break; 
                 }
        }
    }
    
    
    public boolean busquedaPalabraExisteVectorSecundario (String palabras ){
        
        for ( int i = 0 ; i<vectorProductos.length;i++){
           if (contadorProductos > 0 && vectorProductos[i]!=null && vectorProductos[i].equals(palabras)){
                return true;
            }
        }
      return false ;  
    } 
            
    public String ImprimirVectorSecundario(){
        String salida ="";
        for( int i = 0; i<vectorProductos.length;i++){
            if (vectorProductos[i]!=null){
                salida+=vectorProductos[i]+",";
            }
        }
            
     return salida ;       
    }
    
    public void limpiarVector (){
            
         for( int i = 0; i<vectorProductos.length;i++){
            vectorProductos[i]="";
            }
        }
            
            
    
    
     // los codigos de cada producto 
    
    
    public void  busquedaTodosCodigos( String nombre ){
    
    try {
            FileReader fr = new FileReader ("archivoProductos.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");
             
               if ( partes[1].equals(nombre)){
                   
                   rellenoVectorcodigos( partes[2]);
                   
               }
            }
         br .close();
            
       }catch (IOException e ) {
    JOptionPane.showMessageDialog (  null , " los sentimos no funciono  BUSQUEDA TODOS CODIGOS  "+ e);
            } 
            
     }         
    
    public void  rellenoVectorcodigos( String palabra ){
        
        for ( int i = 0 ; i<vectorCodigos.length;i++){
            if ( vectorCodigos[i]==null ){ 
                vectorCodigos[contadorCodigos] = palabra;
                contadorCodigos++;
                break; 
                 }
        }
    }
      
             
    public String ImprimirVectorCodigos(){
        String salida ="";
        for( int i = 0; i<vectorCodigos.length;i++){
            if (vectorCodigos[i]!=null){
                salida+=vectorCodigos[i]+",";
            }
        }
     return salida ;       
    }
    
    //prueva
    public DefaultComboBoxModel modeladoComboTiposClean (){  
        modelotiposclean = new DefaultComboBoxModel(vectorProductosdos);
        return modelotiposclean;
    }
    
    
    
    
    //
     public DefaultComboBoxModel modeladoComboTipos (){  
        modelotipos = new DefaultComboBoxModel(vectorSubdiviciaonPrimaria);
        return modelotipos;
    }
    
    public DefaultComboBoxModel modeladoComboProductos (){  
        modeloprimeros = new DefaultComboBoxModel(vectorProductos);
        return modeloprimeros ;
    }
    
    public DefaultComboBoxModel modeladoComboCodigos (){  
        modeloCodigos = new DefaultComboBoxModel(vectorCodigos);
        return modeloCodigos ;
    }
    
   // caluculos 
    
    public String  busquedaPrecioCodigo( String codigo ){
         String precio = "";
       
          try {
                    FileReader fr = new FileReader ("archivoProductos.txt");
                    BufferedReader br = new BufferedReader ( fr );
                    String temporal; 

                    while ((temporal = br.readLine())  !=null ){
                
                        String [] partes = temporal.split("\\|");
             
                            if ( partes[2].equals(codigo)){
                   
                                precio = partes [4];
                   
                            }
                    }
                        br .close();
            
                }catch (IOException e ) {
                JOptionPane.showMessageDialog (  null , " los sentimos no funciono  BUSQUEDA TODOS CODIGOS  "+ e);
            } 
        return precio ;
    }
   
      public String calculoPrecio ( String precio , String cantidad ){
          String calculo ="";
          calculo =Integer.toString((Integer.parseInt(precio)*Integer.parseInt(cantidad)));
        return calculo ;  
      }
      
      
      public String calculoSubtotal (String codigo,String cantidad ) {
         String subtotal = ""; 
        subtotal =calculoPrecio ( busquedaPrecioCodigo( codigo) , cantidad ); 
         return subtotal ;
      }
      
    public String agregarPorcntajeExtraImpuestoVentas(String monto ) {
        String conTrece ="";
        double temporal = Double.parseDouble(monto)* 0.13     ;
        conTrece=temporal+"";    
     
        return conTrece;
    }
    
   public String agregarPorcentajeExtraRecargo(String monto  ){
       String conVeinticico;
       
       double temporal = Double.parseDouble(monto)* 0.25;
       conVeinticico =temporal+"";    
       
       return conVeinticico ;
   }
   
   public String sumaTotal ( String subtotal , String iva , String recargo ){
      String sumas ="";
        double digitos  = Double.parseDouble(subtotal)+Double.parseDouble(iva)+Double.parseDouble(recargo );
        sumas=digitos +"";
        return sumas ;
   } 
   
   public String busquedaColumnasCodigo ( String codigo , int columna ){
       String salida = "";
       
          try {
                    FileReader fr = new FileReader ("archivoProductos.txt");
                    BufferedReader br = new BufferedReader ( fr );
                    String temporal; 

                    while ((temporal = br.readLine())  !=null ){
                
                        String [] partes = temporal.split("\\|");
             
                            if ( partes[2].equals(codigo)){
                   
                                salida  = partes [columna ];
                                    break;
                            }
                    }
                        br .close();
            
                }catch (IOException e ) {
                JOptionPane.showMessageDialog (  null , " los sentimos no funciono  BUSQUEDA CODIGOS COLUMNA "+ e);
            } 
        return salida  ;
    }
   
   
   public String montoMensual ( String montoDividir ,double meses ){
       String salida ="";
       
       double temporal = Double.parseDouble(montoDividir)/meses;
       salida=""+temporal;
       
    return salida ;   
   }
 
   public void ObtenerVentaDiaria (ArrayList <VentaDiariaBBDD> listaVentas){
       
       VentaDiariaBBDD venta= new  VentaDiariaBBDD();
          
       for ( VentaDiariaBBDD v :listaVentas){
          
            String cedula= v.getCedula();
            String codigo =v.getCodigo();
            String descripcio=v.getDescripcion();
            String fecha =v.getFecha();
            String mM=v.getMontoMensual();
            String mT=v.getMontoTotal();
            String puntos = v.getPuntos();
            String recargo = v.getRecargo();
                    
            venta = new VentaDiariaBBDD(cedula , codigo , descripcio, fecha , mM,mT,puntos,recargo);
       
            insertarVentas (venta);
       }   
   }
   
   public void insertarVentas (VentaDiariaBBDD venta  ){
            try {
   FileWriter archivoProductos = new FileWriter ("archivoVentasCredito.txt",true);
   BufferedWriter  bufferEscrituras= new BufferedWriter( archivoProductos );
   PrintWriter escritors = new PrintWriter ( bufferEscrituras );
   
    FileWriter archivoProductoss = new FileWriter ("archivoVentasContado.txt",true);
   BufferedWriter  bufferEscriturass= new BufferedWriter( archivoProductoss );
   PrintWriter escritorss = new PrintWriter ( bufferEscriturass );
                
   FileWriter archivoProducto = new FileWriter ("archivoVentas.txt",true);
   BufferedWriter  bufferEscritura= new BufferedWriter( archivoProducto );
   PrintWriter escritor = new PrintWriter ( bufferEscritura );
   
   escritor.print(venta.getCedula());
   escritor.print("|"+venta.getCodigo());
   escritor.print("|"+venta.getDescripcion());
   escritor.print("|"+venta.getFecha());
   escritor.print("|"+venta.getMontoTotal());
   escritor.print("|"+venta.getMontoMensual());
   escritor.print("|"+venta.getPuntos());
   escritor.println("|"+venta.getRecargo());
   
    //&& !buqueda( venta.getCedula())
    
    
   // credito 
   if (venta.getPuntos().equals("0")){
   
   escritors.print(venta.getCedula());
   escritors.print("|"+venta.getCodigo());
   escritors.print("|"+venta.getDescripcion());
   escritors.print("|"+venta.getFecha());
   escritors.print("|"+venta.getMontoTotal());
   escritors.print("|"+venta.getMontoMensual());
   escritors.print("|"+venta.getPuntos());
   escritors.print("|"+venta.getRecargo());
   escritors.println("|"+venta.getFecha());
   
   }
   
   // contado
   if (venta.getRecargo().equals("0")&&!buqueda(venta.getCedula())){
 
   escritorss.print(venta.getCedula());
   escritorss.print("|"+venta.getCodigo());
   escritorss.print("|"+venta.getDescripcion());
   escritorss.print("|"+venta.getFecha());
   escritorss.print("|"+venta.getMontoTotal());
   escritorss.print("|"+venta.getMontoMensual());
   escritorss.print("|"+venta.getPuntos());
   escritorss.println("|"+venta.getRecargo());
   }else{
   
       if (buqueda(venta.getCedula()) ){
        nuevoPuntajeSuma(venta.getCedula(), venta.getPuntos(),6 );
       }
   }
   
   
   escritorss.close();
   escritors.close();       
   escritor.close();
   
   bufferEscriturass.close();
   bufferEscrituras.close();
   bufferEscritura.close();
   
    }catch (IOException e ) {
    JOptionPane.showMessageDialog (  null , " los sentimos no funciono  INSERTAR VENTAS"+ e);
           }
    }
   
   
   public String  asignacionPuntos( String monto  ){
       
       double cantidad = Double.parseDouble(monto);
 
       String salida ="";
    
       for ( int i=0  ; cantidad >0&&cantidad>99;i++  ){
           cantidad -=100;
           salida = ""+i;
       }
       
       return salida ;
   }
   
   
   
   
   
    public void guardarEmpleados (Empleado  empleado ){
        try {
                 FileWriter archivoProducto = new FileWriter ("archivoEmpleadosss.txt",true);
                 BufferedWriter  bufferEscritura= new BufferedWriter( archivoProducto );
                 PrintWriter escritor = new PrintWriter ( bufferEscritura );
   
                        escritor.print(empleado.getNombre());
                        escritor.print("|"+empleado.getCedula());
                        escritor.print("|"+empleado.getDepartamento());
                        escritor.println("|"+empleado.getCodigo());

                        escritor.close();
                        bufferEscritura.close();
   
           }    catch (IOException e ) {
                JOptionPane.showMessageDialog (  null , " los sentimos no funciono  GUARDAR EMPLEADOS  "+ e);
           }
    }
    
    public void ObtenerCuentasPrincipal ( String cedula ){
        VentaDiariaBBDD venta= null;
        String ceros="0";
      
      String puntos=  ObtenerPuntosCuentas  (cedula , 6);
          try {
                    FileReader fr = new FileReader ("archivoVentasCredito.txt");
                    BufferedReader br = new BufferedReader ( fr );
                    String temporal; 

                    while ((temporal = br.readLine())  !=null ){
                
                        String [] partes = temporal.split("\\|");
             
                        
                        // partes[7]!="0" para solo sacar las ventas de contado 
                            if (partes[0].equals(cedula)&&!partes[7].equals(ceros )){
                   
                           venta = new  VentaDiariaBBDD(partes[0],partes[1],partes[2],partes[3],partes[4],partes[5],puntos,partes[7]);
                   
                           ObtenerCuentasEmpleados (venta);
                           
                            }
                    }
                        br .close();
            
                }catch (IOException e ) {
                JOptionPane.showMessageDialog (  null , " los sentimos no funciono OBTENER CUENTAS PRINCIPAL "+ e);
            } 
    }
    
    
           
    public ArrayList <VentaDiariaBBDD> ObtenerCuentasEmpleados (VentaDiariaBBDD venta){                    
           listaCuentas.add(venta);       
      return  listaCuentas;  
    }
     
    public DefaultTableModel asignacionCuentas (){
        
        
         Vector cabeceras = new Vector ();
       
        cabeceras.addElement("Cedula ");
        cabeceras.addElement("codigo ");
        cabeceras.addElement(" descripcion ");
        cabeceras.addElement(" fecha ");
        cabeceras.addElement(" moto total prod ");
        cabeceras.addElement(" monto mensual  ");
        cabeceras.addElement("puntos ");
        cabeceras.addElement("recargo ");
        
        DefaultTableModel mtabla= new DefaultTableModel( cabeceras , 0 );
      
        
       for (VentaDiariaBBDD venta : listaCuentas ){
           
            Object [] objeto =new  Object [8];
            
          objeto[0]= venta.getCedula();
          objeto[1]= venta.getCodigo();  
          objeto[2]=  venta.getDescripcion(); 
          objeto[3]=  venta.getFecha();
          objeto[4]=  venta.getMontoTotal();
          objeto[5]=  venta.getMontoMensual();
          objeto[6]=  venta.getPuntos();
          objeto[7]=  venta.getRecargo();
          
           mtabla.addRow(objeto);
       }
     return mtabla ;   
    }
    
    
    public String calculoCantidadParaInteres( String monto ){
       String nuevoInteres =""+(Math.round(Integer.parseInt(monto) * 0.36));
      return nuevoInteres ;  
    }

    public String calculoCantidadParaCuenta ( String monto ){  
        String nuevoCuenta =""+( Math.round(Integer.parseInt ( monto) * 0.64));
      return nuevoCuenta;     
    }
    
    public String nuevoSaldo ( String montoDepago, String saldo  ){
       String  salida="";
       
     double salidas= Double.parseDouble(saldo) -  Double.parseDouble(calculoCantidadParaInteres(montoDepago));
        
     return salida ;   
    }
     
    
    
     public String  ObtenerPuntosCuentas  ( String cedula, int columna ){
        String  salida ="";
       
          try {
                    FileReader fr = new FileReader ("archivoVentasContado.txt");
                    BufferedReader br = new BufferedReader ( fr );
                    String temporal; 

                    while ((temporal = br.readLine())  !=null ){
                
                        String [] partes = temporal.split("\\|");
             
                            if ( partes[0].equals(cedula)){
                   
                          salida = partes [columna];
                           
                            }
                    }
                        br .close();
            
                    
                        
                }catch (IOException e ) {
                JOptionPane.showMessageDialog (  null , " los sentimos no funciono OBTENER CUENTAS PRINCIPAL "+ e);
            } 
          return salida ;
    }
   
     // los metodos para edicion de clientes 
     
     
     
     
       public void relleno ( String incluido){
       
           try {
           FileWriter fw= new FileWriter ("archivoClientes.txt");
           BufferedWriter bw = new BufferedWriter (fw);
           PrintWriter pw = new PrintWriter( bw);
           
            pw.print(incluido);
            pw.close();
           
           }catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
               
           }    
       }
     
     
         public String adeherirInformacion (int fila , String  informacion, int columna  ){
          
        String salida= "";
        try {
            FileReader fr = new FileReader ( "archivoClientes.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 
            int fil=0;
            while ((temporal = br.readLine())  !=null ){
                
            String [] partes = temporal.split("\\|");
            
            int c=0;
            while (c<=(partes.length-1)){
               
                
                 if( fil==fila && c==columna){
                        salida+=informacion+"|";
                     }else{
                      salida+=partes[c]+"|";      
                    }           
                        c++;
             }
            salida+="\n";
            fil++;
           
        }
        }catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
        return salida;
    }     
     
         
          public int busquedaClienteFila( String cedula) {
         
         int salida=-1;
         int contador=0;
         try{
             FileReader fr = new FileReader ("archivoClientes.txt");
             BufferedReader br = new BufferedReader ( fr );
             String temporal; 
            while ((temporal = br.readLine())!=null ){
  
                String [] partes = temporal.split("\\|");
                
                 if( partes[1].equals(cedula)){
                     
                        salida= contador;
                        break;
                        
                     }
                 contador++;
     
            }
         } catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
     return salida;  
    }  
          
      public String nuevoPuntaje(String cedula, String puntos ){

         String nuevoPuntaje="";
         
       try {
            FileReader fr = new FileReader ("archivoClientes.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[1].equals(cedula)){
                     
                     nuevoPuntaje= depositos(partes[4] ,puntos);
                     break;
                    
                 }
         
            }
            
            br.close();
            
            int fila = busquedaClienteFila(cedula);
            
            String agregado = adeherirInformacion(fila,nuevoPuntaje, 4);
           
            
            relleno(agregado);
            
        } 
        catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
       return nuevoPuntaje;
    }        
          
      public String depositos(  String enCuenta , String aDepositar ){
          String  salida = "0";
            salida = Integer.toString((Integer.parseInt(enCuenta ))+ (Integer.parseInt(aDepositar)));
         return salida ;
        }      
      
        public boolean buqueda( String cedula){

         boolean existe =false;
         
       try {
            FileReader fr = new FileReader ("archivoVentasContado.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())!=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[0].equals(cedula)){
                     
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
      
      

      
      
      // metodos para edicion contado puntos 
      
       public void rellenoContado ( String incluido){
       
           try {
           FileWriter fw= new FileWriter ("archivoVentasContado.txt");
           BufferedWriter bw = new BufferedWriter (fw);
           PrintWriter pw = new PrintWriter( bw);
           
            pw.print(incluido);
            pw.close();
           
           }catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
               
           }    
       }
     
     
         public String adeherirInformacionContado (int fila , String  informacion, int columna  ){
          
        String salida= "";
        try {
            FileReader fr = new FileReader ( "archivoVentasContado.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 
            int fil=0;
            while ((temporal = br.readLine())  !=null ){
                
            String [] partes = temporal.split("\\|");
            
            int c=0;
            while (c<=(partes.length-1)){
               
                
                 if( fil==fila && c==columna){
                        salida+=informacion+"|";
                     }else{
                      salida+=partes[c]+"|";      
                    }           
                        c++;
             }
            salida+="\n";
            fil++;
           
        }
        }catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
        return salida;
    }     
     
       
   public int busquedaContadoFila( String cedula) {
         
         int salida=-1;
         int contador=0;
         try{
             FileReader fr = new FileReader ("archivoVentasContado.txt");
             BufferedReader br = new BufferedReader ( fr );
             String temporal; 
            while ((temporal = br.readLine())!=null ){
  
                String [] partes = temporal.split("\\|");
                
                 if( partes[0].equals(cedula)){
                     
                        salida= contador;
                        break;
                        
                     }
                 contador++;
     
            }
         } catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
     return salida;  
    }  
          // GENRAL grande 
      public String nuevoPuntajeSuma(String cedula, String puntos , int columna){

         String nuevoPuntaje="";
         
       try {
            FileReader fr = new FileReader ("archivoVentasContado.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[0].equals(cedula)){
                     
                     nuevoPuntaje= depositosSumaPuntos(partes[6] ,puntos);
                     break;
                    
                 }
         
            }
            
            br.close();
            
            int fila = busquedaContadoFila(cedula);
            
            String agregado = adeherirInformacionContado(fila,nuevoPuntaje, 6);
           
            
            rellenoContado(agregado);
            
        } 
        catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
       return nuevoPuntaje;
    }        
    
      
       
      // sacando puntos genral 
      public String nuevoPuntajeResta(String cedula, String puntos,int columna ){

         String nuevoPuntaje="";
         
       try {
            FileReader fr = new FileReader ("archivoVentasContado.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[0].equals(cedula)){
                 
                     nuevoPuntaje= retirosRestaPuntos(partes[columna] ,puntos);
                    
                     break;
                  
                 }
         
            }
            
            br.close();
            
            int fila = busquedaContadoFila(cedula);
            
            String agregado = adeherirInformacionContado(fila,nuevoPuntaje, 6);
           
            
            rellenoContado(agregado);
            
        } 
        catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
       return nuevoPuntaje;
    }        
      
      
           public String retirosRestaPuntos( String enCuenta , String aRetirar) {
         String  salida = enCuenta;
         double cuenta = (Double.parseDouble(enCuenta));             
         
         
         if ( ( Double.parseDouble(enCuenta ))>=(Integer.parseInt(aRetirar)) && cuenta  >=3000) {
             
           salida = ""+ (   Double.parseDouble(enCuenta ) -Double.parseDouble(aRetirar)    );
            
        }else{
             salida =  enCuenta ;
         } 
         
         return salida ; 
    }   
            
      public String depositosSumaPuntos(  String enCuenta , String aDepositar ){
          String  salida = "0";
            salida = Integer.toString((Integer.parseInt(enCuenta ))+ (Integer.parseInt(aDepositar)));
         return salida ;
        }      
      
      
      
      // para ediccio del creditos 
      
      
      
       public void rellenoContado ( String incluido, String ruta ){
       
           try {
           FileWriter fw= new FileWriter (ruta );
           BufferedWriter bw = new BufferedWriter (fw);
           PrintWriter pw = new PrintWriter( bw);
           
            pw.print(incluido);
            pw.close();
           
           }catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa RELLENO CONTADO " + e );
               
           }    
       }
     
     
        public String adeherirInformacionContado (int fila , String  informacion, int columna , String ruta  ){
          
        String salida= "";
        try {
            FileReader fr = new FileReader ( ruta );
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 
            int fil=0;
            while ((temporal = br.readLine())  !=null ){
                
            String [] partes = temporal.split("\\|");
            
            int c=0;
            while (c<=(partes.length-1)){
               
                
                 if( fil==fila && c==columna){
                        salida+=informacion+"|";
                     }else{
                      salida+=partes[c]+"|";      
                    }           
                        c++;
             }
            salida+="\n";
            fil++;
           
        }
        }catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  ADHERIR INFORMACION " + e );
        }
        return salida;
    }     
     
       
   public int busquedaContadoFila( String cedula, String ruta, String codigo  ) {
         
         int salida=-1;
         int contador=0;
         try{
             FileReader fr = new FileReader (ruta);
             BufferedReader br = new BufferedReader ( fr );
             String temporal; 
            while ((temporal = br.readLine())!=null ){
  
                String [] partes = temporal.split("\\|");
                
                 if( partes[0].equals(cedula)&& partes[1].equals(codigo )){
                     
                        salida= contador;
                        break;
                        
                     }
                 contador++;
     
            }
         } catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  BUSQUEDA CONTADO FILA" + e );
        }
     return salida;  
    }  
         
      public String nuevoPuntajeSuma(String cedula, String puntos , int columna,String  ruta , String codigo ){

         String nuevoPuntaje="";
         
          
         
       try {
            FileReader fr = new FileReader (ruta );
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[columna].equals(cedula)){
                     
                     nuevoPuntaje= depositosSumaPuntos(partes[6] ,puntos);
                     
                     break;
                    
                 }
         
            }
            
            br.close();
            
            int fila = busquedaContadoFila(cedula,ruta , codigo );
            
            String agregado = adeherirInformacionContado(fila,nuevoPuntaje, 6, ruta );
           
            
            rellenoContado(agregado, ruta );
            
        } 
        catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa NUEVO PUNTAJE SUMA " + e );
        }
       return nuevoPuntaje;
    }        
    
     // es para sumar puntos a las cuentas de  la mismas compras a creditos luego ya para todos 
      public String nuevoPuntajeResta(String cedula, String puntos,int columna, String ruta, String  codigo ){

         String nuevoPuntaje="";
         
       try {                                                 //   archivoCredito
            FileReader fr = new FileReader (ruta );
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[0].equals(cedula)&& partes [1].equals(codigo)){
                 
                     String vueltoEnCaso= vuelto (partes[columna],puntos );
                     String abonoFiltrado=abono ( partes[columna] ,puntos);
                     
                     nuevoPuntaje= retirosRestaSaldos(partes[columna] ,abonoFiltrado);
                     
                     if (banderaValorMayor ( partes [4])&& columna==7){
                         extra= vueltoEnCaso;
                        }
                   
                     
                     if ( banderaValorMayor ( nuevoPuntaje)&&columna== 4){
                         
                        String Ab= abonoFiltrado=abono( nuevoPuntaje,extra);
                         
                         nuevoPuntaje=retirosRestaSaldos( nuevoPuntaje, Ab);
                         
                     }
                         
                     break;
                  
                 }
         
            }
            
            br.close();
            
            int fila = busquedaContadoFila(cedula,ruta, codigo  );
            
            String agregado = adeherirInformacionContado(fila,nuevoPuntaje, columna, ruta );
           
            
            rellenoContado(agregado, ruta );
            
        } 
        catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  NUEVO PUNTAJE RESTA " + e );
        }
       return nuevoPuntaje;
        }
      
      
        public String retirosRestaSaldos( String enCuenta , String aRetirar) {
        String  salida = enCuenta;
      
           salida = ""+ (   Double.parseDouble(enCuenta ) -Double.parseDouble(aRetirar)    );
        
         return salida ; 
        }   
      
   
   
        public String nuevoFechaActualiza(String cedula, String puntos,int columna, String ruta, String  codigo, String r ){
        String nuevoPuntaje = "0";
       try {                                               
            FileReader fr = new FileReader (ruta );
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 

            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[0].equals(cedula)&& partes [1].equals(codigo)){
           
                     break;
                 }
         
            }
            
            br.close();
            
            int fila = busquedaContadoFila(cedula,ruta, codigo  );
            
            String agregado = adeherirInformacionContado(fila,puntos, columna, ruta );
            
            rellenoContado(agregado, ruta );
            
        } 
        catch( Exception e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  NUEVO PUNTAJE RESTA " + e );
        }
       return nuevoPuntaje;
        }
    
    
    
    
    
    
     // cambio de la prrimera fecha 
    
    
    
     public long cuentaMenorDosMeses(int anioArgs, int mesArgs, int diaArgs){
            String fecha = new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime());
            String dia = "", mes = "", anio = "";
            boolean salida = false;
            
            dia = fecha.substring(fecha.lastIndexOf('/')+1,fecha.length());
            mes = fecha.substring(fecha.indexOf('/')+1,fecha.lastIndexOf('/'));
            anio = fecha.substring(0,fecha.indexOf('/'));
            
            
            LocalDate fechaActual = LocalDate.of(Integer.valueOf(anio),Integer.valueOf(mes),Integer.valueOf(dia));
            LocalDate fechaComparar=LocalDate.of(anioArgs,mesArgs,diaArgs);
            
            long diferencia =  fechaComparar.until(fechaActual, ChronoUnit.DAYS) ;
           
            //salida = diferencia <= 60;
            return diferencia;
      } 
       
     public long cuentaMenorunMes(int anioArgs, int mesArgs, int diaArgs){
            String fecha = new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime());
            String dia = "", mes = "", anio = "";
            boolean salida = false;
            
            dia = fecha.substring(fecha.lastIndexOf('/')+1,fecha.length());
            mes = fecha.substring(fecha.indexOf('/')+1,fecha.lastIndexOf('/'));
            anio = fecha.substring(0,fecha.indexOf('/'));
            
            
            LocalDate fechaActual = LocalDate.of(Integer.valueOf(anio),Integer.valueOf(mes),Integer.valueOf(dia));
            LocalDate fechaComparar=LocalDate.of(anioArgs,mesArgs,diaArgs);
            
            long diferencia =  fechaComparar.until(fechaActual, ChronoUnit.DAYS) ;
           
            salida = diferencia <= 30;
            
            System.out.print ( diferencia );
            
            return diferencia;
      } 

     
      public String  actualizacionFechaDiaHoy (){
         LocalDate fecha = LocalDate.now();
         
         String hoy =  fecha.format(DateTimeFormatter.ISO_DATE);
   
         String cadena =hoy.replace("-",",");
         
         
      return cadena; 
      
        }
      
      
      public void consultaFechastrue (String ruta, int  columna ){
                                                             //3
        int contadordentro=0;
        
       try {
            FileReader fr = new FileReader ( ruta );
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 
            
            while (    (temporal = br.readLine())  !=null ){ 
                
                String [] partes = temporal.split("\\|");
                
                    String [] datitos = partes[columna].split(",");
    
                     int ano= Integer.parseInt(datitos[0]);
                      int mes= Integer.parseInt( datitos[1]);
                        int dia= Integer.parseInt( datitos[2]);
                      
                     
                     if ( (cuentaMenorDosMeses(ano, mes, dia)==60 ) ){
                     // System.out.print ( (cuentaMenorDosMeses(ano, mes, dia)==60 ));
                         
                        vector[contadorVector] =contadordentro;
                        
                        contadorVector++;
                        fecha = partes[columna];
                        } 
                       contadordentro++;
            }
          
            br.close();
            
        }
             catch( IOException e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
     
        }   
      
     public String ImprimirVector(){
        String salida ="";
        for( int i = 0; i<vector.length;i++){
            if (vector[i]!=100){
                salida+=vector[i]+",";
            }
        }
            
        return salida ;       
        } 
      
      
      
       public void consultanInvalidos(String ruta ){
         String strinCompleto="";
         try{
            
            for( int j =0 ;j<vector.length&&vector[j]!=100;j++){
           
          strinCompleto= adeherirInformacionContado ( vector[j],getFecha() , 8, ruta   );
            
             rellenoContado(strinCompleto,ruta );    
            } 
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa invalidos " + e );
        }
        } 
      
     
       
       
       
       // canbio de la seguunda fecha
       
       
      public void consultaFechastrueMayorTreinta( String ruta ,int columna){
        int contadordentro=0;
       try {
            FileReader fr = new FileReader ( ruta );
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 
            
            while (    (temporal = br.readLine())  !=null ){ 
                
                String [] partes = temporal.split("\\|");
                
                
                                            // 8
                    String [] datitos = partes[columna].split(",");
    
                     int ano= Integer.parseInt(datitos[0]);
                      int mes= Integer.parseInt( datitos[1]);
                        int dia= Integer.parseInt( datitos[2]);

                     
                     if ( (cuentaMenorDosMeses(ano, mes, dia)==30 ) ||(cuentaMenorDosMeses(ano, mes, dia)==60 ) ||(cuentaMenorDosMeses(ano, mes, dia)==90 ) ){
                     // System.out.print ( (cuentaMenorDosMeses(ano, mes, dia)==60 ));
                         
                       vectorDos[contadorVectorDos] =contadordentro;
                        
                     vectorIntereses [contadorVectorDos]= partes[7];
                       
                       
                       contadorVectorDos++;
                        
                        } 
                       contadordentro++;
            }
          
            br.close();
            
        }
             catch( IOException e ) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa  " + e );
        }
      }
        
       
        public String calculoCantidadParaI ( String monto ){
       String nuevoInteres ="";
       double calcu =Math.round ((Double.parseDouble(monto)  +(Double.parseDouble(monto) * 0.36)/12));
       nuevoInteres=""+calcu;
      return nuevoInteres ;  
        }   
   
                  
    public String imprimirVectorIntereses(){
        String salida ="";
        for( int i = 0; i<vectorIntereses.length;i++){
            if (vectorIntereses[i]!=null){
                salida+=vectorIntereses[i]+",";
            }
        }
     return salida ;       
    }
       
      
      
      public void multiplicandoVector (){
          String salida ="";
        for( int i = 0; i<vectorIntereses.length;i++){
            if (vectorIntereses[i]!=null){
                vectorIntereses[i]=calculoCantidadParaI( vectorIntereses[i]);
            }
        }   
      } 
      
       public void consultanInvalidosDos(String ruta ){
         String strinCompleto="";
         try{
            
            for( int j =0 ;j<vectorDos.length&&vectorDos[j]!=100;j++){
           
          //strinCompleto= adeherirInformacionContado ( vectorDos[j],getFecha() , 8, ruta   );
         strinCompleto= adeherirInformacionContado (vectorDos[j],   vectorIntereses[j], 7,  ruta  );
            
             rellenoContado(strinCompleto,ruta );    
            } 
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(null, " no se puede ejecutar el programa invalidos " + e );
        }
        } 
      
      
       
       
       
       // validacion trabajadores 
       
       
       
       public boolean validacionTrabajadores ( String tipo , String clave ){
        
        boolean bandera = false ;
    
        try {
            FileReader fr = new FileReader ("archivoEmpleadosss.txt");
            BufferedReader br = new BufferedReader ( fr );
            String temporal; 
   
            while ((temporal = br.readLine())  !=null ){
                
                String [] partes = temporal.split("\\|");

                 if( partes[2].equals(tipo)){
               
                        if ( partes [3].equals(clave)){
                         
                        bandera=true;
                     
                         break;
                        }

                    }
         
             }
            
            br.close();
            }catch ( IOException e){
          JOptionPane.showMessageDialog( null,  "no se pudo ejecotar "+ e );
                }
    return bandera ;
    }   
       
                                
  public String vuelto ( String enCuenta ,String  montoAbono  ){
     String vuelt ="0";
    
     double montoA= Double.parseDouble( montoAbono);
     double enCuent = Double.parseDouble(enCuenta);
     
      if(  montoA> enCuent ){
          double vuelto=0;
          while (  montoA>enCuent ){
             montoA--;
              
              vuelto++;    
          }
          vuelt=""+vuelto;
      }
      
      
      return vuelt;
    }    


//  solo se abona esta cantidad   
    public String abono (String  enCuenta ,String montoAbono  ){
    String Abono="0";
          
     double montoA= Double.parseDouble( montoAbono);
     double enCuent = Double.parseDouble(enCuenta);
        Abono=""+ montoA;
        if(  montoA> enCuent ){
          
          while (  montoA>enCuent ){
             montoA--;
              
          }
         Abono=""+montoA;
        }
        
     return Abono;  
    }
    
    
    
    
    public boolean banderaValorMayor ( String monto ){
        boolean banderaSalida = false ;
       double valor =  Double.parseDouble(monto);
     if(valor >0 ){
        return true ; 
        }
       return banderaSalida ;
    }
      
    
    
    public void guardarProbehedores ( Probehedores probehedor ){
        try {
            
            FileWriter archivoFile = new FileWriter ("archivoProbehedores.txt", true );
            BufferedWriter bufferEscritor = new BufferedWriter(archivoFile );
            PrintWriter escritor = new PrintWriter( bufferEscritor);
          
            escritor.print(probehedor.getNombre());
            escritor.print("|"+probehedor.getCedulajuridica());
            escritor.print("|"+probehedor.getTelefono());
            escritor.println("|"+probehedor.getDireccion());
            
            escritor.close ();
        
        }catch(IOException e ){
            JOptionPane.showMessageDialog ( null, " lo sentimos GUARDAR PROBEHEDORES "+ e );
        }
    }
}