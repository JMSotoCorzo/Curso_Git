/**Archivos con validaciones genericas de texto para diferentes tipos de datos */
public class Validaciones {

    // Validar que el texto no esté vacío
    public static boolean validarTextoNoVacio(String texto) {
        return !texto.trim().isEmpty();
    }

    // Validar que el texto sea un número entero
    public static boolean validarEntero(String texto) {
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Validar que el texto sea un número decimal
    public static boolean validarNumeroDecimal(String texto) {
        try {
            Double.parseDouble(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    //Validar que el texto sea un correo electrónico
    public static boolean validarCorreoElectronico(String texto) {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return texto.matches(regex);
    }
}