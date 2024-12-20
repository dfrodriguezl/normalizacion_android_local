package co.gov.dane.interpretacindireccionesdane.normalizador;

import java.util.regex.*;
import java.util.*;

public class Normalizador {


    public Direccion normalizarDireccion(String direccionE){
        
        if (direccionE == null || direccionE.trim().isEmpty()) {
            return new Direccion();
        }

        // Paso 1: Leer Direcci�n.
        String direccion = direccionE.trim();
        System.out.println("Direccion entrada db:normalizarDireccion: " + direccion);

        // Paso 2: Limpiar Direcci�n.
        String direccionLimpia = LimpiadorDirecciones.limpiar(direccion);
        
        EquivalenciaDireccion eqDir = new EquivalenciaDireccion();
        
        System.out.println("Direcci�n Limpieza caracteres:normalizarDireccion: " + direccionLimpia);

        
               
        // Paso 3: Cambiar primero el complemento para quitar complemento.
        String direccionRCuadrante = eqDir.reemplazoNomenclatura(direccionLimpia);
        String direccionConComplemento = eqDir.reemplazoNomenclatura(direccionRCuadrante);
        String direccionAnalisis = eqDir.reemplazoVia(direccionConComplemento)+" ";

        // Clasificar caso de normalizaci�n para la direcci�n domiciliaria.
        if (direccionAnalisis.matches("^(?:AU|AC|AK|CL|KR|DG|TV|AV)(?:\\s+|\\d+).*")) {
            String direccionSeparada = eqDir.quitarComplemento(direccionConComplemento);
            String direccionRemTipoVia = eqDir.reemplazoVia(direccionSeparada);

            Direccion direccionNormalizada = analizarDireccionDomiciliaria(direccionRemTipoVia);
            System.out.println("Entrada: " + direccion + "** Salida: " + direccionNormalizada.getDireccionNormalizada());
            return direccionNormalizada;
        }

        // Clasificar caso de normalizaci�n para la direcci�n rural.
        if (direccionAnalisis.matches("^(?:VDA|CORREGUIMIENTO|MUNICIPIO)(?:\\s+|\\d+).*")) {
            Direccion dirRuralNormalizada = new Direccion();
            dirRuralNormalizada.setDireccionNormalizada(direccionConComplemento);
            dirRuralNormalizada.setTipo("rural");
            dirRuralNormalizada.setComplemento("");
            return dirRuralNormalizada;
        }

        // Clasificar caso de normalizaci�n para la direcci�n at�pica.
        if (direccionAnalisis.matches("^(?:BR|LC|MZ|BQ|CO|ET|AP|UN|PI)(?:\\s+|\\d+).*") &&
                !direccionAnalisis.matches("^(?:AU|AC|AK|CL|KR|DG|TV|AV)(?:\\s+|\\d+).*")) {
            Direccion dirAtipicaNormalizada = new Direccion();
            dirAtipicaNormalizada.setDireccionNormalizada(direccionConComplemento);
            dirAtipicaNormalizada.setTipo("atipica");
            dirAtipicaNormalizada.setComplemento("");
            return dirAtipicaNormalizada;
        }

        // Caso por defecto: direcci�n no traducible.
        System.out.println("No pertenece a ning�n caso de normalizaci�n");
        Direccion dirObjSalida = new Direccion();
        dirObjSalida.setDireccionNormalizada(direccionE);
        dirObjSalida.setTipo("Direcci�n no traducible");
        return dirObjSalida;
        
    }
    
    
    
