import java.util.Scanner;

class PaymentProcessor {
    public void paymentChoice(Vehicle vehicle, Scanner sc) {
        while (true) {
            System.out.println("You need to pay " + vehicle.calculateFee());
            System.out.println("How do you wish to proceed?");
            System.out.println("\n--- Payment menu ---");
            System.out.println("1. Cash");
            System.out.println("2. UPI");
            System.out.println("3. Card");

            int choicePayment = sc.nextInt();
            switch (choicePayment) {
                case 1: new cash().paymentMethod(vehicle, sc); return;
                case 2: new UPIPayment().paymentMethod(vehicle, sc); return;
                case 3: new CardPayment().paymentMethod(vehicle, sc); return;
                default: System.out.println("Wrong choice. Try again");
            }
        }
    }
}
