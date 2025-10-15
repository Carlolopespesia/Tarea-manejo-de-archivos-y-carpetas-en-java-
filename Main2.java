import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main2 {

    public static void main(String[] args) {
        File directorioEjemplo = new File("unidad1_ejemplos");
        if (!directorioEjemplo.exists()) {
            directorioEjemplo.mkdirs();
        }

        File archivoSalida = new File(directorioEjemplo, "datos_simples.bin");
        System.out.println("Escribiendo en: " + archivoSalida.getAbsolutePath());

        try (FileOutputStream fos = new FileOutputStream(archivoSalida)) {
            // Se escriben bytes individuales
            fos.write(72); // 'H' en ASCII
            fos.write(101); // 'e' en ASCII
            fos.write(108); // 'l' en ASCII
            fos.write(108); // 'l' en ASCII
            fos.write(111); // 'o' en ASCII

            byte[] masDatos =
                    {32, // ' ' en ASCII (espacio en blanco)
                    87, // 'w' en ASCII
                    111, // 'o' en ASCII
                    114, // 'r' en ASCII
                    108, // 'l' en ASCII
                    100, // 'd' en ASCII
                    33}; // '!' en ASCII
            fos.write(masDatos);

            System.out.println("Bytes escritos correctamente en " + archivoSalida.getName());

        } catch (IOException e) {
            System.err.println("Error al escribir bytes: " + e.getMessage());
        }
    }
}