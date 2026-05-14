import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        FinanceManager manager = new FinanceManager();

        manager.setTransactions(FileManager.load());

        int choice;

        do {

            System.out.println("\n============================");
            System.out.println(" УЧЕТ ДОХОДОВ И РАСХОДОВ ");
            System.out.println("============================");
            System.out.println("1. Добавить доход");
            System.out.println("2. Добавить расход");
            System.out.println("3. Показать операции");
            System.out.println("4. Удалить операцию");
            System.out.println("5. Показать баланс");
            System.out.println("6. Поиск по категории");
            System.out.println("7. Сохранить данные");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addOperation(scanner, manager, "Доход");
                    break;

                case 2:
                    addOperation(scanner, manager, "Расход");
                    break;

                case 3:
                    manager.showTransactions();
                    break;

                case 4:

                    manager.showTransactions();

                    System.out.print("Введите номер операции: ");
                    int index = scanner.nextInt();

                    manager.deleteTransaction(index - 1);
                    break;

                case 5:
                    manager.showBalance();
                    break;

                case 6:

                    System.out.print("Введите категорию: ");
                    String category = scanner.nextLine();

                    manager.searchByCategory(category);
                    break;

                case 7:
                    FileManager.save(manager.getTransactions());
                    break;

                case 0:
                    FileManager.save(manager.getTransactions());
                    System.out.println("Программа завершена.");
                    break;

                default:
                    System.out.println("Неверный пункт меню.");
            }

        } while (choice != 0);

        scanner.close();
    }

    public static void addOperation(Scanner scanner, FinanceManager manager, String type) {

        System.out.print("Введите категорию: ");
        String category = scanner.nextLine();

        System.out.print("Введите сумму: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Введите дату: ");
        String date = scanner.nextLine();

        Transaction transaction = new Transaction(type, category, amount, date);

        manager.addTransaction(transaction);
    }
}