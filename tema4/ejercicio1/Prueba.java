package tema4.ejercicio1;

public class Prueba {
    static void main() {


        Incidencia i1 = new Incidencia("plato roto", Prioridad.ALTA);
        Incidencia i2 = new Incidencia("Accidente");
        Incidencia i3 = new Incidencia("Muerto");
        Incidencia i4 = new Incidencia("Pelea");
        Incidencia i5 = new Incidencia("Choque");
        Incidencia i6 = new Incidencia("Multa");

        i1.CerrarIncidencias();
        i2.CerrarIncidencias();
        i3.CerrarIncidencias();

        IO.println(i1);
        IO.println(i2);
        IO.println(i3);
        IO.println(i4);
        IO.println(i5);
        IO.println(i6);

        IO.println(Incidencia.getIncidenciasAbiertas());














    }
}
