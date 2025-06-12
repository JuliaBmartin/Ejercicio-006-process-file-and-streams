package Ejercicio1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class CsvValidations {

    public CsvValidations() {

    }

    public static void fileReader (String filePath) {

        try (Stream<String> lines = Files.lines(Path.of(filePath))){

            String[] arrayCsv = lines.toArray(String[]::new);
            List<Person> data = new ArrayList<>();

            int contador = 0;

            for (String s : arrayCsv) {
                var partes = s.split(":");

                if (partes[0] == null || partes[0] == "") {
                    InvalidLineFormatException validaciones = new InvalidLineFormatException(contador, ". NOMBRE OBLIGATORIO");
                    System.err.println(validaciones);
                }
                else if (partes.length != 3) {
                    InvalidLineFormatException validaciones = new InvalidLineFormatException(contador, ". SOBRAN/FALTAN CAMPOS");
                    System.err.println(validaciones);
                }
                else {
                    int edad = Integer.parseInt(partes[2]);
                    Person p1 = new Person(partes[0], partes[1], edad);
                    data.add(p1);
                }

                contador++;
            }
            int count = data.size();
            System.out.println();

            System.out.println("Total de personas cargadas correctamente: " + count);
            System.out.println("Total de líneas incorrectas: " + (contador - count));
            System.out.println();

            //Filtro menores de 25
            System.out.println("Personas menores de 25: ");
            List<Person> menores25 = data.stream()
                    .filter(d -> d.getAge() < 25)
                    .filter(d -> d.getAge() != 0)
                    .toList();
            menores25.forEach(System.out::println);

            //Filtro nombre A
            System.out.println();
            System.out.println("Eliminadas las personas cuyo nombre empieza por A:");
            data.stream()
                    .filter(d -> !d.getName().startsWith("A"))
                    .forEach(System.out::println);

            //Filtro Madrid
            System.out.println();
            System.out.println("Primera persona con ciudad Madrdid");
            Optional<Person> townMadrid = menores25.stream()
                    .filter(t -> "Madrid".equals(t.getTown()))
                    .findFirst();
            if (townMadrid.isPresent()){
                System.out.println(townMadrid.get());
            } else {
                System.out.println("No se encontró ninguna persona menor de 25 años en Madrid.");
            }

            //Filtro Barcelona
            System.out.println();
            System.out.println("Primera persona con ciudad Barcelona");
            Optional<Person> townBarcelona = data.stream()
                    .filter(t -> "Barcelona".equals(t.getTown()))
                    .findFirst();
            if (townBarcelona.isPresent()){
                System.out.println(townBarcelona.get());
            } else {
                System.out.println("No se encontró ninguna persona en Barcelona.");
            }

            System.out.println();

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
