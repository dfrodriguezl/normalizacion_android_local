package co.gov.dane.interpretacindireccionesdane.normalizador;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import co.gov.dane.interpretacindireccionesdane.normalizador.*;

public class GeneradorSugerencias {
    
    public GeneradorSugerencias(){
        
    }

    /**
     * Genera 7 sugerencias basadas en la direcci�n de entrada y el valor de posici�n.
     *
     * @param direccion Direccion de entrada.
     * @param posicion Posici�n utilizada para generar las sugerencias.
     * @return Lista de 7 sugerencias generadas.
     */
public List<String> generarSugerencias(Direccion direccion, int posicion) {
    List<String> sugerencias = new ArrayList<>();
     Random random = new Random();
    // Mapa de equivalencias de abreviaciones a palabras completas
    Map<String, String> equivalencias = new HashMap<>();
    equivalencias.put("AU", "AUTOPISTA");
    equivalencias.put("AC", "AVENIDA CALLE");
    equivalencias.put("AK", "AVENIDA CARRERA");
    equivalencias.put("CL", "CALLE");
    equivalencias.put("KR", "CARRERA");
    equivalencias.put("DG", "DIAGONAL");
    equivalencias.put("TV", "TRANSVERSAL");
    equivalencias.put("AV", "AVENIDA");
    equivalencias.put("CR", "CIRCULAR");

    switch (posicion) {
        case 0:
            // Sugerencias para la primera parte (tipo de v�a) usando abreviaciones
            sugerencias.add("AU");
            sugerencias.add("AC");
            sugerencias.add("AK");
            sugerencias.add("CL");
            sugerencias.add("KR");
            sugerencias.add("DG");
            sugerencias.add("TV");
            sugerencias.add("AV");
            sugerencias.add("CR");
            break;

        case 1:
            // Sugerencias para la segunda parte (n�mero de v�a)
            String textoEntrada = direccion.getDireccionOriginal();
            Set<Integer> numerosGenerados = new HashSet<>();
           
            while (sugerencias.size() < 5) {
                int numero = random.nextInt(99) + 1; // Genera un n�mero entre 1 y 99
                if (!numerosGenerados.contains(numero)) {
                    sugerencias.add(textoEntrada + " " + String.format("%02d", numero)); // Formato con dos d�gitos
                    numerosGenerados.add(numero);
                }
            }
            break;

        case 2:
            // Sugerencias para la tercera parte (letras)
            textoEntrada = direccion.getDireccionOriginal();
            for (char letra = 'A'; letra <= 'Z'; letra++) {
                sugerencias.add(textoEntrada + " " + letra);
                if (sugerencias.size() >= 7) { // Limita a 7 sugerencias
                    break;
                }
            }
            break;
            
            
        case 3:
            // En la posici�n 3, primero a�adimos "BIS" y luego 4 n�meros aleatorios
            textoEntrada = direccion.getDireccionOriginal();
            sugerencias.add(textoEntrada + " BIS");  // La primera opci�n es "BIS"
            Set<Integer> numerosGenerados4 = new HashSet<>();
            while (sugerencias.size() < 5) {
                int numero = random.nextInt(99) + 1; // Genera un n�mero entre 1 y 99
                if (!numerosGenerados4.contains(numero)) {
                    sugerencias.add(textoEntrada + " " + String.format("%02d", numero)); // Formato con dos d�gitos
                    numerosGenerados4.add(numero);
                }
            }
            break;

        case 4:
            // Sugerencias para la cuarta parte (mezcla de letras y n�meros)
            textoEntrada = direccion.getDireccionOriginal();

            Set<Integer> numerosGenerados41 = new HashSet<>();
            int sugerenciasConNumeros = 0;
            int sugerenciasConLetras = 0;

            // Primero generamos 3 sugerencias con n�meros aleatorios
            while (sugerenciasConNumeros < 3) {
                int numero = random.nextInt(99) + 1; // Genera un n�mero entre 1 y 99
                if (!numerosGenerados41.contains(numero)) {
                    sugerencias.add(textoEntrada + " " + String.format("%02d", numero)); // Formato con dos d�gitos
                    numerosGenerados41.add(numero);
                    sugerenciasConNumeros++;
                }
            }

            // Ahora generamos 4 sugerencias con letras
            for (char letra = 'A'; letra <= 'Z' && sugerenciasConLetras < 4; letra++) {
                sugerencias.add(textoEntrada + " " + letra);
                sugerenciasConLetras++;
            }

            break; 
            
        case 5:
    // Sugerencias para la quinta parte (cuadrantes)
    textoEntrada = direccion.getDireccionOriginal();
    String[] cuadrantes = {"SUR", "NORTE", "ESTE", "OESTE"};
    
    // Generamos 5 sugerencias con los cuadrantes
    for (String cuadrante : cuadrantes) {
        sugerencias.add(textoEntrada + " " + cuadrante);
        if (sugerencias.size() >= 5) { // Limita a 5 sugerencias
            break;
        }
    }
    break;

    case 6:
        // Sugerencias para la sexta parte (cuadrantes)
        textoEntrada = direccion.getDireccionOriginal();
        cuadrantes = new String[]{"SUR", "NORTE", "ESTE", "OESTE"};

        // Generamos 5 sugerencias con los cuadrantes
        for (String cuadrante : cuadrantes) {
            sugerencias.add(textoEntrada + " " + cuadrante);
            if (sugerencias.size() >= 5) { // Limita a 5 sugerencias
                break;
            }
        }
    break;
     
    case 7:
    // Sugerencias para la s�ptima parte (n�meros aleatorios)
    textoEntrada = direccion.getDireccionOriginal();
    Set<Integer> numerosGenerados7 = new HashSet<>();
    
    while (sugerencias.size() < 5) {
        int numero = random.nextInt(99) + 1; // Genera un n�mero entre 1 y 99
        if (!numerosGenerados7.contains(numero)) {
            sugerencias.add(textoEntrada + " " + String.format("%02d", numero)); // Formato con dos d�gitos
            numerosGenerados7.add(numero);
        }
    }
    break;
    
    case 8:
    // Sugerencias para la octava parte (mitad letras, mitad n�meros aleatorios)
    textoEntrada = direccion.getDireccionOriginal();
    int cantidadLetras = 0;  // Mitad de las sugerencias ser�n letras
    int cantidadNumeros = 5; // Mitad de las sugerencias ser�n n�meros
    
    // Generar letras
    for (char letra = 'A'; letra < 'A' + cantidadLetras; letra++) {
        sugerencias.add(textoEntrada + " " + letra);
    }
    
    // Generar n�meros aleatorios
    Set<Integer> numerosGenerados8 = new HashSet<>();
    while (sugerencias.size() < cantidadLetras + cantidadNumeros) {
        int numero = random.nextInt(99) + 1; // Genera un n�mero entre 1 y 99
        if (!numerosGenerados8.contains(numero)) {
            sugerencias.add(textoEntrada + " " + String.format("%02d", numero)); // Formato con dos d�gitos
            numerosGenerados8.add(numero);
        }
    }
    break;
    
    case 9:
    // Sugerencias para la novena parte (BIS y n�meros aleatorios)
    textoEntrada = direccion.getDireccionOriginal();
    
    // Primero, a�adimos "BIS"
    sugerencias.add(textoEntrada + " BIS");
    
    // Luego, generamos 4 n�meros aleatorios
    Set<Integer> numerosGenerados9 = new HashSet<>();
    while (sugerencias.size() < 5) {
        int numero = random.nextInt(99) + 1; // Genera un n�mero entre 1 y 99
        if (!numerosGenerados9.contains(numero)) {
            sugerencias.add(textoEntrada + " " + String.format("%02d", numero)); // Formato con dos d�gitos
            numerosGenerados9.add(numero);
        }
    }
    break;
    
    case 10:
    // Sugerencias para la d�cima parte (letras y n�meros aleatorios)
    textoEntrada = direccion.getDireccionOriginal();
    
    // Generamos 2 sugerencias con letras
    for (char letra = 'A'; letra <= 'Z' && sugerencias.size() < 2; letra++) {
        sugerencias.add(textoEntrada + " " + letra);
    }
    
    // Generamos 3 n�meros aleatorios
    Set<Integer> numerosGenerados10 = new HashSet<>();
    while (sugerencias.size() < 5) {
        int numero = random.nextInt(99) + 1; // Genera un n�mero entre 1 y 99
        if (!numerosGenerados10.contains(numero)) {
            sugerencias.add(textoEntrada + " " + String.format("%02d", numero)); // Formato con dos d�gitos
            numerosGenerados10.add(numero);
        }
    }
    break;
    
    case 11:
    // Sugerencias para la parte 11 (cuadrantes)
    textoEntrada = direccion.getDireccionOriginal();
    
    // Agregar los cuadrantes b�sicos
    sugerencias.add(textoEntrada + " SUR");
    sugerencias.add(textoEntrada + " NORTE");
    sugerencias.add(textoEntrada + " ESTE");
    sugerencias.add(textoEntrada + " OESTE");
    
    // Si necesitas m�s variaciones, puedes agregar combinaciones como 'SUROESTE', 'NORESTE', etc.
    sugerencias.add(textoEntrada + " SUROESTE");
    sugerencias.add(textoEntrada + " NORESTE");
    sugerencias.add(textoEntrada + " SURESTE");
    sugerencias.add(textoEntrada + " NOROESTE");
    
    // Limitar a 7 sugerencias, si necesitas exactamente 7
    if (sugerencias.size() > 7) {
        sugerencias = sugerencias.subList(0, 7);
    }
    break;
    
    case 13:
    // No hay sugerencias para esta posici�n
    break;
            
        default:
            sugerencias.add("Posicion no soportada");
            break;
    }

    // Ahora convertir las abreviaciones a palabras completas al final
    List<String> sugerenciasFinales = new ArrayList<>();
    for (String sugerencia : sugerencias) {
        // Dividimos la sugerencia en partes por espacio
        String[] partes = sugerencia.split(" ");
        StringBuilder sugerenciaCompleta = new StringBuilder();

        // Reemplazamos cada parte que sea una abreviaci�n por su forma completa
        for (String parte : partes) {
            if (equivalencias.containsKey(parte)) {
                sugerenciaCompleta.append(equivalencias.get(parte)).append(" "); // Reemplazar por la palabra completa
            } else {
                sugerenciaCompleta.append(parte).append(" "); // Si no es abreviaci�n, a�adir tal cual
            }
        }

        // Agregar la sugerencia procesada, eliminando el espacio extra al final
        sugerenciasFinales.add(sugerenciaCompleta.toString().trim());
    }

    return sugerenciasFinales;
}
     
    public void imprimirSugerencias(List<String> sugerencias) {
        if (sugerencias == null || sugerencias.isEmpty()) {
            System.out.println("No hay sugerencias disponibles.");
            return;
        }

        System.out.println("Sugerencias generadas:");
        for (int i = 0; i < sugerencias.size(); i++) {
            System.out.println((i + 1) + ". " + sugerencias.get(i));
        }
    }

    
}