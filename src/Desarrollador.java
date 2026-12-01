public class Desarrollador extends Empleado{
    private String lenguajeProgramacion;

    public Desarrollador(String nombre, double salario, String departamento, String lenguajeProgramacion) {
        super(nombre, salario, departamento);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    public String getLenguajeProgramacion() {
        return lenguajeProgramacion;
    }

    public void setLenguajeProgramacion(String lenguajeProgramacion) {
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Salario: "+getSalario());
        System.out.println("Departamento: "+getDepartamento());
        System.out.println("Lenguaje Programacion: "+getLenguajeProgramacion());
    }
}
