class Expense {
    double amount;
    String category;
    String date;

    Expense(double amount, String category, String date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String toFileString() {
        return amount + "," + category + "," + date;
    }

    public static Expense fromString(String line) {
        String[] parts = line.split(",");
        return new Expense(
                Double.parseDouble(parts[0]),
                parts[1],
                parts[2]
        );
    }

    @Override
    public String toString() {
        return "Amount: " + amount +
                ", Category: " + category +
                ", Date: " + date;
    }
}