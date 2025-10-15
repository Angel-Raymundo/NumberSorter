package com.practica.numerosOrdenados;

import java.util.ArrayList;
import java.util.Collections;

public class Ordenar {
    ArrayList<Integer> numeros = new ArrayList<>();

    public String Ordenar(String num1, String num2, String num3, String num4, String num5) {
        this.Convertir(num1, num2, num3, num4, num5);

        Collections.sort(numeros);

        
        return "Números ordenados: " + numeros.toString();
    }

    private void Convertir(String num1, String num2, String num3, String num4, String num5) {
        numeros.clear(); 

        numeros.add(Integer.parseInt(num1));
        numeros.add(Integer.parseInt(num2));
        numeros.add(Integer.parseInt(num3));
        numeros.add(Integer.parseInt(num4));
        numeros.add(Integer.parseInt(num5));
    }
}
