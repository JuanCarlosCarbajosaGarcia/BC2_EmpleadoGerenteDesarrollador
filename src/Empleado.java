public abstract class Empleado {
    protected String nombre;
    protected double salario;
    protected String departamento;

    public Empleado(String nombre, double salario, String departamento) {
        setNombre(nombre);
        setSalario(salario);
        setDepartamento(departamento);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario <= 0) {
            throw new IllegalArgumentException("Salario no puede ser menor que 0");
        }else {
            this.salario = salario;
        }
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public abstract void mostrarInformacion();
}