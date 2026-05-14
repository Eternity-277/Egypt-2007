import java.util.ArrayList;

public class FinanceManager {

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        System.out.println("Операция успешно добавлена!");
    }

    public void showTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("Список операций пуст.");
            return;
        }
System.out.println("\n===== СПИСОК ОПЕРАЦИЙ =====");

        for (int i = 0; i < transactions.size(); i++) {
            System.out.println((i + 1) + ". " + transactions.get(i));
        }
    }

    public void deleteTransaction(int index) {

        if (index < 0 || index >= transactions.size()) {
            System.out.println("Неверный номер операции.");
            return;
        }

        transactions.remove(index);
        System.out.println("Операция удалена.");
    }

    public void showBalance() {

        double income = 0;
        double expense = 0;

        for (Transaction t : transactions) {

            if (t.getType().equalsIgnoreCase("Доход")) {
                income += t.getAmount();
            } else {
                expense += t.getAmount();
            }
        }
        double balance = income - expense;

        System.out.println("\n===== БАЛАНС =====");
        System.out.println("Доходы: " + income + " сом");
        System.out.println("Расходы: " + expense + " сом");
        System.out.println("Баланс: " + balance + " сом");
    }

    public void searchByCategory(String category) {

        boolean found = false;

        System.out.println("\n===== ПОИСК =====");

        for (Transaction t : transactions) {

            if (t.getCategory().equalsIgnoreCase(category)) {
                System.out.println(t);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Ничего не найдено.");
        }
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }
}