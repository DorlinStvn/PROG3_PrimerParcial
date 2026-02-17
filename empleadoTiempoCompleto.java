public class empleadoTiempoCompleto extends Empleados {

    private double bono;
    public empleadoTiempoCompleto(String nombre, double salarioBase, double bono) 
    {
        super(nombre, salarioBase);
    }
    private int calcularSalario()
    {
        return (salarioBase * horasTrabajadas);
    }

    @Override
    public String toString() {
        return "empleadoTiempoCompleto [bono=" + bono + ", getNombre()=" + getNombre() + ", getsalarioBase()="
                + getsalarioBase() + "]";
    }
    


    

    

    


}
