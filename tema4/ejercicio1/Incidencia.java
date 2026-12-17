package tema4.ejercicio1;

public class Incidencia {
    //MIEMBROS DE CLASE
    private static int contadorIncidencias = 0;
    private static int incidenciasAbiertas = 0;

    //----------------------------------------------------------------------------------

    //CONSTANTES DE CLASE
    private static String constante = " MEDIA ";

    //----------------------------------------------------------------------------------

    //ATRIBUTOS
    private int id;
    private String descripcion;
    private boolean abierta;
    private Prioridad tipo;

    //----------------------------------------------------------------------------------------------------

    //CONSTRUCTORES


    public Incidencia( String descripcion) {
        this.descripcion = descripcion;
        this.tipo = Prioridad.valueOf(constante);
        this.abierta = true;
        contadorIncidencias++;
        incidenciasAbiertas++;
        id = contadorIncidencias;

    }

    public Incidencia(String descripcion, Prioridad tipo) {
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.abierta = true;
        contadorIncidencias++;
        incidenciasAbiertas++;
        id = contadorIncidencias;


    }

    //-----------------------------------------------------------------------------------------------------------

    //GETTER

    public Prioridad getTipo() {
        return tipo;
    }

    public boolean isAbierta() {
        return abierta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getId() {
        return id;
    }

    public static int getIncidenciasAbiertas() {
        return incidenciasAbiertas;
    }

    //-----------------------------------------------------------------------------------------------------

    //SETTER

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setTipo(Prioridad tipo) {
        this.tipo = tipo;
    }

    //---------------------------------------------------------------------------------------------------

    //TOSTRING

    @Override
    public String toString() {
        return "Incidencia{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", abierta=" + abierta +
                ", tipo=" + tipo +
                '}';
    }
    //----------------------------------------------------------------------------------------

    //METODOS
    public void CerrarIncidencias(){
        if(abierta){
            abierta = false;
            incidenciasAbiertas--;
        }
    }
}
