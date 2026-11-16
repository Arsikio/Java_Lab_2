import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FinanceReportTest {

    @Test
    void testFinanceReportBasics() {
        Payment p1 = new Payment("Иванов", 1, 10, 2023, 5000);
        Payment p2 = new Payment("Петров", 2, 10, 2023, 8000);
        Payment[] paymentsArray = {p1, p2};

        FinanceReport report = new FinanceReport("Сидоров А.А.", 15, 10, 2023, paymentsArray);


        assertEquals("Сидоров А.А.", report.getAuthorFullName());
        assertEquals(15, report.getCreationDay());

        assertEquals(2, report.getPaymentCount());

        assertEquals("Петров", report.getPayment(1).getFullName());
    }

    @Test
    void testSetPayment() {
        Payment[] paymentsArray = new Payment[1];
        paymentsArray[0] = new Payment("Старый", 1, 1, 2023, 100);
        FinanceReport report = new FinanceReport("Автор", 1, 1, 2023, paymentsArray);

        Payment newPayment = new Payment("Новый", 2, 2, 2024, 200);
        report.setPayment(0, newPayment);

        assertEquals("Новый", report.getPayment(0).getFullName());
        assertEquals(200, report.getPayment(0).getAmount());
    }

    @Test
    void testIndexOutOfBoundsExceptions() {
        Payment[] paymentsArray = {new Payment("Иванов", 1, 1, 2023, 100)};
        FinanceReport report = new FinanceReport("Автор", 1, 1, 2023, paymentsArray);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            report.getPayment(5);
        });

        assertThrows(IndexOutOfBoundsException.class, () -> {
            report.setPayment(-1, new Payment());
        });
    }

    @Test
    void testCopyConstructorDeepCopy() {
        Payment originalPayment = new Payment("Иванов", 1, 1, 2023, 100);
        Payment[] array = {originalPayment};
        FinanceReport originalReport = new FinanceReport("Автор", 1, 1, 2023, array);

        FinanceReport copiedReport = new FinanceReport(originalReport);

        originalReport.getPayment(0).setAmount(9999);
        originalReport.getPayment(0).setFullName("Взломанный Плательщик");

        assertEquals("Иванов", copiedReport.getPayment(0).getFullName());
        assertEquals(100, copiedReport.getPayment(0).getAmount());

        // 5. Бонус: проверяем, что ссылки на объекты разные
        assertNotSame(originalReport.getPayment(0), copiedReport.getPayment(0));
    }
}