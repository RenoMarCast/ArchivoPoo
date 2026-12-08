package Vista;

import Modelo.Propiedades;
import Modelo.PropiedadesFile;

import javax.swing.JOptionPane;
import java.io.File;

public class Menu {

    public static void mostrarMenu() {
        Propiedades propiedades = new PropiedadesFile();
        String[] opciones = {"Crear archivo", "Crear carpeta", "Propiedades de archivo",
                "Propiedades de carpeta", "Renombrar archivo", "Eliminar archivo", "Ayuda", "Salir"};
        String opcion;

        do {
            opcion = (String) JOptionPane.showInputDialog(null, "Seleccione una opción", "Menú",
                    JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            if (opcion == null) {
                opcion = "Salir";
            }

            switch (opcion) {
                case "Crear archivo":
                    String carpetaDestino = propiedades.seleccionarCarpeta();
                    if (!carpetaDestino.isEmpty()) {
                        String nombreArchivo = JOptionPane.showInputDialog("Escriba el nombre del archivo (ej. datos.txt)");
                        if (nombreArchivo != null && !nombreArchivo.isEmpty()) {
                            propiedades.crearArchivos(carpetaDestino + File.separator + nombreArchivo);
                        }
                    }
                    break;

                case "Crear carpeta":
                    String carpetaBase = propiedades.seleccionarCarpeta();
                    if (!carpetaBase.isEmpty()) {
                        String nombreCarpeta = JOptionPane.showInputDialog("Escriba el nombre de la nueva carpeta");
                        if (nombreCarpeta != null && !nombreCarpeta.isEmpty()) {
                            propiedades.crearCarpeta(carpetaBase + File.separator + nombreCarpeta);
                        }
                    }
                    break;

                case "Propiedades de archivo":
                    String rutaArchivo = propiedades.Seleccionafile();
                    if (!rutaArchivo.isEmpty()) {
                        propiedades.mostrarPropiedades(rutaArchivo);
                    }
                    break;

                case "Propiedades de carpeta":
                    String rutaCarpeta = propiedades.seleccionarCarpeta();
                    if (!rutaCarpeta.isEmpty()) {
                        propiedades.mostrarPropiedades(rutaCarpeta);
                    }
                    break;

                case "Renombrar archivo":
                    String rutaActual = propiedades.Seleccionafile();
                    if (!rutaActual.isEmpty()) {
                        String nuevoNombre = JOptionPane.showInputDialog("Escriba el nuevo nombre (con extensión)");
                        if (nuevoNombre != null && !nuevoNombre.isEmpty()) {
                            String carpetaPadre = new File(rutaActual).getParent();
                            propiedades.renombrarArchivo(rutaActual, carpetaPadre + File.separator + nuevoNombre);
                        }
                    }
                    break;

                case "Eliminar archivo":
                    String rutaEliminar = propiedades.Seleccionafile();
                    if (!rutaEliminar.isEmpty()) {
                        propiedades.eliminarArchivo(rutaEliminar);
                    }
                    break;

                case "Ayuda":
                    propiedades.ayuda();
                    break;
            }
        } while (!opcion.equals("Salir"));
    }
}