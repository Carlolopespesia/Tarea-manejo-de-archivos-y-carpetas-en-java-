import java.io.File;
import java.io.IOException;

public class Main {

    private static final int MAX_COPIAS_EN_CARPETA = 2;

    public static File obtenerArchivoDisponible(File archivoOriginal) {
        if (!archivoOriginal.exists()) {
            return archivoOriginal;
        }

        String nombreOriginal = archivoOriginal.getName();
        String nombreSinExtension;
        String extension;
        int ultimoPunto = nombreOriginal.lastIndexOf('.');

        if (ultimoPunto > 0) {
            nombreSinExtension = nombreOriginal.substring(0, ultimoPunto);
            extension = nombreOriginal.substring(ultimoPunto);
        } else {
            nombreSinExtension = nombreOriginal;
            extension = "";
        }

        File directorioPadre = archivoOriginal.getParentFile();

        for (int i = 1; i <= MAX_COPIAS_EN_CARPETA; i++) {
            String nuevoNombreArchivo = nombreSinExtension + "(" + i + ")" + extension;
            File nuevoArchivo = new File(directorioPadre, nuevoNombreArchivo);

            if (!nuevoArchivo.exists()) {
                System.out.println("  -> Encontrada copia directa: " + nuevoNombreArchivo);
                return nuevoArchivo;
            }
        }

        String nombreCarpetaCopias = nombreSinExtension + "_copias";
        File carpetaCopias = new File(directorioPadre, nombreCarpetaCopias);

        System.out.println("  -> Máximo de copias alcanzado. Comprobando/Creando subcarpeta: " + carpetaCopias.getName());

        if (!carpetaCopias.exists()) {
            carpetaCopias.mkdirs();
            System.out.println("  -> Subcarpeta creada: " + carpetaCopias.getAbsolutePath());
            return new File(carpetaCopias, nombreOriginal);
        } else {
            File archivoOriginalRecursivo = new File(carpetaCopias, nombreOriginal);
            return obtenerArchivoDisponible(archivoOriginalRecursivo);
        }
    }

    public static void main(String[] args) throws IOException {
        File directorioBase = new File("unidad1_ejemplos");
        if (!directorioBase.exists()) {
            directorioBase.mkdirs();
        }

        String nombreArchivoOriginal = "mi_fichero_prueba.txt";
        File archivoOriginal = new File(directorioBase, nombreArchivoOriginal);

        System.out.println("Archivo a operar: " + archivoOriginal.getName());
        System.out.println("Directorio base: " + directorioBase.getAbsolutePath());
        System.out.println("---");

        int intentos = 7;
        for (int i = 1; i <= intentos; i++) {
            File ficheroDestino = obtenerArchivoDisponible(archivoOriginal);

            try {
                if (ficheroDestino.createNewFile()) {
                    System.out.println("INTENTO " + i + ": Fichero creado con éxito: " + ficheroDestino.getAbsolutePath());
                } else {
                    System.out.println("INTENTO " + i + ": El fichero YA existía (o error): " + ficheroDestino.getAbsolutePath());
                }
            } catch (IOException e) {
                System.err.println("Error al operar con el fichero: " + e.getMessage());
            }
            System.out.println("---");
        }

        System.out.println("Estado final después de " + intentos + " intentos:");

        File ultimoArchivo = obtenerArchivoDisponible(archivoOriginal).getParentFile().equals(directorioBase) ? archivoOriginal : obtenerArchivoDisponible(archivoOriginal);

        if (ultimoArchivo.exists()) {
            System.out.println("Propiedades de " + ultimoArchivo.getName() + ":");
            System.out.println("- Es un fichero: " + ultimoArchivo.isFile());
            System.out.println("- Tamaño (bytes): " + ultimoArchivo.length());
        }
    }
}