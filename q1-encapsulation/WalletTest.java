
// Name: Owiredu Gabriel
// Student ID: 22445938
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
                "Owiredu Gabriel", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Ama Mensah", "0559876543", "5678");

        System.out.println("VALID DEPOSIT: " + wallet1.deposit(7000));
        System.out.println("INVALID DEPOSIT: " + wallet1.deposit(-100));

        System.out.println("WRONG PIN WITHDRAWAL: "
                + wallet1.withdraw(500, "9999"));

        System.out.println("SUCCESSFUL WITHDRAWAL: "
                + wallet1.withdraw(1000, "1234"));

        System.out.println("SUCCESSFUL TRANSFER: "
                + wallet1.transfer(wallet2, 500, "1234"));

        System.out.println("WITHDRAWAL ABOVE BALANCE: "
                + wallet1.withdraw(10000, "1234"));

        System.out.println("DAILY LIMIT EXCEEDED: "
                + wallet1.withdraw(4000, "1234"));

        System.out.println("PIN CHANGE: "
                + wallet1.changePin("1234", "4321"));

        System.out.println("INVALID NEW PIN: "
                + wallet1.changePin("4321", "12"));

        try {
            MoMoWallet invalidWallet = new MoMoWallet("Test", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("INVALID PHONE CAUGHT: " + e.getMessage());
        }

        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
