import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GenerateInfoFiles {

    private static final String[] NOMBRES = {
        "Juan", "Ana", "Luis", "Carlos", "Maria", "Pedro", "Sofia", "Andres"
    };

    private static final String[] APELLIDOS = {
        "Perez", "Gomez", "Rodriguez", "Lopez", "Martinez", "Garcia"
    };

    public static void main(String[] args) {
        try {
            int cantidadProductos = 10;
            int cantidadVendedores = 5;
            int ventasPorVendedor = 10;

            createProductsFile(cantidadProductos);
            createSalesManInfoFile(cantidadVendedores);

            for (int i = 1; i <= cantidadVendedores; i++) {
                createSalesMenFile(ventasPorVendedor, "Vendedor" + i, i, cantidadProductos);
            }

            System.out.println("Archivos generados correctamente.");
        } catch (Exception e) {
            System.out.println("Error al generar archivos: " + e.getMessage());
        }
    }

    public static void createProductsFile(int productsCount) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("products.txt"));
        Random random = new Random();

        for (int i = 1; i <= productsCount; i++) {
            int price = random.nextInt(100) + 1;
            writer.write(i + ";Producto" + i + ";" + price);
            writer.newLine();
        }

        writer.close();
    }

    public static void createSalesManInfoFile(int salesmanCount) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("salesmen.txt"));
        Random random = new Random();

        for (int i = 1; i <= salesmanCount; i++) {
            String nombre = NOMBRES[random.nextInt(NOMBRES.length)];
            String apellido = APELLIDOS[random.nextInt(APELLIDOS.length)];

            writer.write("CC;" + i + ";" + nombre + ";" + apellido);
            writer.newLine();
        }

        writer.close();
    }

    public static void createSalesMenFile(int randomSalesCount, String name, long id, int maxProducts)
            throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("sales_" + id + ".txt"));
        Random random = new Random();

        writer.write("CC;" + id);
        writer.newLine();

        for (int i = 0; i < randomSalesCount; i++) {
            int productId = random.nextInt(maxProducts) + 1;
            int quantity = random.nextInt(20) + 1;

            writer.write(productId + ";" + quantity);
            writer.newLine();
        }

        writer.close();
    }
}
