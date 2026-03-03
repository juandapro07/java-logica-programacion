package com.example;

public class ManipulacionCadenas {

    public static void demostrarConcatenacion() {
        String texto1 = "Hola";
        String texto2 = " Mundo";
        String resultado1 = texto1 + texto2;
        String resultado2 = texto1.concat(texto2);
        System.out.println(resultado1);
    }

    public static void demostrarMetodosUtiles() {
        String cadena = "  Hola Java  ";
        
        System.out.println(cadena.length());
        System.out.println(cadena.charAt(2));
        System.out.println(cadena.substring(2, 6));
        System.out.println(cadena.toUpperCase());
        System.out.println(cadena.toLowerCase());
        System.out.println(cadena.trim());
        System.out.println(cadena.equals("Hola"));
        System.out.println(cadena.equalsIgnoreCase("  hola java  "));
        System.out.println(cadena.contains("Java"));
        System.out.println(cadena.startsWith(" "));
        System.out.println(cadena.endsWith(" "));
    }

    public static void demostrarInmutabilidad() {
        String s = "Original";
        s.concat(" Modificado"); 
        System.out.println("Valor tras concat sin asignar: " + s);
        
        s = s.concat(" Modificado");
        System.out.println("Valor tras reasignar: " + s);
    }

    public static void usarStringBuilder() {
        StringBuilder sb = new StringBuilder("Base");
        sb.append(" agregada");
        sb.append(" eficientemente");
        String resultado = sb.toString();
        System.out.println(resultado);
    }
}