    public Direccion analizarDireccionDomiciliaria(String direccionE) {
// Crear el objeto de salida
    Direccion direccionSalida = new Direccion();
    
    String tipoVia = null;
    String numeroVia = null;
    String letraNVia= null;
    String tipoViaBIS =null;
    String letraTVBIS=null;
    String numeroViaG = null;
    String letraNViaG = null;
    String tipoViaExtra = null;
    String letraCuadranteVia = null;
    String generadoraBISG = null;
    String letraTVBISG = null;
    String letraCuadranteViaG = null;
    String numeroPlaca =null;
    String complemento =null;
    String letraCuadrantePlaca = null;
    int posicion =0;
    
    LimpiadorDirecciones limpiador= new LimpiadorDirecciones();

    String direccionEntrada = direccionE;
    // Guardar la direcci�n original
    direccionSalida.setDireccionOriginal(direccionEntrada);

    // Via Principal
    
    Pattern pattern = Pattern.compile("^AU|^AC|^AK|^CL|^KR|^DG|^TV|^AV");
    Matcher matcher = pattern.matcher(direccionEntrada);
    
    if (matcher.find()) {
    tipoVia = matcher.group();
    direccionSalida.setTipoVia(tipoVia);
    }
    
    Pattern pattern1 = Pattern.compile("^AU|^AC|^AK|^CL|^KR|^DG|^TV|^AV");
    String[] partes = pattern1.split(direccionEntrada, 2); // Limitamos a 2 partes para solo dividir una vez.
    String restanteDireccion = (partes.length > 1) ? partes[1].trim() : "";
    posicion =1;
    restanteDireccion = limpiador.limpiar(restanteDireccion);
    
    // N�mero de Via
    
    Pattern patternNumero = Pattern.compile("^\\d+");
    Matcher matcherNumero = patternNumero.matcher(restanteDireccion);

    if (matcherNumero.find()) {
        // Extraer el n�mero inicial
        int numeroTemporal = Integer.parseInt(matcherNumero.group());
        numeroVia = Integer.toString(numeroTemporal);

        // Obtener el resto de la cadena despu�s del n�mero
        restanteDireccion = restanteDireccion.substring(matcherNumero.end()).trim();

        // Limpiar el resto de la direcci�n
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);
        posicion =2;
        // Opcional: Registro para pruebas
        System.out.println("***NUMERO VIA**" + numeroVia);
    }

   
    // Letra de Via
    Pattern patternLetra = Pattern.compile("\\b^[A-Z]\\b");
    Pattern patternExclusiones = Pattern.compile("^BIS|^SUR|^NORTE|^ESTE|^OESTE");

    Matcher matcherLetra = patternLetra.matcher(restanteDireccion);
    Matcher matcherExclusiones = patternExclusiones.matcher(restanteDireccion);

