package soat.util;

public class Formatos {

    public static String FormatearPlaca(String nroPlaca) {
        if (nroPlaca.length() != 6) {
            throw new IllegalArgumentException("La placa debe tener 6 caracteres.");
        }
        return nroPlaca.substring(0, 3) + "-" + nroPlaca.substring(3);
    }
}
