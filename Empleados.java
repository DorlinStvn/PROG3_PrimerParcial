public class Empleados 
{

    private  String nombre;
    private double salarioBase;

    public Empleados (String nombre, double salarioBase)
    {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }
     
    public String getNombre() 
    {
        return nombre;
    }
    public double getsalarioBase()
    {
        return salarioBase;
    }

    private double calcularSalario(Empleados empleados)
    {
        return empleados.salarioBase;
    }

    


}
