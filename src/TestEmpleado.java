public class TestEmpleado {
    public static void main(String[] args) {
        Empleado empleados[] ={
                new Desarrollador("pedro", 2500.64, "IT", "JAVA"),
                new Gerente("Javier",4683.75,"Finanzas",316.25),
                new Desarrollador("Martinez",40.05,"IT","SCRATCH")
        };

        for(Empleado empleado:empleados){
            empleado.mostrarInformacion();
        }
    }
}
