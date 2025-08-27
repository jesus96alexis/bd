package com.primos.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class primosservices {
	 public List<Integer> filtrarPrimos(String numeros) {
	        String[] partes = numeros.split(","); //  .split(",") es un método que se usa en programación 
	        //para dividir una cadena de texto en una lista de subcadenas, utilizando la coma (,) 
	        List<Integer> primos = new ArrayList<>();

	        for (String parte : partes) {
	            try {
	                int numero = Integer.parseInt(parte.trim());//n Java, .trim() es un método de la clase String que se utiliza
	                //para eliminar los espacios en blanco
	                if (esPrimo(numero)) {
	                    primos.add(numero);
	                }
	            } catch (NumberFormatException e) {
	                // Ignorar entradas no numéricas
	            }
	        }

	        return primos;
	    }

	    private boolean esPrimo(int n) {
	        if (n <= 1) return false;
	        if (n == 2) return true;
	        if (n % 2 == 0) return false;

	        for (int i = 3; i <= Math.sqrt(n); i += 2) {
	            if (n % i == 0) return false;
	        }

	        return true;
	    }
}
