import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CsvStorage {
    private static final String DELIMITER = ";";

    public void save(Path path, Collection<Product> products) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Product p : products) {
            checkCleanText(p.getName(), "name");
            checkCleanText(p.getCategory(), "category");
            lines.add(String.join(
                    DELIMITER,
                    p.getCode(),
                    p.getName(),
                    p.getCategory(),
                    Double.toString(p.getPrice()),
                    Integer.toString(p.getStock())
            ));
        }
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public List<Product> load(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<Product> result = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank()) {
                continue;
            }
            int lineNumber = i + 1;
            String[] parts = line.split(DELIMITER, -1);
            if (parts.length != 5) {
                throw new IllegalArgumentException("Line " + lineNumber + ": expected 5 fields");
            }
            try {
                double price = Double.parseDouble(parts[3].trim());
                int stock = Integer.parseInt(parts[4].trim());
                result.add(new Product(parts[0], parts[1], parts[2], price, stock));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Line " + lineNumber + ": " + e.getMessage(), e);
            }
        }
        return result;
    }

    private void checkCleanText(String value, String field) {
        if (value.contains(DELIMITER) || value.contains("\n") || value.contains("\r")) {
            throw new IllegalArgumentException(field + " must not contain ';' or line breaks");
        }
    }
}