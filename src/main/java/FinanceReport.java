public class FinanceReport {
    private Payment[] payments;
    private String authorFullName;
    private int creationDay;
    private int creationMonth;
    private int creationYear;

    public FinanceReport(String authorFullName, int creationDay, int creationMonth, int creationYear, Payment[] payments) {
        this.authorFullName = authorFullName;
        this.creationDay = creationDay;
        this.creationMonth = creationMonth;
        this.creationYear = creationYear;
        this.payments = payments;
    }


    public FinanceReport(FinanceReport original) {
        this.authorFullName = original.authorFullName;
        this.creationDay = original.creationDay;
        this.creationMonth = original.creationMonth;
        this.creationYear = original.creationYear;

        this.payments = new Payment[original.payments.length];

        for (int i = 0; i < original.payments.length; i++) {
            Payment p = original.payments[i];
            this.payments[i] = new Payment(p.getFullName(), p.getDay(), p.getMonth(), p.getYear(), p.getAmount());
        }
    }

    public String getAuthorFullName() { return authorFullName; }
    public void setAuthorFullName(String authorFullName) { this.authorFullName = authorFullName; }

    public int getCreationDay() { return creationDay; }
    public void setCreationDay(int creationDay) { this.creationDay = creationDay; }

    public int getCreationMonth() { return creationMonth; }
    public void setCreationMonth(int creationMonth) { this.creationMonth = creationMonth; }

    public int getCreationYear() { return creationYear; }
    public void setCreationYear(int creationYear) { this.creationYear = creationYear; }



    public int getPaymentCount() {
        return this.payments.length;
    }

    public Payment getPayment(int index) {
        if (index < 0 || index >= this.payments.length) {
            throw new IndexOutOfBoundsException("Ошибка: Индекс платежа выходит за границы массива!");
        }
        return this.payments[index];
    }

    public void setPayment(int index, Payment payment) {
        if (index < 0 || index >= this.payments.length) {
            throw new IndexOutOfBoundsException("Ошибка: Индекс платежа выходит за границы массива!");
        }
        this.payments[index] = payment;
    }

    @Override
    public String toString() {
        String header = String.format("[Автор: %s, дата: %02d.%02d.%d, Платежи: [\n",
                authorFullName, creationDay, creationMonth, creationYear);

        StringBuilder sb = new StringBuilder(header);

        for (int i = 0; i < payments.length; i++) {
            Payment p = payments[i];

            int rubles = p.getAmount() / 100;
            int kopecks = p.getAmount() % 100;

            String paymentStr = String.format("Плательщик: %s, дата: %02d.%02d.%d сумма: %d руб. %02d коп.\n",
                    p.getFullName(), p.getDay(), p.getMonth(), p.getYear(), rubles, kopecks);

            sb.append(paymentStr);
        }

        sb.append("]]");

        return sb.toString();
    }
}
