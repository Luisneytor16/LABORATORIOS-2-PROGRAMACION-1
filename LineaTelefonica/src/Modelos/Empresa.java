/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

/**
 *
 * @author luisd
 */
public class Empresa {
    
    //Atributos de la empresa
    private LineaT linea1;
    private LineaT linea2;
    
    //Metodo para inicializar los atributos de la empresa
    public void inicializar(){
        linea1 = new LineaT();
        linea1.inicializar();
        
        linea2 = new LineaT();
        linea2.inicializar();
    }
    
    //Metodos GET & SET
    public void agregarLlamadasLocalesLinea1(int minutos){
        linea1.agregarLlamadasLocales(minutos);
    }
    
    public void agregarLlamadasLocalesLinea2(int minutos){
        linea2.agregarLlamadasLocales(minutos);
    }
    
    public void agregarLlamadasInternacionalesLinea1(int minutos){
        linea1.agregarLlamdasInternacionales(minutos);
    }
    
    public void agregarLlamadasInternacionalesLinea2(int minutos){
        linea2.agregarLlamdasInternacionales(minutos);
    }
    
    public void agregarLlamadasCelularLinea1(int minutos){
        linea1.agregarLlamadasCelular(minutos);
    }
    
    public void agregarLlamadasCelularLinea2(int minutos){
        linea2.agregarLlamadasCelular(minutos);
    }
    
    public int getTotalLlamadas(){
        return linea1.getNumeroLlamadas() + linea2.getNumeroLlamadas();
    }
    
    public int getTotalMinutos(){
        return linea1.getNumeroMinutos() + linea2.getNumeroMinutos();
    }
    
    public double getTotalCosto(){
        return linea1.getCostoLlamadas()+ linea2.getCostoLlamadas();
    }
    
    //Metodo para calcular el costo promedio
    public double getCostoPromedio(){
        double promedio = getTotalCosto() / getTotalMinutos();
        return promedio;
    }
    
    //Metodos para devolver la linea telefonica
    public LineaT getLinea1(){
        return linea1;
    }
    public LineaT getLinea2(){
        return linea2;
    }
     //Metodo para reiniciar la linea telefonica
    public void reiniciar(){
        inicializar();
    }
    

}