    if (matcherLetra.find() && !matcherExclusiones.find()) {
        // Extraer la letra de la v�a
        letraNVia = matcherLetra.group();

        // Obtener el resto de la cadena despu�s de la letra
        restanteDireccion = restanteDireccion.substring(matcherLetra.end()).trim();

        // Limpiar el resto de la direcci�n
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);
        posicion =3;
        // Opcional: Registro para pruebas
        System.out.println("***LETRA VIA**" + letraNVia);
        System.out.println("**RESTANTE2***" + restanteDireccion);
    }


    // Caso BIS
    
    // Verificar si contiene "BIS"
    Pattern patternBIS = Pattern.compile("^BIS");
    Matcher matcherBIS = patternBIS.matcher(restanteDireccion);
    if (matcherBIS.find()) {
        // Tiene BIS
        tipoViaBIS = restanteDireccion.substring(0, matcherBIS.end());
        restanteDireccion = restanteDireccion.substring(matcherBIS.end()).trim();
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);
        posicion =4;
        
        // Verificar si tiene letra BIS
        Pattern patternLetraBIS = Pattern.compile("^\\b[A-Z](?:\\s*[A-Z]|\\d\\b|\\b\\d)?\\b");
        Matcher matcherLetraBIS = patternLetraBIS.matcher(restanteDireccion);
        if (matcherLetraBIS.find() && !restanteDireccion.matches("^(SUR|NORTE|ESTE|OESTE)")) {
            letraTVBIS = restanteDireccion.substring(0, matcherLetraBIS.end());
            restanteDireccion = restanteDireccion.substring(matcherLetraBIS.end()).trim();
            restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);
            posicion =5;
            // Consola de depuraci�n
            // System.out.println("***LETRA BIS**" + letraTVBIS);
            // System.out.println("**RESTANTE LETRA BIS***" + restanteDireccion);
        }

        // Consola de depuraci�n
        // System.out.println("***TIENE BIS**" + tipoViaBIS);
        // System.out.println("**RESTANTE SIN BIS***" + restanteDireccion);
    }

    
    //A veces trae este extra 
    // Expresi�n regular para verificar coincidencias con los valores de tipo de v�a
    Pattern patternTipoViaExtra = Pattern.compile("\\b^(AU|AC|AK|CL|KR|DG|TV|AV)\\b");
    Matcher matcherTipoViaExtra = patternTipoViaExtra.matcher(restanteDireccion);

    if (matcherTipoViaExtra.find()) {
        // Coincidencia encontrada, extraer el tipo de v�a
        tipoViaExtra = restanteDireccion.substring(matcherTipoViaExtra.start(), matcherTipoViaExtra.end());

        // Dividir la cadena en el punto donde se encuentra el tipo de v�a
        restanteDireccion = restanteDireccion.substring(matcherTipoViaExtra.end()).trim();

        posicion =6;
        // Limpiar el resto de la direcci�n
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);

        // Consola de depuraci�n
        // System.out.println("***TIPO VIA EXTRA**" + tipoViaExtra);
        // System.out.println("**RESTANTE DIRECCION SIN TIPO VIA EXTRA***" + restanteDireccion);
    }

    

    // Cuadrante via principal 
    // Expresi�n regular para verificar coincidencias con los cuadrantes
Pattern patternCuadrante = Pattern.compile("^(SUR|NORTE|ESTE|OESTE|\\bS\\b|\\bN\\b|\\bE\\b|\\bW\\b|^NE|^SE|^NO|^SO)");
Matcher matcherCuadrante = patternCuadrante.matcher(restanteDireccion);

