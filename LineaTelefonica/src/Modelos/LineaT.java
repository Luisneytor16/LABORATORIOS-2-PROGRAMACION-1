/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

/**
 *
 * @author luisd
 */
public class LineaT {
    
    //Atributos de la clase
    private int numeroLlamadas;
    private int numeroMinutos;
    private double costoLlamadas;
    
    //Metodo de inicializado
    public void inicializar(){
        numeroLlamadas = 0;
        numeroMinutos = 0;
        costoLlamadas = 0;
    }
    
    
    //Metodos GET & SET
    public int getNumeroMinutos(){
        return numeroMinutos;
    }
    
      public int getNumeroLlamadas(){
        return numeroLlamadas;
    }
      
       public double getCostoLlamadas(){
       return costoLlamadas;
    }
       
    //Metodo para agregar las llamadas locales
       public void agregarLlamadasLocales(int minutos){
           costoLlamadas += minutos * 10;
           numeroLlamadas++;
           numeroMinutos += minutos;
       }
       
    //Metodo para agregar las llamadas internacionales
       public void agregarLlamdasInternacionales(int minutos){
           costoLlamadas += minutos * 120;
           numeroLlamadas++;
           numeroMinutos += minutos;
       }
       
    //Metodo para agregar las llamadas Celulares
       public void agregarLlamadasCelular(int minutos){
           costoLlamadas += minutos * 75;
           numeroLlamadas++;
           numeroMinutos += minutos;
       }
}
