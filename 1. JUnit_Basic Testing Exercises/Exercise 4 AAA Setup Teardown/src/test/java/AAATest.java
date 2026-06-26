import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BankAccount {
    private int balance;
    BankAccount(int balance) { this.balance = balance; }
    void deposit(int amount) { balance += amount; }
    int getBalance() { return balance; }
}

class AAATest {
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount(1000);
    }

    @AfterEach
    void tearDown() {
        account = null;
    }

    @Test
    void testDeposit() {
        account.deposit(500);
        assertEquals(1500, account.getBalance());
    }
}
