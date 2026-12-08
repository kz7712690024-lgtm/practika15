import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductServiceTest {

    @Test
    void addsProductSuccessfully() {
        ProductService service = new ProductService();
        Product p = new Product("P1", "Tea", "Food", 150.0, 10);

        service.addProduct(p);

        assertEquals(1, service.listAll().size());
        assertEquals("Tea", service.findByCode("P1").orElseThrow().getName());
    }

    @Test
    void rejectsDuplicateCode() {
        ProductService service = new ProductService();
        service.addProduct(new Product("P1", "Tea", "Food", 100.0, 5));

        assertThrows(IllegalArgumentException.class, () ->
                service.addProduct(new Product("P1", "Milk", "Food", 150.0, 3)));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () ->
                new Product("P1", "Tea", "Food", -1.0, 5));
    }
}