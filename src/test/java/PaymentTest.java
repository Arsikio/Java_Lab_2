import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentTest {
    @Test
    void testPaymentConstructorAndGetters() {
        Payment p = new Payment("Иванов Иван", 15, 10, 2023, 15050);
        assertEquals("Иванов Иван", p.getFullName());
        assertEquals(15, p.getDay());
        assertEquals(10, p.getMonth());
        assertEquals(2023, p.getYear());
        assertEquals(15050, p.getAmount());
    }

    @Test
    void testPaymentSetters() {
        Payment p = new Payment();
        p.setFullName("Петров Петр");
        p.setAmount(5000);

        assertEquals("Петров Петр", p.getFullName());
        assertEquals(5000, p.getAmount());
    }

    @Test
    void testEqualsAndHashCode() {
        Payment p1 = new Payment("Сидоров", 1, 1, 2020, 1000);
        Payment p2 = new Payment("Сидоров", 1, 1, 2020, 1000);
        Payment p3 = new Payment("Иванов", 1, 1, 2020, 1000);

        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());

        assertNotEquals(p1, p3);
    }
}
