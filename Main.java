import java.util.HashMap;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        HashMap<String,Double> cars = new HashMap<>();
        cars.put("Audi A8",28000.00);

        while(true){
            System.out.println("\n--- Car Management System ---");
            System.out.println("1.View Cars");
            System.out.println("2.Add Cars");
            System.out.println("3.Sell Cars");
            System.out.println("4.Purchase Cars");
            System.out.println("5.Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1 : System.out.println("\nAvailable Cars: ");
                if(cars.isEmpty()){
                    System.out.println("No Cars Available.");
                }else {
                    for (String name : cars.keySet()) {
                        System.out.println(name + " -> " + cars.get(name));
                    }
                }
                break;
                case 2:System.out.print("Enter car name: ");
                String carName = scanner.nextLine();
                System.out.print("Enter car price: ");
                double carPrice = scanner.nextDouble();
                scanner.nextLine();
                cars.put(carName,carPrice);
                System.out.println("Car Added Successfully");
                break;
                case 3: System.out.print("Enter car name to sell: ");
                String sellName = scanner.nextLine();
                if(cars.containsKey(sellName)) {
                    cars.remove(sellName);
                    System.out.println("Car sold successfully");
                }else {
                    System.out.println("Car not found.");
                }
                    break;
                case 4: System.out.println("Purchase option coming soon...");
                break;
                case 5: System.out.println("Existing program...");
                return;
                default: System.out.println("Invalid choice, try again...");
                }
                }
            }
        }