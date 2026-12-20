public class Main {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante();
        e1.nombre = "Ana";
        e1.edad = 20;
        e1.carrera = "Ingeniería en Sistemas";
        e1.mostrarInformacion();

        Estudiante e2 = new Estudiante();
        e2.nombre = "Sandra";
        e2.edad = 31;
        e2.carrera = "Tecnologías de la Información";
        e2.mostrarInformacion();
    }
}
