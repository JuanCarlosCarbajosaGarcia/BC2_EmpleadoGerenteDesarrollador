public class Gerente extends Empleado{
    private double bono;
    //no cambia nada en este caso si los atributos de la superClase son protected en lugar de privated

    public Gerente(String nombre, double salario, String departamento, double bono) {
        super(nombre, salario, departamento);
        setBono(bono);
    }

    public double getBono() {
        return bono;
    }

    public void setBono(double bono) {
        if (bono < 0){
            System.out.println("Salario no puede ser negativo");
        }else {
            this.bono = bono;
        }
    }

    public double calcularSalarioTotal(){
        return getSalario()+getBono();
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Departamento: "+getDepartamento());
        System.out.println(calcularSalarioTotal());
    }
}
