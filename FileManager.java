import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "finance_data.txt";

    public static void save(ArrayList<Transaction> transactions) {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Transaction t : transactions) {
                writer.write(t.toFileString());
                writer.newLine();
            }

            writer.close();

            System.out.println("Данные успешно сохранены.");

        } catch (IOException e) {
            System.out.println("Ошибка сохранения файла.");
        }
    }

    public static ArrayList<Transaction> load() {

        ArrayList<Transaction> transactions = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return transactions;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(";");

                String type = parts[0];
                String category = parts[1];
                double amount = Double.parseDouble(parts[2]);
                String date = parts[3];

                transactions.add(new Transaction(type, category, amount, date));
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Ошибка загрузки файла.");
        }

        return transactions;
    }
}