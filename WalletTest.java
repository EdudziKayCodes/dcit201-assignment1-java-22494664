public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        show("Valid deposit of 8000", ama.deposit(8000), true);
        show("Invalid deposit of -50", ama.deposit(-50), false);
        show("Withdrawal with wrong PIN", ama.withdraw(100, "0000"), false);
        show("Successful withdrawal of 200", ama.withdraw(200, "1234"), true);
        show("Transfer of 300 to Kofi", ama.transfer(kofi, 300, "1234"), true);
        show("Withdrawal larger than balance", kofi.withdraw(1000, "5678"), false);
        show("Withdrawal above daily limit", ama.withdraw(4600, "1234"), false);
        show("PIN change", ama.changePin("1234", "4321"), true);
        show("Old PIN after change", ama.withdraw(10, "1234"), false);

        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid phone number caught: " + e.getMessage());
        }
        System.out.println();
        System.out.println(ama);
        System.out.println("Transactions: " + ama.getTransactionCount());
        System.out.println(kofi);
        System.out.println("Transactions: " + kofi.getTransactionCount());
    }
    private static void show(String test, boolean actual, boolean expected) {
        System.out.println(test + ": " + (actual ? "success" : "rejected")
        + (actual == expected ? "" : "  <-- UNEXPECTED"));
    }
}