if (matcherCuadrante.find()) {
    letraCuadranteVia = "";

    String letraCuadranteViaP1 = "";
    if (restanteDireccion.matches("^(SUR|\\bS\\b|^SU|^SUD)")) {
        letraCuadranteViaP1 = "SUR";
    }
    if (restanteDireccion.matches("^(NORTE|\\bN\\b|^NRT|^NTE)")) {
        letraCuadranteViaP1 = "NORTE";
    }

    // Verificar y actualizar restanteDireccion despu�s de encontrar SUR o NORTE
    if (restanteDireccion.matches("^(SUR|NORTE|N|S)")) {
        restanteDireccion = restanteDireccion.replaceFirst("^(SUR|NORTE|N|S)", "").trim();
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);
    }

    String letraCuadranteViaP2 = "";
    if (restanteDireccion.matches("^(ESTE|\\bE\\b|^ETE|^EST|^ESO)")) {
        letraCuadranteViaP2 = "ESTE";
    }
    if (restanteDireccion.matches("^(OESTE|\\bW\\b|\\bO\\b|^OES|^OESO|^OTE)")) {
        letraCuadranteViaP2 = "OESTE";
    }

    letraCuadranteVia = letraCuadranteViaP1 + " " + letraCuadranteViaP2;

    // Volver a actualizar restanteDireccion despu�s de cuadrantes
    if (restanteDireccion.matches("^(SUR|NORTE|ESTE|OESTE|N|S|E|W|NE|SE|NO|SO)")) {
        restanteDireccion = restanteDireccion.replaceFirst("^(SUR|NORTE|ESTE|OESTE|N|S|E|W|NE|SE|NO|SO)", "").trim();
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);
        posicion =7;
    }

    // Consola de depuraci�n
    // System.out.println("***CUADRANTE VIA PRINCIPAL**" + letraCuadranteVia);
    // System.out.println("**RESTANTE CVP***" + restanteDireccion);
}

    

    // Via Generadora
    // Expresi�n regular para verificar si comienza con un n�mero
    Pattern patternNumero2 = Pattern.compile("^\\d+");
    Matcher matcherNumero2 = patternNumero2.matcher(restanteDireccion);

    if (matcherNumero2.find()) {
        // Obtener el n�mero temporal y convertirlo a entero
        int numerotemporalvg = Integer.parseInt(matcherNumero2.group());
        numeroViaG = Integer.toString(numerotemporalvg);

        // Eliminar el n�mero de la direcci�n
        restanteDireccion = restanteDireccion.replaceFirst("^\\d+", "").trim();
        posicion =8;
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);

    // Consola de depuraci�n
    // System.out.println("***NUMERO VIA GENERADORA**" + numeroViaG);
    }


    // Letra Via Generadora
   // Expresi�n regular para verificar si comienza con una letra may�scula
    Pattern patternLetra2 = Pattern.compile("^[A-Z]");
    Matcher matcherLetra2 = patternLetra2.matcher(restanteDireccion);

    if (matcherLetra.find() && !restanteDireccion.matches("^BIS|^SUR|^NORTE|^ESTE|^OESTE")) {
        // Obtener la letra de la v�a generadora
        letraNViaG = matcherLetra2.group();

        // Eliminar la letra de la direcci�n
        restanteDireccion = restanteDireccion.replaceFirst("^[A-Z]", "").trim();
        posicion =9;
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);

        // Consola de depuraci�n
        // System.out.println("***LETRA VIA GENERADORA**" + letraNViaG);
        // System.out.println("**RESTANTE2***" + restanteDireccion);
    }


    // Caso BIS Generadora
   // Expresi�n regular para verificar si comienza con "BIS"
    Pattern patternBIS2 = Pattern.compile("^BIS");
    Matcher matcherBIS2 = patternBIS2.matcher(restanteDireccion);

    if (matcherBIS.find()) {
        // Tiene BIS
        generadoraBISG = matcherBIS2.group();

        // Eliminar "BIS" de la direcci�n
        restanteDireccion = restanteDireccion.replaceFirst("^BIS", "").trim();
        posicion =10;
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);

        // Consola de depuraci�n
        // System.out.println("***TIENE BIS GENERADORA**" + generadoraBISG);
        // System.out.println("**RESTANTE SIN BIS GENERADORA***" + restanteDireccion);

        // Tiene letra BIS
        Pattern patternLetraTVBISG = Pattern.compile("^\\b[A-Z](?:\\s*[A-Z]|\\d\\b|\\b\\d)?\\b");
        Matcher matcherLetraTVBISG = patternLetraTVBISG.matcher(restanteDireccion);

        if (matcherLetraTVBISG.find() && !restanteDireccion.matches("^SUR|^NORTE|^ESTE|^OESTE")) {
            // Obtener la letra de la v�a BIS
            letraTVBISG = matcherLetraTVBISG.group();

            // Eliminar la letra de la direcci�n
            restanteDireccion = restanteDireccion.replaceFirst("^\\b[A-Z](?:\\s*[A-Z]|\\d\\b|\\b\\d)?\\b", "").trim();
            posicion =11;
            restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);

            // Consola de depuraci�n
            // System.out.println("***LETRA BIS GENERADORA**" + letraTVBISG);
            // System.out.println("**RESTANTE LETRA BIS GENERADORA***" + restanteDireccion);
        }
    }


    // Cuadrante Via Generadora
    // Expresi�n regular para detectar cuadrante (direcciones cardinales y diagonales)
