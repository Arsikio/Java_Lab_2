public class FinanceReportProcessor {
    public static FinanceReport getPaymentsStartingWith(FinanceReport report, char prefix) {
        int count = 0;
        char lowerPrefix = Character.toLowerCase(prefix);

        for (int i = 0; i < report.getPaymentCount(); i++) {
            Payment p = report.getPayment(i);
            String name = p.getFullName();

            if (name != null && !name.isEmpty() && Character.toLowerCase(name.charAt(0)) == lowerPrefix) {
                count++;
            }
        }

        Payment[] filteredPayments = new Payment[count];

        int index = 0;
        for (int i = 0; i < report.getPaymentCount(); i++) {
            Payment p = report.getPayment(i);
            String name = p.getFullName();

            if (name != null && !name.isEmpty() && Character.toLowerCase(name.charAt(0)) == lowerPrefix) {
                filteredPayments[index] = p;
                index++;
            }
        }

        return new FinanceReport(report.getAuthorFullName(), report.getCreationDay(),
                report.getCreationMonth(), report.getCreationYear(), filteredPayments);
    }


    public static FinanceReport getPaymentsLessThan(FinanceReport report, int maxAmount) {
        int count = 0;
        for (int i = 0; i < report.getPaymentCount(); i++) {
            if (report.getPayment(i).getAmount() < maxAmount) {
                count++;
            }
        }

        Payment[] filteredPayments = new Payment[count];

        int index = 0;
        for (int i = 0; i < report.getPaymentCount(); i++) {
            Payment p = report.getPayment(i);
            if (p.getAmount() < maxAmount) {
                filteredPayments[index] = p;
                index++;
            }
        }

        return new FinanceReport(report.getAuthorFullName(), report.getCreationDay(),
                report.getCreationMonth(), report.getCreationYear(), filteredPayments);
    }

    public static int getTotalPaymentOnDate(FinanceReport report, String dateString) {
        String[] parts = dateString.split("\\.");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int yearSuffix = Integer.parseInt(parts[2]);

        int totalAmount = 0;
        for (int i = 0; i < report.getPaymentCount(); i++) {
            Payment p = report.getPayment(i);
            if (p.getDay() == day && p.getMonth() == month && (p.getYear() % 100 == yearSuffix)) {
                totalAmount += p.getAmount();
            }
        }
        return totalAmount;
    }

    public static java.util.List<String> getMonthsWithoutPayments(FinanceReport report, int year) {
        String[] monthNames = {"Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
                "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"};
        boolean[] hasPayment = new boolean[12];

        for (int i = 0; i < report.getPaymentCount(); i++) {
            Payment p = report.getPayment(i);
            if (p.getYear() == year) {
                int m = p.getMonth();
                if (m >= 1 && m <= 12) {
                    hasPayment[m - 1] = true;
                }
            }
        }

        java.util.List<String> result = new java.util.ArrayList<>();
        for (int i = 0; i < 12; i++) {
            if (!hasPayment[i]) {
                result.add(monthNames[i]);
            }
        }
        return result;
    }
}
