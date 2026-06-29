package tienda;

public class Principal {
    public static void main(String[] args) {
        // Colores ANSI para la presentación de la consola
        String RESET = "\u001B[0m";
        String AMARILLO = "\u001B[33m";
        String CIAN = "\u001B[36m";
        String ROJO = "\u001B[31m";
        String NEGRITA = "\u001B[1m";

        System.out.println(AMARILLO + NEGRITA + "=========================================================" + RESET);
        System.out.println(AMARILLO + NEGRITA + "       ✨ INSTITUTO NACIONAL DE SONZACATE ✨             " + RESET);
        System.out.println(AMARILLO + NEGRITA + "         SISTEMA DE GESTIÓN DE INVENTARIO                " + RESET);
        System.out.println(AMARILLO + NEGRITA + "=========================================================" + RESET);

        // Actividad 6: Creación de objetos de tipo Electrónico (3 productos)
        Electronico e1 = new Electronico("Laptop HP Pavilion", 550.0, 12);
        Electronico e2 = new Electronico("Teléfono Samsung Galaxy", 299.99, 24);
        Electronico e3 = new Electronico("Smart TV LG 4K 50\"", 420.0, 12);

        // Actividad 6: Creación de objetos de tipo Alimento (3 productos)
        Alimento a1 = new Alimento("Leche Sula 1L", 2.50, "15/08/2026");
        Alimento a2 = new Alimento("Arroz San Pedro 1lb", 1.25, "20/12/2027");
        Alimento a3 = new Alimento("Café Listo Instantáneo", 3.75, "05/05/2028");

        // --- SECCIÓN DE ELECTRÓNICOS ---
        System.out.println("\n" + CIAN + NEGRITA + "📱 [SECCIÓN] PRODUCTOS ELECTRÓNICOS (Aplica +13% IVA)" + RESET);
        System.out.println("---------------------------------------------------------");
        e1.mostrarDetalles();
        System.out.println("---------------------------------------------------------");
        e2.mostrarDetalles();
        System.out.println("---------------------------------------------------------");
        e3.mostrarDetalles();
        System.out.println("---------------------------------------------------------");

        // --- SECCIÓN DE ALIMENTOS ---
        System.out.println("\n" + ROJO + NEGRITA + "🍏 [SECCIÓN] ALIMENTOS Y PERECEDEROS (Aplica -10% Descuento)" + RESET);
        System.out.println("---------------------------------------------------------");
        a1.mostrarDetalles();
        System.out.println("---------------------------------------------------------");
        a2.mostrarDetalles();
        System.out.println("---------------------------------------------------------");
        a3.mostrarDetalles();
        System.out.println("=========================================================");
    }
}