package org.tony.bo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Main {
    public static void main(String[] args) {
        // Ruta del archivo .txt que se va a crear
        Path rutaArchivo = Path.of("C:\\Ejemplos\\writing-file\\hola_mundo.txt");

        // Contenido que se escribirá
        String contenido = "Hola mundo \n salto de linea";

        try {
            // Escribir el texto en el archivo (crea o reemplaza si existe)
            Files.writeString(
                    rutaArchivo,
                    contenido,
                    StandardOpenOption.CREATE,  // crea el archivo si no existe
                    StandardOpenOption.TRUNCATE_EXISTING  // reemplaza el contenido si ya existe
            );

            System.out.println("Archivo creado correctamente: " + rutaArchivo.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo: " + e.getMessage());
        }
    }
}