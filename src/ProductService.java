import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService {
    public static final Comparator<Product> BY_PRICE_DESC =
            Comparator.comparingDouble(Product::getPrice).reversed();

    public static final Comparator<Product> BY_NAME_ASC =
            Comparator.comparing(Product::getName);

    private final Map<String, Product> byCode = new HashMap<>();

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("product is null");
        }
        if (byCode.containsKey(product.getCode())) {
            throw new IllegalArgumentException("duplicate code: " + product.getCode());
        }
        byCode.put(product.getCode(), product);
    }

    public Optional<Product> findByCode(String code) {
        if (code == null || code.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(byCode.get(code.trim()));
    }

    public List<Product> listAll() {
        return new ArrayList<>(byCode.values());
    }

    public List<Product> listAllSorted(Comparator<Product> comparator) {
        List<Product> result = new ArrayList<>(byCode.values());
        result.sort(comparator != null ? comparator : BY_NAME_ASC);
        return result;
    }

    public List<Product> inStockSortedByPrice() {
        return byCode.values().stream()
                .filter(p -> p.getStock() > 0)
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .toList();
    }

    public double totalStockValue() {
        return byCode.values().stream()
                .mapToDouble(p -> p.getPrice() * p.getStock())
                .sum();
    }

    public Map<String, Long> countByCategory() {
        return byCode.values().stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
    }
}