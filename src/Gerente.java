public class Gerente extends Empleado{
    private double bono;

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
        double salarioTotal=getSalario()+getBono();
        return salarioTotal;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Nombre: "+getNombre());
        System.out.println("Departamento: "+getDepartamento());
        System.out.println(calcularSalarioTotal());
    }
}
