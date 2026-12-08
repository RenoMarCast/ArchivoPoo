package Modelo;

public interface Propiedades {
    void crearArchivos(String nombreArchivo);

    void crearArchivo(String nombreArchivo);
    void existeArchivo(String nombreArchivo);
    void eliminarArchivo(String nombreArchivo);
    void crearCarpeta(String nombreCarpeta);
    void mostrarPropiedades(String nombreCarpeta);
    void renombrarArchivo(String nombreActual,String nombreNuevo);
    void listarArchivos(String rutaCarpeta);
    String Seleccionafile();
    String SeleccionarCarpeta();

    String seleccionarCarpeta();

    void ayuda();

}
