/**Archivos con validaciones genericas de texto para diferentes tipos de datos */
public class Validaciones {

    // Validar que el texto no esté vacío
    public static boolean validarTextoNoVacio(String texto) {
        return !texto.trim().isEmpty();
    }

    // Validar que el texto sea un número entero
    public static boolean validarNumeroEntero(String texto) {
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
        String regex = "[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+";
        return texto.matches(regex);
    }

    //Validar que el texto sea una fecha en formato dd/MM/yyyy
    public static boolean validarFecha(String texto) {  
        String regex = "^\\d{2}/\\d{2}/\\d{4}$";
        return texto.matches(regex);
    }
}