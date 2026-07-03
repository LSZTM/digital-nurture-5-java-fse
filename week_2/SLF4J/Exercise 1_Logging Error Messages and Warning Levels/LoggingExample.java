import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingExample {
    private static final Logger logger = LoggerFactory.getLogger(LoggingExample.class);

    public static void main(String[] args) {
        int balance = 500;
        int withdrawAmount = 1000;
        if (withdrawAmount > balance) {
            logger.warn("Withdrawal amount is greater than balance");
        }
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            logger.error("Error occurred while dividing number", e);
        }
    }
}
