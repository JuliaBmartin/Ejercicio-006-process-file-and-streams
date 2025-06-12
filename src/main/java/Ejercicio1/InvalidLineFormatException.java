package Ejercicio1;

public class InvalidLineFormatException extends RuntimeException {
    public InvalidLineFormatException(int contador, String message) {

        super("Error en la línea: " + contador + message);
    }
}
