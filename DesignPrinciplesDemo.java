import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class DesignPrinciplesDemo {

    public static void main(String[] args) {

        Logger logger = new Logger();
        logger.log("INFO", "Application started");
        logger.log("WARNING", "Low memory");
        logger.log("ERROR", "Unexpected error");

        DatabaseService dbService = new DatabaseService();
        dbService.connect();

        NumberProcessor processor = new NumberProcessor();
        int[] numbers = { -2, 5, 0, 8, -1 };
        processor.processNumbers(numbers);

        int result = MathUtils.divide(10, 2);
        System.out.println("Division result: " + result);


        User user = new User("Sabina", "sabina@example.com");
        System.out.println(user.getName());

        ReportGenerator reportGenerator = new ReportGenerator();
        reportGenerator.generateReport();
    }
}



class Logger {
    public void log(String level, String message) {
        System.out.println(level + ": " + message);
    }
}


class AppConfig {
    public static final String CONNECTION_STRING =
            "Server=myServer;Database=myDb;User Id=myUser;Password=myPass;";
}

class DatabaseService {
    public void connect() {
        String connectionString = AppConfig.CONNECTION_STRING;
        System.out.println("Connected using: " + connectionString);
    }
}



class NumberProcessor {
    public void processNumbers(int[] numbers) {
        if (numbers == null || numbers.length == 0) return;

        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }
}

class MathUtils {
    public static int divide(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }
}



class User {
    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }
}


class SimpleFileReader {
    public String readFile(String filePath) throws IOException {
        return Files.readString(Path.of(filePath));
    }
}


class ReportGenerator {
    public void generateReport() {
        System.out.println("Report generated");
    }
}
