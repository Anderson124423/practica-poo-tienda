package tienda;

public class Producto {
    // Actividad 2: Atributos encapsulados (privados)
    private String nombre;
    private double precioBase;

    // Constructor para inicializar los atributos al crear un producto
    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    // Métodos Getter y Setter (Permiten asignar y consultar los datos protegidos)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    // Actividad 5: Método base que luego cambiará en las clases hijas (Polimorfismo)
    public double calcularPrecioFinal() {
        return this.precioBase; 
    }

    // Método para imprimir los datos con colores y ordenados
    public void mostrarDetalles() {
        // Códigos ANSI para colores en la consola
        String RESET = "\u001B[0m";
        String AZUL = "\u001B[34m";
        String VERDE = "\u001B[32m";
        String NEGRITA = "\u001B[1m";

        System.out.println(NEGRITA + "🛒 Producto: " + RESET + AZUL + nombre + RESET);
        System.out.printf("   💵 Precio Base: $%.2f%n", precioBase);
        System.out.printf("   " + VERDE + NEGRITA + "💰 Precio Final: $%.2f%n" + RESET, calcularPrecioFinal());
    }
}