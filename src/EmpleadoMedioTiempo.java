class EmpleadoMedioTiempo extends Empleado {
    private int horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoMedioTiempo(int codigo, String nombre, String apellido, String cargo, int horasTrabajadas, double pagoPorHora) {
        super(codigo, nombre, apellido, cargo, 0);
        if (horasTrabajadas < 0 || pagoPorHora < 0)
            throw new IllegalArgumentException("Pago por hora y horas no pueden ser negativos");
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularSueldo() {
        return horasTrabajadas * pagoPorHora;
    }
}