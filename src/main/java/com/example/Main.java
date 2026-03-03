package com.example;

public class Main {
    public static void main(String[] args) {

        //  Variables y Tipos 
        VariablesYConstantes.demostrarDeclaracionYAsignacion();
        VariablesYConstantes.demostrarConstantes();
        TiposDeDatosPrimitivos.demostrarEnteros();
        TiposDeDatosPrimitivos.demostrarDecimales();
        ConversionDeTipos.demostrarCastingImplicito();
        Operadores.demostrarAritmeticos();
        EstructurasCondicionales.ejemploIf();

        //  Estructuras de Repetición 
       
        EstructurasDeRepeticion.ejemploForClasico(); 

        //  Métodos Estáticos 
        
        MetodosEstaticosSimples.ejemploDeclaracionLlamada();
        MetodosEstaticosSimples.ejemploPasoParametros();
        MetodosEstaticosSimples.ejemploRetornoValores();

        //  Arreglos 
        ArreglosUnidimensionales.recorrerConForEach();
        ArreglosBidimensionales.recorrerMatriz();

        // Cadenas 
        ManipulacionCadenas.demostrarMetodosUtiles();

        //  Excepciones 
        ManejoBasicoExcepciones.ejemploTryCatchDivision();
    }
}