package co.gov.dane.interpretacindireccionesdane.normalizador;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EquivalenciaDireccion {

    private Map<String, String> eqNomenclatura = new HashMap<>();
    Map<String, String> eqVia = new HashMap<>();

    public EquivalenciaDireccion() {
        eqNomenclatura.put("MANZAA", "MZ");
        eqNomenclatura.put("URBA", "UR");
        eqNomenclatura.put("URBANI", "UR");
        eqNomenclatura.put("URBANIZACI", "UR");
        eqNomenclatura.put("CO", "CO");
        eqNomenclatura.put("URBR", "UR");
        eqNomenclatura.put("LT", "LT");
        eqNomenclatura.put("MZN", "MZ");
        eqNomenclatura.put("CIUDADELA", "CD");
        eqNomenclatura.put("PLANT", "PI");
        eqNomenclatura.put("UNIDAD RESIDENCIAL", "UR");
        eqNomenclatura.put("TORR", "TO");
        eqNomenclatura.put("TORRRE", "TO");
        eqNomenclatura.put("SUPERMZ", "SM");
        eqNomenclatura.put("SUPER MZ", "SM");
        eqNomenclatura.put("SUIT", "SU");
        eqNomenclatura.put("SEMI SOTANO", "SS");
        eqNomenclatura.put("PUENTE", "PT");
        eqNomenclatura.put("PARQ", "PQ");
        eqNomenclatura.put("PARQUEADEROS", "PQ");
        eqNomenclatura.put("OFICL INA", "OF");
        eqNomenclatura.put("OFIN", "OF");
        eqNomenclatura.put("OFINA", "OF");
        eqNomenclatura.put("OFICNA", "OF");
        eqNomenclatura.put("OFICIN", "OF");
        eqNomenclatura.put("OFICNIA", "OF");
        eqNomenclatura.put("OFICIBA", "OF");
        eqNomenclatura.put("OFINICA", "OF");
        eqNomenclatura.put("OFICIONA", "OF");
        eqNomenclatura.put("MESANINE", "MN");
        eqNomenclatura.put("MANZA", "MZ");
        eqNomenclatura.put("MANZNA", "MZ");
        eqNomenclatura.put("MANZAN", "MZ");
        eqNomenclatura.put("MANZADA", "MZ");
        eqNomenclatura.put("MANZANZA", "MZ");
        eqNomenclatura.put("MANZANAS", "MZ");
        eqNomenclatura.put("LOT", "LT");
        eqNomenclatura.put("LOCL", "LC");
        eqNomenclatura.put("LOCL AL", "LC");
        eqNomenclatura.put("LOCA", "LC");
        eqNomenclatura.put("INTERIO", "IN");
        eqNomenclatura.put("INTEROR", "IN");
        eqNomenclatura.put("INTERIOS", "IN");
        eqNomenclatura.put("INTERIRO", "IN");
        eqNomenclatura.put("INTERIOOR", "IN");
        eqNomenclatura.put("INTERIROR", "IN");
        eqNomenclatura.put("INTERIIOR", "IN");
        eqNomenclatura.put("GARAGE", "GJ");
        eqNomenclatura.put("EXTERIO", "EX");
        eqNomenclatura.put("ETAP", "ET");
        eqNomenclatura.put("ENT", "EN");
        eqNomenclatura.put("ENTRD", "EN");
        eqNomenclatura.put("EDIFI", "ED");
        eqNomenclatura.put("EDIFIO", "ED");
        eqNomenclatura.put("EDIFIC", "ED");
        eqNomenclatura.put("EDIFICL IO", "ED");
        eqNomenclatura.put("EDIFICO", "ED");
        eqNomenclatura.put("EDIFICI", "ED");
        eqNomenclatura.put("EDIFIIO", "ED");
        eqNomenclatura.put("EDIFIFIO", "ED");
        eqNomenclatura.put("EDIFIICO", "ED");
        eqNomenclatura.put("EDIFICIIO", "ED");
        eqNomenclatura.put("EDIFICIAO", "ED");
        eqNomenclatura.put("EDIFICIFIO", "ED");
        eqNomenclatura.put("CONSU", "CN");
        eqNomenclatura.put("CONSL", "CN");
        eqNomenclatura.put("CONSS", "CN");
        eqNomenclatura.put("CONSULTO", "CN");
        eqNomenclatura.put("CONSUTORIO", "CN");
        eqNomenclatura.put("CONSULTORI", "CN");
        eqNomenclatura.put("CONSULTORO", "CN");
        eqNomenclatura.put("CONSULTARIO", "CN");
        eqNomenclatura.put("CONSULTORIA", "CN");
        eqNomenclatura.put("CONSULTURIO", "CN");
        eqNomenclatura.put("CONSU LTORIO", "CN");
        eqNomenclatura.put("COND", "CD");
        eqNomenclatura.put("CONDOM", "CD");
        eqNomenclatura.put("CONDOMINI", "CD");
        eqNomenclatura.put("CONDOMINO", "CD");
        eqNomenclatura.put("C COMERCIAL", "CC");
        eqNomenclatura.put("CENTRO CIAL", "CC");
        eqNomenclatura.put("CC COMERCIAL", "CC");
        eqNomenclatura.put("CENTRO COMERCIL", "CC");
        eqNomenclatura.put("CENTRO COMERCILA", "CC");
        eqNomenclatura.put("BLOQI", "BQ");
        eqNomenclatura.put("BLOQ", "BQ");
        eqNomenclatura.put("BARRIRO", "BR");
        eqNomenclatura.put("BARRIE", "BR");
        eqNomenclatura.put("BARRUO", "BR");
        eqNomenclatura.put("BARRUI", "BR");
        eqNomenclatura.put("BARRIÓ", "BR");
        eqNomenclatura.put("BARRIA", "BR");
        eqNomenclatura.put("BARRI O", "BR");
        eqNomenclatura.put("BARRIIO", "BR");
        eqNomenclatura.put("BARRRIO", "BR");
        eqNomenclatura.put("APRT", "AP");
        eqNomenclatura.put("APRTO", "AP");
        eqNomenclatura.put("APRTAMENTO", "AP");
        eqNomenclatura.put("ADMON", "AD");
        eqNomenclatura.put("IN", "IN");
        eqNomenclatura.put("CA", "CA");
        eqNomenclatura.put("EN", "EN");
        eqNomenclatura.put("MZ", "MZ");
        eqNomenclatura.put("TO", "TO");
        eqNomenclatura.put("PS", "PI");
        eqNomenclatura.put("APARTAMENT", "AP");
        eqNomenclatura.put("SUPER MANZANA", "SM");
        eqNomenclatura.put("INNTERIORR", "IN");
        eqNomenclatura.put("BARR", "BR");
        eqNomenclatura.put("BARRI", "BR");
        eqNomenclatura.put("MOD", "MD");
        eqNomenclatura.put("BOD", "BG");
        eqNomenclatura.put("APTP", "AP");
        eqNomenclatura.put("CONSULTORIOS", "CN");
        eqNomenclatura.put("INRIOR", "IN");
        eqNomenclatura.put("CONSUL", "CN");
        eqNomenclatura.put("L COMECIAL", "LC");
        eqNomenclatura.put("MZA", "MZ");
        eqNomenclatura.put("MANZ", "MZ");
        eqNomenclatura.put("APARTAESTUDIO", "AP");
        eqNomenclatura.put("L COMERCIAL L", "LC");
        eqNomenclatura.put("APTI", "AP");
        eqNomenclatura.put("MZNA", "MZ");
        eqNomenclatura.put("CONJUNYO", "CO");
        eqNomenclatura.put("CONJ", "CO");
        eqNomenclatura.put("CO DOMINIO", "CD");
        eqNomenclatura.put("CONSULTOR", "CN");
        eqNomenclatura.put("CO JUNTO", "CO");
        eqNomenclatura.put("CON", "CN");
        eqNomenclatura.put("LO", "LC");
        eqNomenclatura.put("SOTA", "ST");
        eqNomenclatura.put("CONDOMINIO", "CD");
        eqNomenclatura.put("L SOTA", "LS");
        eqNomenclatura.put("LOCAL SOTANO", "LS");
        eqNomenclatura.put("PENT HOUSE", "PH");
        eqNomenclatura.put("MEZANI", "MN");
        eqNomenclatura.put("MEZANINE", "MN");
        eqNomenclatura.put("L COMERCIAL", "LC");
        eqNomenclatura.put("CS", "CA");
        eqNomenclatura.put("NIV", "PI");
        eqNomenclatura.put("LTE", "LT");
        eqNomenclatura.put("MNZ", "MZ");
        eqNomenclatura.put("URB", "UR");
        eqNomenclatura.put("CONJUTO", "CO");
        eqNomenclatura.put("Ed", "ED");
        eqNomenclatura.put("ED", "ED");
        eqNomenclatura.put("CEL", "CE");
        eqNomenclatura.put("Ur", "UR");
        eqNomenclatura.put("UR", "UR");
        eqNomenclatura.put("URBANIZACION", "UR");
        eqNomenclatura.put("Pj", "PJ");
        eqNomenclatura.put("PJ", "PJ");
        eqNomenclatura.put("PASAJE", "PJ");
        eqNomenclatura.put("BARRIOS", "BR");
        eqNomenclatura.put("BR", "BR");
        eqNomenclatura.put("Ap", "AP");
        eqNomenclatura.put("AP", "AP");
        eqNomenclatura.put("Bq", "BQ");
        eqNomenclatura.put("BQ", "BQ");
        eqNomenclatura.put("NIVEL", "PI");
        eqNomenclatura.put("BODEGAS", "BG");
        eqNomenclatura.put("EDIF", "ED");
        eqNomenclatura.put("EDFICIO", "ED");
        eqNomenclatura.put("OFC", "OF");
        eqNomenclatura.put("NUCLEO", "NU");
        eqNomenclatura.put("CCIAL", "CC");
        eqNomenclatura.put("CONS", "CN");
        eqNomenclatura.put("CONSULTORI O", "CN");
        eqNomenclatura.put("OF", "OF");
        eqNomenclatura.put("GAR", "GJ");
        eqNomenclatura.put("PUESTO", "PU");
        eqNomenclatura.put("LOTE", "LT");
        eqNomenclatura.put("PARQUEADERO", "PQ");
        eqNomenclatura.put("EXTERIOR", "EX");
        eqNomenclatura.put("PLANTA", "PI");
        eqNomenclatura.put("SEMISOTANO", "SS");
        eqNomenclatura.put("ENTRADA", "EN");
        eqNomenclatura.put("CELULA", "CE");
        eqNomenclatura.put("AGRUPACION", "AG");
        eqNomenclatura.put("MODULO", "MD");
        eqNomenclatura.put("UNIDAD", "UN");
        eqNomenclatura.put("SUPERMANZANA", "SM");
        eqNomenclatura.put("ETAPA", "ET");
        eqNomenclatura.put("ZONA", "ZN");
        eqNomenclatura.put("MANZANA", "MZ");
        eqNomenclatura.put("BLQUE", "BQ");
        eqNomenclatura.put("CONJUNTO", "CO");
        eqNomenclatura.put("APAR", "AP");
        eqNomenclatura.put("PISOS", "PI");
        eqNomenclatura.put("BLQ", "BQ");
        eqNomenclatura.put("PSO", "PI");
        eqNomenclatura.put("BRR", "BR");
        eqNomenclatura.put("EDI", "ED");
        eqNomenclatura.put("CAS", "CA");
        eqNomenclatura.put("TRR", "TO");
        eqNomenclatura.put("TORRES", "TO");
        eqNomenclatura.put("OFICI", "OF");
        eqNomenclatura.put("CENTROCOMERCIAL", "CC");
        eqNomenclatura.put("OFI", "OF");
        eqNomenclatura.put("OFIC", "OF");
        eqNomenclatura.put("CONSULT", "CN");
        eqNomenclatura.put("BDG", "BG");
        eqNomenclatura.put("LOC", "LC");
        eqNomenclatura.put("CENTRO COMERCIAL", "CC");
        eqNomenclatura.put("MEJORA", "MJ");
        eqNomenclatura.put("CUARTO", "CU");
        eqNomenclatura.put("SOTANO", "ST");
        eqNomenclatura.put("BARRIO", "BR");
        eqNomenclatura.put("HABITACION", "HB");
        eqNomenclatura.put("PI", "PI");
        eqNomenclatura.put("PISO", "PI");
        eqNomenclatura.put("SALON", "SA");
        eqNomenclatura.put("APARTAMENTO", "AP");
        eqNomenclatura.put("APARTAMENTOSOTANO", "AS");
        eqNomenclatura.put("GARAJE", "GJ");
        eqNomenclatura.put("GARAJESOTANO", "GS");
        eqNomenclatura.put("DEPÓSITO", "DP");
        eqNomenclatura.put("DEPÓSITOSOTANO", "DS");
        eqNomenclatura.put("CONSULTORIO", "CN");
        eqNomenclatura.put("ALTILLO", "AL");
        eqNomenclatura.put("BODEGA", "BG");
        eqNomenclatura.put("PORTER�?A", "PT");
        eqNomenclatura.put("SUITE", "SU");
        eqNomenclatura.put("PENTHOUSE", "PH");
        eqNomenclatura.put("LOCAL", "LC");
        eqNomenclatura.put("LOCALSOTANO", "LS");
        eqNomenclatura.put("CASA", "CA");
        eqNomenclatura.put("OFICINA", "OF");
        eqNomenclatura.put("OFICINASOTANO", "OS");
        eqNomenclatura.put("ADMINISTRACIÓN", "AD");
        eqNomenclatura.put("MEZZANINE", "MN");
        eqNomenclatura.put("LOCALMEZZANINE", "LM");
        eqNomenclatura.put("INTERIOR", "IN");
        eqNomenclatura.put("BLOQUE", "BQ");
        eqNomenclatura.put("TORRE", "TO");
        eqNomenclatura.put("EDIFICIO", "ED");

        eqVia.put("DAG", "DG");
        eqVia.put("AVENIDA CRA", "AK");
        eqVia.put("AVENIDA KRA", "AK");
        eqVia.put("AUP", "AU");
        eqVia.put("ACR", "AK");
        eqVia.put("ABENIDA", "AV");
        eqVia.put("TRANSVERAL", "TV");
        eqVia.put("CAALLE", "CL");
        eqVia.put("ACL", "AC");
        eqVia.put("CARERA", "KR");
        eqVia.put("CARRARA", "KR");
        eqVia.put("AK AK AK", "AK");
        eqVia.put("AC AC AC", "AC");
        eqVia.put("DAIG", "DG");
        eqVia.put("AUTOPISTA", "AU");
        eqVia.put("TRANSVERSAL", "TV");
        eqVia.put("AVDA", "AV");
        eqVia.put("CALEE", "CL");
        eqVia.put("CALEL", "CL");
        eqVia.put("AC AC", "AC");
        eqVia.put("AK AK", "AK");
        eqVia.put("CARREARA", "KR");
        eqVia.put("DGGONAL", "DG");
        eqVia.put("TRANSVERSAR", "TV");
        eqVia.put("AVD", "AV");
        eqVia.put("AUTOP", "AU");
        eqVia.put("TRANSVERSA", "TV");
        eqVia.put("CARREAR", "KR");
        eqVia.put("CALE", "CL");
        eqVia.put("AVENIA", "AV");
        eqVia.put("DGL", "DG");
        eqVia.put("AUTO", "AU");
        eqVia.put("TR", "TV");
        eqVia.put("AVENIDA CARRERA", "AK");
        eqVia.put("AUTP", "AU");
        eqVia.put("CALKLE", "CL");
        eqVia.put("CARREA", "KR");
        eqVia.put("TRANSVERASL", "TV");
        eqVia.put("DGN", "DG");
        eqVia.put("AV CALLE", "AC");
        eqVia.put("AVENICA", "AV");
        eqVia.put("AVENIDACARRERA", "AK");
        eqVia.put("AUT", "AU");
        eqVia.put("AVENIDA", "AV");
        eqVia.put("CALLA", "CL");
        eqVia.put("TRANSVERSLA", "TV");
        eqVia.put("AV CL", "AC");
        eqVia.put("DGONAL", "DG");
        eqVia.put("CARREEA", "KR");
        eqVia.put("AU AU AU", "AU");
        eqVia.put("CALLE", "CL");
        eqVia.put("CARREERA", "KR");
        eqVia.put("AV CR", "AK");
        eqVia.put("AVENID", "AV");
        eqVia.put("DG DG DG", "DG");
        eqVia.put("AV C ", "AC");
        eqVia.put("AVCL", "AC");
        eqVia.put("TRANSVER", "TV");
        eqVia.put("AU AU", "AU");
        eqVia.put("CALLLE", "CL");
        eqVia.put("CARRERA", "KR");
        eqVia.put("AVENIDA CALLE", "AC");
        eqVia.put("AVENI", "AV");
        eqVia.put("TRANSVESAL", "TV");
        eqVia.put("AVKR", "AK");
        eqVia.put("DG DG", "DG");
        eqVia.put("CARREREA", "KR");
        eqVia.put("AVEN", "AV");
        eqVia.put("CALL E", "CL");
        eqVia.put("TRANSVE", "TV");
        eqVia.put("AVENIDACALLE", "AC");
        eqVia.put("AV KR", "AK");
        eqVia.put("DIAGNAL", "DG");
        eqVia.put("TRANSV", "TV");
        eqVia.put("AVE", "AV");
        eqVia.put("AV CLL", "AC");
        eqVia.put("CALL", "CL");
        eqVia.put("CARRERE", "KR");
        eqVia.put("TRANS", "TV");
        eqVia.put("CARRERO", "KR");
        eqVia.put("DIAGONAL", "DG");
        eqVia.put("AVN", "AV");
        eqVia.put("CAL", "CL");
        eqVia.put("DIAGONA", "DG");
        eqVia.put("AV AV AV", "AV");
        eqVia.put("TRANVERSAL", "TV");
        eqVia.put("CLA", "CL");
        eqVia.put("CARRERRA", "KR");
        eqVia.put("TRANVS", "TV");
        eqVia.put("CLE", "CL");
        eqVia.put("DIAGONL", "DG");
        eqVia.put("AV AV", "AV");
        eqVia.put("CARRER", "KR");
        eqVia.put("TRANV", "TV");
        eqVia.put("CLLA", "CL");
        eqVia.put("CARRE", "KR");
        eqVia.put("DIAGON", "DG");
        eqVia.put("CARRRA", "KR");
        eqVia.put("CLLE", "CL");
        eqVia.put("DIAGO", "DG");
        eqVia.put("TRAN", "TV");
        eqVia.put("CARRREA", "KR");
        eqVia.put("CLLL", "CL");
        eqVia.put("TRASVERSAL", "TV");
        eqVia.put("DIAG", "DG");
        eqVia.put("CARRRERA", "KR");
        eqVia.put("CLL", "CL");
        eqVia.put("TRASV", "TV");
        eqVia.put("DIA", "DG");
        eqVia.put("CL CL CL", "CL");
        eqVia.put("DIG", "DG");
        eqVia.put("TRAVERSAL", "TV");
        eqVia.put("CARR", "KR");
        eqVia.put("DNG", "DG");
        eqVia.put("TRAV", "TV");
        eqVia.put("CAR", "KR");
        eqVia.put("CL CL", "CL");
        eqVia.put("TRA", "TV");
        eqVia.put("CRA", "KR");
        eqVia.put("CRR", "KR");
        eqVia.put("KL", "CL");
        eqVia.put("TRS", "TV");
        eqVia.put("KALLE", "CL");
        eqVia.put("CR", "KR");
        eqVia.put("TRV", "TV");
        eqVia.put("KLL", "CL");
        eqVia.put("TV TV TV", "TV");
        eqVia.put("KARRERA", "KR");
        eqVia.put("TVN ", "TV");
        eqVia.put("TV TV", "TV");
        eqVia.put("KARRRERA", "KR");
        eqVia.put("KAR", "KR");
        eqVia.put("KA", "KR");
        eqVia.put("KRA", "KR");
        eqVia.put("KRR", "KR");
        eqVia.put("KR KR KR", "KR");
        eqVia.put("KR KR", "KR");

    }

    public String reemplazoVia(String direccionLimpia) {
        String direccionRemTipoVia = direccionLimpia;

        for (Map.Entry<String, String> entry : eqVia.entrySet()) {
            String valorActual = entry.getKey();
            String reemplazo = entry.getValue();

            // Crear el patrón para asegurarse de que solo se reemplaza si está separado por límites de palabra
            String patron = "\\b" + Pattern.quote(valorActual) + "\\b";
            Pattern regex = Pattern.compile(patron, Pattern.CASE_INSENSITIVE);
            Matcher matcher = regex.matcher(direccionRemTipoVia);

            // Reemplazar todas las coincidencias
            direccionRemTipoVia = matcher.replaceAll(reemplazo);
        }

        return direccionRemTipoVia;
    }

    public String reemplazoNomenclatura(String direccionLimpia) {
        String direccionRemNomenclatura = direccionLimpia;

        for (Map.Entry<String, String> entry : eqNomenclatura.entrySet()) {
            String valorActual = entry.getKey();
            String reemplazo = entry.getValue();

            // Crear el patrón para asegurarse de que solo se reemplaza si está separado por límites de palabra
            String patron = "\\b" + Pattern.quote(valorActual) + "\\b";
            Pattern regex = Pattern.compile(patron, Pattern.CASE_INSENSITIVE);
            Matcher matcher = regex.matcher(direccionRemNomenclatura);

            // Reemplazar todas las coincidencias
            direccionRemNomenclatura = matcher.replaceAll(reemplazo);
        }

        return direccionRemNomenclatura;
    }

    public String quitarComplemento(String direccionLimpia) {
        String direccionSeparada = direccionLimpia;

        for (String valorActual : eqNomenclatura.values()) {
            // Crear el patrón regex para encontrar el complemento en la dirección
            String patron = "\\s+" + Pattern.quote(valorActual) + "\\s+.*";

            // Compilar el patrón y buscar coincidencias
            Pattern regex = Pattern.compile(patron);
            Matcher matcher = regex.matcher(direccionSeparada);

            if (matcher.find()) {
                // Reemplazar el complemento encontrado con una cadena vacía
                direccionSeparada = matcher.replaceAll("");
                System.out.println("************************** AQUI COMPLEMENTO ************************************ " + valorActual);
            }
        }

        System.out.println("Quitar complemento - Dirección cambios equivalencias:: " + direccionLimpia + " SALIDA:: " + direccionSeparada);

        return direccionSeparada;
    }

}
