package co.gov.dane.interpretacindireccionesdane.normalizador;


public class LimpiadorDirecciones {

        public static String limpiar(String direccion) {
            String dir = direccion;

            if (direccion != null && !direccion.isEmpty()) {
                dir = direccion;
                dir = dir.replaceAll("([A-Za-z])\\1{2,}", "$1$1").trim();
                dir = dir.replaceAll("\\bN°\\b", " ").trim();
                dir = dir.replaceAll("\\bn\\b", " ").trim(); // Quitar 'n' minúscula ya que es número
                dir = dir.toUpperCase();
                
                dir = dir.replaceAll("\\s+\\(.*\\)", " ").trim();
                dir = dir.replaceAll("\\bNULL\\b", " ").trim();
                dir = dir.replaceAll("\\bNO\\.\\b", " ").trim();
                dir = dir.replaceAll("\\bNRO\\b", " ").trim();
                dir = dir.replaceAll("\\bNÚMERO\\b", " ").trim();
                dir = dir.replaceAll("\\bNUMERO\\b", " ").trim();
                dir = dir.replaceAll("\\bNUM\\b", " ").trim();
                dir = dir.replaceAll("\\bNÚM\\b", " ").trim();

                // Casos Primera, Segunda, etc.
                dir = dir.replaceAll("\\b1RA\\b", "1").trim();
                dir = dir.replaceAll("\\b2DA\\b", "2").trim();
                dir = dir.replaceAll("\\b3RA\\b", "3").trim();
                dir = dir.replaceAll("\\b4TA\\b", "4").trim();
                dir = dir.replaceAll("\\b5TA\\b", "5").trim();
                dir = dir.replaceAll("\\b6TA\\b", "6").trim();
                dir = dir.replaceAll("\\b7MA\\b", "7").trim();
                dir = dir.replaceAll("\\b8VA\\b", "8").trim();
                dir = dir.replaceAll("\\b9NA\\b", "9").trim();
                dir = dir.replaceAll("\\b10MA\\b", "10").trim();
                dir = dir.replaceAll("\\b11MA\\b", "11").trim();

                // Obtener número de vía
                if (dir.matches(".*\\b(AU|AC|AK|CL|KR|DG|TV|AV)\\s+(PRIMERA|SEGUNDA|TERCERA|CUARTA|QUINTA|SEXTA|SÉPTIMA|OCTAVA|NOVENA|DÉCIMA|UNDÉCIMA)\\b.*")) {
                    dir = dir.replaceAll("\\bPRIMERA\\b", "1").trim();
                    dir = dir.replaceAll("\\bSEGUNDA\\b", "2").trim();
                    dir = dir.replaceAll("\\bTERCERA\\b", "3").trim();
                    dir = dir.replaceAll("\\bCUARTA\\b", "4").trim();
                    dir = dir.replaceAll("\\bQUINTA\\b", "5").trim();
                    dir = dir.replaceAll("\\bSEXTA\\b", "6").trim();
                    dir = dir.replaceAll("\\bSÉPTIMA\\b", "7").trim();
                    dir = dir.replaceAll("\\bOCTAVA\\b", "8").trim();
                    dir = dir.replaceAll("\\bNOVENA\\b", "9").trim();
                    dir = dir.replaceAll("\\bDÉCIMA\\b", "10").trim();
                    dir = dir.replaceAll("\\bUNDÉCIMA\\b", "11").trim();
                }

                dir = dir.replaceAll("[^a-zA-Z0-9]+", " ").trim();
                dir = dir.replaceAll("\\s+", " ").trim();
                dir = dir.replaceAll("[áäàâ]", "a").replaceAll("[éëèê]", "e")
                        .replaceAll("[íïìî]", "i").replaceAll("[óöòô]", "o")
                        .replaceAll("[úüùû]", "u");
                dir = dir.replaceAll("(AU|AC|AK|CL|KR|DG|TV|AV)\\s0\\s0\\s0", "").trim();

                // Si comienza con un espacio, eliminarlo
                if (!dir.isEmpty() && dir.charAt(0) == ' ') {
                    dir = dir.substring(1);
                }
            }

            return dir;
        }

}
