package tienda;

// Actividad 4: Aplicación de la Herencia usando 'extends'
public class Alimento extends Producto {
    // Atributo propio de Alimento encapsulado
    private String fechaVencimiento;

    // Constructor que invoca al constructor padre usando super()
    public Alimento(String nombre, double precioBase, String fechaVencimiento) {
        super(nombre, precioBase);
        this.fechaVencimiento = fechaVencimiento;
    }

    // Getter y Setter (Actividad 2)
    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    // Actividad 5: Polimorfismo - Los alimentos tienen un 10% de descuento en la tienda
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 0.90;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("   📅 Vencimiento: " + fechaVencimiento);
    }
}