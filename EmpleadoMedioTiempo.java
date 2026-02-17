

public class EmpleadoMedioTiempo extends Empleados 
{
    int horasTrbajadas;

 public EmpleadoMedioTiempo(String nombre, double salarioBase, int horasTrbajadas) 
    {
        super(nombre, salarioBase);
        this.horasTrbajadas = horasTrbajadas;
    }
    private int  calcularSalario(int salarioBase)
    {
        return (salarioBase * horasTrbajadas);

    }
}
