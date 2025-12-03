package task2;

public class Main {
    public static void main(String[] args) {

        Account acc = new Account("Umar", 500, "ACC123");

        try {
            acc.transfer(1000);

        } catch (NotEnoughMoneyException e) {
            System.out.println("Custom exception caught: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected exception occurred.");
        }

        finally {
            System.out.println("Current account: " + acc.getBalance());
        }
    }
}
