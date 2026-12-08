package Vista;

import Modelo.PropiedadesFile;

import javax.swing.JOptionPane;
import java.io.File;

public class Menu {

    public static void mostrarMenu() {
        PropiedadesFile propiedades = new PropiedadesFile();
        String[] opciones = {"Crear archivo", "Verificar si existe archivo", "Crear carpeta",
                "Renombrar archivo", "Mostrar propiedades", "Salir"};
        String opcion;

        do {
            opcion = (String) JOptionPane.showInputDialog(null, "Seleccione una opción", "Menú",
                    JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            if (opcion == null) {
                opcion = "Salir";
            }

            switch (opcion) {
                case "Crear archivo":
                    String nombreArchivo = JOptionPane.showInputDialog("Escriba el nombre del archivo (ej. datos.txt)");
                    if (nombreArchivo != null && !nombreArchivo.isEmpty()) {
                        propiedades.crearArchivos(nombreArchivo);
                    }
                    break;

                case "Verificar si existe archivo":
                    String rutaExiste = propiedades.Seleccionafile();
                    if (!rutaExiste.isEmpty()) {
                        propiedades.existeArchivo(rutaExiste);
                    }
                    break;

                case "Crear carpeta":
                    String nombreCarpeta = JOptionPane.showInputDialog("Escriba el nombre de la carpeta");
                    if (nombreCarpeta != null && !nombreCarpeta.isEmpty()) {
                        propiedades.crearCarpeta(nombreCarpeta);
                    }
                    break;

                case "Renombrar archivo":
                    String rutaActual = propiedades.Seleccionafile();
                    if (!rutaActual.isEmpty()) {
                        String nuevoNombre = JOptionPane.showInputDialog("Escriba el nuevo nombre");
                        if (nuevoNombre != null && !nuevoNombre.isEmpty()) {
                            String carpetaPadre = new File(rutaActual).getParent();
                            propiedades.renombrarArchivo(rutaActual, carpetaPadre + File.separator + nuevoNombre);
                        }
                    }
                    break;

                case "Mostrar propiedades":
                    String ruta = propiedades.Seleccionafile();
                    if (!ruta.isEmpty()) {
                        propiedades.mostrarPropiedades(ruta);
                    }
                    break;
            }
        } while (!opcion.equals("Salir"));
    }
}