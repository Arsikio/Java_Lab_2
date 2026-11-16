import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FinanceReportProcessorTest {

    @Test
    void testGetPaymentsStartingWith() {
        // Подготовка
        Payment p1 = new Payment("Алексеев", 1, 1, 2023, 100);
        Payment p2 = new Payment("Борисов", 1, 1, 2023, 200);
        Payment p3 = new Payment("абрамов", 1, 1, 2023, 300); // С маленькой буквы
        Payment[] array = {p1, p2, p3};
        FinanceReport report = new FinanceReport("Автор", 1, 1, 2023, array);

        FinanceReport filteredReport = FinanceReportProcessor.getPaymentsStartingWith(report, 'А');

        assertEquals(2, filteredReport.getPaymentCount());
        assertEquals("Алексеев", filteredReport.getPayment(0).getFullName());
        assertEquals("абрамов", filteredReport.getPayment(1).getFullName());
    }

    @Test
    void testGetPaymentsLessThan() {
        Payment p1 = new Payment("Иванов", 1, 1, 2023, 5000); // 50 руб
        Payment p2 = new Payment("Петров", 1, 1, 2023, 15000); // 150 руб
        Payment p3 = new Payment("Сидоров", 1, 1, 2023, 9000); // 90 руб
        Payment[] array = {p1, p2, p3};
        FinanceReport report = new FinanceReport("Автор", 1, 1, 2023, array);

        FinanceReport filteredReport = FinanceReportProcessor.getPaymentsLessThan(report, 10000);

        assertEquals(2, filteredReport.getPaymentCount());
        assertEquals("Иванов", filteredReport.getPayment(0).getFullName());
        assertEquals("Сидоров", filteredReport.getPayment(1).getFullName());
    }

    @Test
    void testGetTotalPaymentOnDate() {
        Payment p1 = new Payment("Иванов", 15, 10, 2023, 1500);
        Payment p2 = new Payment("Петров", 15, 10, 2023, 2500);
        Payment p3 = new Payment("Сидоров", 16, 10, 2023, 1000);
        Payment p4 = new Payment("Смирнов", 15, 10, 2022, 5000);
        Payment[] array = {p1, p2, p3, p4};
        FinanceReport report = new FinanceReport("Автор", 1, 1, 2023, array);

        int total = FinanceReportProcessor.getTotalPaymentOnDate(report, "15.10.23");

        assertEquals(4000, total);
    }

    @Test
    void testGetMonthsWithoutPayments() {
        Payment p1 = new Payment("Иванов", 10, 1, 2023, 100);
        Payment p2 = new Payment("Петров", 15, 2, 2023, 200);
        Payment[] array = {p1, p2};
        FinanceReport report = new FinanceReport("Автор", 1, 1, 2023, array);

        java.util.List<String> months2023 = FinanceReportProcessor.getMonthsWithoutPayments(report, 2023);

        assertEquals(10, months2023.size());
        assertFalse(months2023.contains("Январь"));
        assertFalse(months2023.contains("Февраль"));
        assertTrue(months2023.contains("Март"));

        java.util.List<String> months2024 = FinanceReportProcessor.getMonthsWithoutPayments(report, 2024);

        assertEquals(12, months2024.size());
    }
}