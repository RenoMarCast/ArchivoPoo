package Modelo;

import Vista.TJOption;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileSystemView;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class PropiedadesFile implements Propiedades {

    // Cambia esta ruta por la de tu diapositiva de ayuda
    private static final String RUTA_AYUDA = "C:/Users/erick/Documents/Archivo.pps";

    @Override
    public void crearArchivos(String nombreArchivo) {
        try {
            File archivo = new File(nombreArchivo);
            if (archivo.createNewFile()) {
                TJOption.verDatos("Crear Archivo", "✅ Archivo creado: " + archivo.getAbsolutePath());
            } else {
                TJOption.mostrarError("⚠ El archivo ya existe: " + archivo.getAbsolutePath());
            }
        } catch (IOException e) {
            TJOption.mostrarError("❌ Error al crear archivo: " + e.getMessage());
        }
    }

    @Override
    public void existeArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        String mensaje = archivo.exists()
                ? "✅ El archivo existe\nRuta: " + archivo.getAbsolutePath()
                : "❌ El archivo NO existe en la ruta especificada";
        TJOption.verDatos("Verificar existencia", mensaje);
    }

    @Override
    public void eliminarArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists())
            TJOption.mostrarError("El archivo no existe");
        else {
            int respuesta = JOptionPane.showConfirmDialog(null,
                    "¿Seguro que desea eliminar?\n" + archivo.getAbsolutePath(),
                    "Eliminar archivo", JOptionPane.YES_NO_OPTION);
            if (respuesta == JOptionPane.YES_OPTION) {
                if (archivo.delete())
                    TJOption.verDatos("Eliminar", "✅ Archivo eliminado");
                else
                    TJOption.mostrarError("❌ No se pudo eliminar el archivo");
            }
        }
    }

    @Override
    public void crearCarpeta(String nombreCarpeta) {
        File carpeta = new File(nombreCarpeta);
        if (carpeta.mkdir())
            TJOption.verDatos("Crear Carpeta", "✅ Carpeta creada: " + carpeta.getAbsolutePath());
        else
            TJOption.mostrarError("❌ No se pudo crear la carpeta\n(verifique permisos o si ya existe)");
    }

    @Override
    public void renombrarArchivo(String nombreActual, String nombreNuevo) {
        File archivoActual = new File(nombreActual);
        File archivoNuevo = new File(nombreNuevo);

        if (!archivoActual.exists())
            TJOption.mostrarError("El archivo original no existe");
        else if (archivoNuevo.exists())
            TJOption.mostrarError("Ya existe un archivo con el nuevo nombre");
        else if (archivoActual.renameTo(archivoNuevo))
            TJOption.verDatos("Renombrar", "✅ Archivo renombrado a:\n" + archivoNuevo.getAbsolutePath());
        else
            TJOption.mostrarError("❌ No se pudo renombrar el archivo");
    }

    @Override
    public void listarArchivos(String rutaCarpeta) {

    }

    @Override
    public String Seleccionafile() {
        JFileChooser j = new JFileChooser();
        j.setDialogTitle("Seleccione un archivo");
        int opcion = j.showOpenDialog(null);

        String cad = "";
        if (opcion == JFileChooser.APPROVE_OPTION) {
            cad = j.getSelectedFile().getAbsolutePath();
        }
        return cad;
    }

    @Override
    public String seleccionarCarpeta() {
        JFileChooser selector = new JFileChooser(FileSystemView.getFileSystemView());
        selector.setDialogTitle("✅ Seleccione solo una carpeta");
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        selector.setMultiSelectionEnabled(false);

        int resultado = selector.showOpenDialog(null);
        String ruta = "";

        if (resultado == JFileChooser.APPROVE_OPTION)
            ruta = selector.getSelectedFile().getAbsolutePath();
        else
            TJOption.mostrarError("❌ No se seleccionó ninguna carpeta");
        return ruta;
    }

    @Override
    public void ayuda() {
        try {
            File archivoPowerPoint = new File(RUTA_AYUDA);
            // Verificar si el archivo existe
            if (archivoPowerPoint.exists())
                // Abrir archivo
                Desktop.getDesktop().open(archivoPowerPoint);
            else
                TJOption.mostrarError("Lo siento, el archivo no existe");
        } catch (IOException e) {
            TJOption.mostrarError("Error al abrir el archivo:\n" + e.getMessage());
        }
    }

    @Override
    public void mostrarPropiedades(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists())
            TJOption.mostrarError(archivo + "==>El archivo o directorio no existe");
        else {
            String info = "Nombre del archivo seleccionado: " + archivo.getName() + "\n"
                    + "Ruta absoluta: " + archivo.getAbsolutePath() + "\n"
                    + "¿Se puede leer? " + (archivo.canRead() ? "Sí" : "No") + "\n"
                    + "¿Se puede escribir? " + (archivo.canWrite() ? "Sí" : "No") + "\n"
                    + "¿Es un archivo? " + (archivo.isFile() ? "Sí" : "No") + "\n"
                    + "¿Es un directorio? " + (archivo.isDirectory() ? "Sí" : "No") + "\n"
                    + "Tamaño del archivo: " + archivo.length() + " bytes" + "\n"
                    + "¿Está oculto? " + (archivo.isHidden() ? "Sí" : "No");

            TJOption.verDatos("Propiedades del archivo", info);
        }
    }
}