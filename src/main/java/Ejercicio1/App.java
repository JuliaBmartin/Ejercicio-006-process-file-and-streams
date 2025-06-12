package Ejercicio1;

public class App {

    public static void main(String[] args) {

        String filePath = args[0];

        CsvValidations.fileReader(filePath);
    }
}
