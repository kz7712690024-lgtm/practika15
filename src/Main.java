import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Path CSV_PATH = Path.of("products.csv");

    public static void main(String[] args) {
        ProductService service = new ProductService();
        CsvStorage storage = new CsvStorage();

        if (Files.exists(CSV_PATH)) {
            try {
                for (Product p : storage.load(CSV_PATH)) {
                    service.addProduct(p);
                }
                System.out.println("Загружено товаров: " + service.listAll().size());
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("Ошибка загрузки CSV: " + e.getMessage());
            }
        }

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1" -> addProductInteractive(scanner, service);
                    case "2" -> printProducts(service.listAll());
                    case "3" -> printProducts(service.listAllSorted(ProductService.BY_PRICE_DESC));
                    case "4" -> printProducts(service.listAllSorted(ProductService.BY_NAME_ASC));
                    case "5" -> printReports(service);
                    case "6" -> saveProducts(storage, service);
                    case "0" -> {
                        saveProducts(storage, service);
                        System.out.println("Выход.");
                        return;
                    }
                    default -> System.out.println("Неверный пункт меню.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Каталог товаров ---");
        System.out.println("1. Добавить товар");
        System.out.println("2. Показать все");
        System.out.println("3. Сортировка по цене (убыв.)");
        System.out.println("4. Сортировка по названию (возр.)");
        System.out.println("5. Отчёты (Stream API)");
        System.out.println("6. Сохранить в products.csv");
        System.out.println("0. Сохранить и выйти");
        System.out.print("Выбор: ");
    }

    private static void addProductInteractive(Scanner scanner, ProductService service) {
        try {
            System.out.print("Код: ");
            String code = scanner.nextLine();
            System.out.print("Название: ");
            String name = scanner.nextLine();
            System.out.print("Категория: ");
            String category = scanner.nextLine();
            System.out.print("Цена: ");
            double price = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Остаток: ");
            int stock = Integer.parseInt(scanner.nextLine().trim());

            service.addProduct(new Product(code, name, category, price, stock));
            System.out.println("Товар добавлен.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }
        for (Product p : products) {
            System.out.printf("%s | %s | %s | %.2f | %d%n",
                    p.getCode(), p.getName(), p.getCategory(), p.getPrice(), p.getStock());
        }
    }

    private static void printReports(ProductService service) {
        System.out.println("В наличии (по цене):");
        printProducts(service.inStockSortedByPrice());
        System.out.printf("Общая стоимость остатков: %.2f%n", service.totalStockValue());
        System.out.println("По категориям: " + service.countByCategory());
    }

    private static void saveProducts(CsvStorage storage, ProductService service) {
        try {
            storage.save(CSV_PATH, service.listAll());
            System.out.println("Сохранено в " + CSV_PATH);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}