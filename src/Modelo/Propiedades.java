package Modelo;

public interface Propiedades {
    void crearArchivos(String nombreArchivo);
    void existeArchivo(String nombreArchivo);
    void eliminarArchivo(String nombreArchivo);
    void crearCarpeta(String nombreCarpeta);
    void renombrarArchivo(String nombreActual, String nombreNuevo);
    void listarArchivos(String rutaCarpeta);
    void mostrarPropiedades(String nombreArchivo);
    String Seleccionafile();
    String seleccionarCarpeta();
    void ayuda();
}