Pattern patternCuadrante2 = Pattern.compile("^SUR|^NORTE|^ESTE|^OESTE|\\b^N\\b|\\b^S\\b|\\b^E\\b|\\b^W\\b|\\b^O\\b|^NE|^SE|^NO|^SO");
Matcher matcherCuadrante2 = patternCuadrante2.matcher(restanteDireccion);

    if (matcherCuadrante2.find()) {
        letraCuadranteViaG = "";

        // Primer parte del cuadrante (Norte/Sudeste)
        String letraCuadranteViaGP1 = "";
        Pattern patternP1 = Pattern.compile("^SUR|^S|^SU|^SUD");
        Matcher matcherP1 = patternP1.matcher(restanteDireccion);
        if (matcherP1.find()) {
            letraCuadranteViaGP1 = "SUR";
        }

        Pattern patternP2 = Pattern.compile("^NORTE|^N|^NRT|^NTE");
        Matcher matcherP2 = patternP2.matcher(restanteDireccion);
        if (matcherP2.find()) {
            letraCuadranteViaGP1 = "NORTE";
        }

        // Eliminamos la parte de cuadrante de la direcci�n
        if (restanteDireccion.matches("^SUR|^NORTE|^N|^S")) {
            restanteDireccion = restanteDireccion.replaceFirst("^SUR|^NORTE|^N|^S", "").trim();
            restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);
        }

        // Segunda parte del cuadrante (Este/Oeste)
        String letraCuadranteViaGP2 = "";
        Pattern patternP3 = Pattern.compile("^ESTE|^E|^ETE|^EST|^ESO");
        Matcher matcherP3 = patternP3.matcher(restanteDireccion);
        if (matcherP3.find()) {
            letraCuadranteViaGP2 = "ESTE";
        }

        Pattern patternP4 = Pattern.compile("^OESTE|^W|^O|^OES|^OESO|^OTE");
        Matcher matcherP4 = patternP4.matcher(restanteDireccion);
        if (matcherP4.find()) {
            letraCuadranteViaGP2 = "OESTE";
        }

        // Combinamos las partes del cuadrante
        letraCuadranteViaG = letraCuadranteViaGP1 + " " + letraCuadranteViaGP2;

        // Eliminamos la parte del cuadrante de la direcci�n
        if (restanteDireccion.matches("^SUR|^NORTE|^ESTE|^OESTE|^N|^S|^E|^W|^NE|^SE|^NO|^SO")) {
            restanteDireccion = restanteDireccion.replaceFirst("^SUR|^NORTE|^ESTE|^OESTE|^N|^S|^E|^W|^NE|^SE|^NO|^SO", "").trim();
            posicion = 12;
            restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);
        }

        // Consola de depuraci�n
        // System.out.println("***CUADRANTE VIA PRINCIPAL**" + letraCuadranteViaG);
        // System.out.println("**RESTANTE CVP***" + restanteDireccion);
    }

    
    //Numero placa 
    // Expresi�n regular para detectar n�mero
    Pattern patronNumero3 = Pattern.compile("^\\d+");
    Matcher matcherNumero3 = patronNumero3.matcher(restanteDireccion);

    if (matcherNumero3.find()) {
        numeroPlaca = matcherNumero3.group();
        restanteDireccion = restanteDireccion.replaceFirst("^\\d+", "").trim();
        posicion = 13;
        restanteDireccion = LimpiadorDirecciones.limpiar(restanteDireccion);

        // Consola de depuraci�n
        // System.out.println("***NUMERO PLACA**" + numeroPlaca);
    }

    // Asignaci�n del complemento
    complemento = restanteDireccion;


    
    // Complemento (lo que queda despu�s de procesar la direcci�n)
    letraCuadrantePlaca = "";

        // Expresi�n regular para detectar cuadrantes (direcci�n principal)
        Pattern cuadrantePattern = Pattern.compile("^(SUR|NORTE|ESTE|OESTE|^N|^S|^E|^W|^NE|^SE|^NO|^SO)");
        Matcher matcherLCP = cuadrantePattern.matcher(restanteDireccion);

        if (matcherLCP.find()) {
            String letraCuadrantePlacaP1 = "";
            if (restanteDireccion.matches("^(SUR|S|SU|SUD).*")) {
                letraCuadrantePlacaP1 = "SUR";
            } else if (restanteDireccion.matches("^(NORTE|N|NRT|NTE).*")) {
                letraCuadrantePlacaP1 = "NORTE";
            }

            if (restanteDireccion.matches("^(SUR|NORTE|N|S).*")) {
                restanteDireccion = restanteDireccion.replaceFirst("^(SUR|NORTE|N|S)", "").trim();
            }

            String letraCuadrantePlacaP2 = "";
            if (restanteDireccion.matches("^(ESTE|E|ETE|EST|ESO).*")) {
                letraCuadrantePlacaP2 = "ESTE";
            } else if (restanteDireccion.matches("^(OESTE|W|O|OES|OESO|OTE).*")) {
                letraCuadrantePlacaP2 = "OESTE";
            }

            letraCuadrantePlaca = letraCuadrantePlacaP1 + " " + letraCuadrantePlacaP2;

            // Eliminar direcci�n principal si se encuentra
            if (restanteDireccion.matches("^(SUR|NORTE|ESTE|OESTE|N|S|E|W|NE|SE|NO|SO).*")) {
                posicion = 14;
                restanteDireccion = restanteDireccion.replaceFirst("^(SUR|NORTE|ESTE|OESTE|N|S|E|W|NE|SE|NO|SO)", "").trim();
            }
        }

        // Imprimir resultados para depuraci�n
        System.out.println("***CUADRANTE VIA PRINCIPAL**" + letraCuadrantePlaca);
        System.out.println("**RESTANTE CVP***" + restanteDireccion);
    
    
    // Cuando tiene calle el sur va pegado en la v�a principal
    if (tipoVia.equals("CL") || tipoVia.equals("DG") || tipoVia.equals("AC")) { // DG y AV CALLE
        // SOLO SUR Y NORTE
        if (letraCuadrantePlaca.equals("SUR") || letraCuadrantePlaca.equals("NORTE")) {
            letraCuadranteVia = letraCuadrantePlaca;
            letraCuadrantePlaca = "";
        }
    }

    if (tipoVia.equals("KR") || tipoVia.equals("TV") || tipoVia.equals("AK")) { // TV y AV CARRERA
    // SOLO ESTE U OESTE
    if (letraCuadrantePlaca.equals("ESTE") || letraCuadrantePlaca.equals("OESTE")) {
        letraCuadranteVia = letraCuadrantePlaca;
        letraCuadrantePlaca = "";
    }
    }
    
    if (letraCuadranteViaG != null && letraCuadrantePlaca.isEmpty()) {
    letraCuadrantePlaca = letraCuadranteViaG;
    }

    //ARMAR direccion 
    String armadoDireccion = "";

    if (tipoVia != null) {
        tipoVia = tipoVia.trim();
        armadoDireccion = armadoDireccion + tipoVia;
    }

    if (numeroVia != null) {
        numeroVia = numeroVia.trim();
        armadoDireccion = armadoDireccion + " " + numeroVia;
    }

    if (letraNVia != null) {
        letraNVia = letraNVia.trim();
        armadoDireccion = armadoDireccion + letraNVia;
    }

    if (tipoViaBIS != null) {
        tipoViaBIS = tipoViaBIS.trim();
        armadoDireccion = armadoDireccion + " " + tipoViaBIS;
    }

    if (letraTVBIS != null) {
        letraTVBIS = letraTVBIS.trim();
        armadoDireccion = armadoDireccion + " " + letraTVBIS;
    }

    if (letraCuadranteVia != null) {
        letraCuadranteVia = letraCuadranteVia.trim();
        armadoDireccion = armadoDireccion + " " + letraCuadranteVia;
    }

    if (numeroViaG != null) {
        numeroViaG = numeroViaG.trim();
        armadoDireccion = armadoDireccion + " " + numeroViaG;
    }

    if (letraNViaG != null) {
        letraNViaG = letraNViaG.trim();
        armadoDireccion = armadoDireccion + letraNViaG;
    }

    if (generadoraBISG != null) {
        generadoraBISG = generadoraBISG.trim();
        armadoDireccion = armadoDireccion + " " + generadoraBISG;
    }

    if (letraTVBISG != null) {
        letraTVBISG = letraTVBISG.trim();
        armadoDireccion = armadoDireccion + " " + letraTVBISG;
    }

    if (numeroPlaca != null) {
        numeroPlaca = numeroPlaca.trim();

        // Verificar si la cadena tiene un solo d�gito
        if (numeroPlaca.length() == 1) {
            numeroPlaca = "0" + numeroPlaca; // Agregar un cero al inicio
        }

        armadoDireccion = armadoDireccion + " " + numeroPlaca;
    }

    if (letraCuadrantePlaca != null) {
        letraCuadrantePlaca = letraCuadrantePlaca.trim();
        armadoDireccion = armadoDireccion + " " + letraCuadrantePlaca;
    }

    int esTraducible= -1;
    if (tipoVia == null || numeroViaG == null || numeroPlaca == null) {
       esTraducible = 0;
        
    }
    else{
        esTraducible =1;
    }
    
    direccionSalida.setDireccionNormalizada(LimpiadorDirecciones.limpiar(armadoDireccion));

    
    if(esTraducible ==0){
     direccionSalida.setDireccionNormalizada(direccionE);
        direccionSalida.setTipo("Direcci�n no traducible");
    } 
    else{
        direccionSalida.setDireccionOriginal(direccionE); // Si existe alguna direcci�n original, asigna aqu�
        direccionSalida.setTipo("domiciliaria");
    }
        
    
    
    direccionSalida.setTipoVia(tipoVia);
    direccionSalida.setNumeroVia(numeroVia);
    direccionSalida.setLetraNVia(letraNVia);
    direccionSalida.setTipoViaBIS(tipoViaBIS);
    direccionSalida.setLetraTVBIS(letraTVBIS);
    direccionSalida.setLetraCuadranteVia(letraCuadranteVia);
    direccionSalida.setNumeroViaG(numeroViaG);
    direccionSalida.setLetraNViaG(letraNViaG);
    direccionSalida.setGeneradoraBISG(generadoraBISG);
    direccionSalida.setLetraTVBISG(letraTVBISG);
    direccionSalida.setNumeroPlaca(numeroPlaca);
    direccionSalida.setLetraCuadrantePlaca(letraCuadrantePlaca);
    direccionSalida.setComplemento(complemento);
    direccionSalida.setPosicion(posicion);
    // Normalizar la direcci�n resultante (opcional)
   /* direccionSalida.setDireccionNormalizada(String.format(
        "%s %s %s %s %s %s %s",
        tipoVia, numeroVia, letraNVia, tipoViaBIS, letraCuadranteVia, numeroViaG, letraCuadranteViaG
    ).trim());
*/
    return direccionSalida;
}


    private static String matchVia(String direccionEntrada) {
        // Se utiliza una expresión regular para encontrar el tipo de vía
        String[] tiposVias = {"AU", "AC", "AK", "CL", "KR", "DG", "TV", "AV"};
        for (String tipo : tiposVias) {
            if (direccionEntrada.startsWith(tipo)) {
                return tipo;
            }
        }
        return "";
    }

    private static String obtenerCuadrante(String direccionEntrada) {
        // Obtener cuadrante de la dirección
        String cuadrante = "";
        if (direccionEntrada.matches("^(SUR|NORTE|ESTE|OESTE|[NSEW]+)")) {
            String[] cuadrantes = {"SUR", "NORTE", "ESTE", "OESTE", "N", "S", "E", "W"};
            for (String c : cuadrantes) {
                if (direccionEntrada.contains(c)) {
                    cuadrante = c;
                    break;
                }
            }
        }
        return cuadrante;
    }



}
