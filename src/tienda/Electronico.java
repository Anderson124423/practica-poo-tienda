package tienda;

// Actividad 4: Aplicación de la Herencia usando 'extends'
public class Electronico extends Producto {
    private int garantiaMeses;

    // Constructor que invoca al constructor padre usando super()
    public Electronico(String nombre, double precioBase, int garantiaMeses) {
        super(nombre, precioBase); 
        this.garantiaMeses = garantiaMeses;
    }

    // Getter y Setter
    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    // Actividad 5: Polimorfismo - Suma el 13% de IVA al precio final
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.13;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("   🛡️  Garantía: " + garantiaMeses + " meses.");
    }
}