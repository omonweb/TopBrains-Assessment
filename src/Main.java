import com.bank.model.Account;
import com.bank.service.BankService;
import com.bank.exception.*;

public class Main {

    public static void main(String[] args) {

        Account account = new Account(40000, true);
        BankService bankService = new BankService();

        try {
            bankService.withdraw(account, 4000);
        }
        catch (InvalidAmountException |
               LimitExceededException |
               AccountInactiveException |
               InsufficientBalanceException e) {

            System.out.println("Transaction Failed: " + e.getMessage());
        }
        finally {
            System.out.println("Transaction process completed.");
        }
    }
}