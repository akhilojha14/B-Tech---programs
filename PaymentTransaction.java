 import java.util.Scanner;

 class PaymentTransaction {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 5000;  

        System.out.print("Enter payment mode (Cash/Card/UPI/Wallet): ");
        String mode = sc.nextLine().trim();

        System.out.print("Enter transaction amount: ");
        double amount = sc.nextDouble();
        String transactionType = switch (mode.toLowerCase()) {
            case "cash" -> "Cash Withdrawal";
            case "card" -> "Card Payment";
            case "upi" -> "UPI Transfer";
            case "wallet" -> "Wallet Payment";
            default -> "Invalid Payment Mode";
        };

        if (transactionType.equals("Invalid Payment Mode")) {
            System.out.println(transactionType);
        } 
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } 
        else {
            balance -= amount;   
            System.out.println("Transaction Type: " + transactionType);
            System.out.println("Debited Amount: " + amount);
            System.out.println("Updated Balance: " + balance);
        }

        sc.close();  
    }
}