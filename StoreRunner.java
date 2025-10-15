import java.util.Scanner;
 /*
   This is the tester class. Everything from the other classes run here and is created here for testing.
   The user also has to answer interactive questions via the scanner class.
    */
public class StoreRunner {
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);  // Creates Scanner Object
    System.out.print("What type of device are you interested in purchasing today?\n1 for a Phone\n2 for a Console.\n "); // Asks what device wish to be created
    int deviceSelected = input.nextInt();
    System.out.print("Enter a brand name for the device you wish to purchase: "); // Brand 
    String brandName = input.next();
    System.out.print("Pick a price for the device (must be in decimal form. ex 99.99): "); // Price (in decimal)
    double selectedPrice = input.nextDouble();
    int randomStartPercentage = (int)(Math.random() * (100 - 0 + 1)) + 0; // Calculates a random number for the starting battery percentage
    if (deviceSelected == 1) { // Checks what device was selected (Phone or Console) & asks questions based on it
      System.out.println("Select a Charge Port for the Phone (USB-C, USB-B- USB-A, etc): ");
      String selectedCharge = input.next();
      System.out.println("Will the camera be enabled at the start? (true/false -- case sensitive) ");
      boolean startingCamera = input.nextBoolean();
      Phone a = new Phone(brandName, selectedPrice, randomStartPercentage, selectedCharge, startingCamera);
      System.out.print(a); // Prints object info
    } else {
 System.out.println("How many controllers are connected to this console? Must be a valid number.: ");
      int controllersConnectedAmt = input.nextInt();
      System.out.println("Is there a CD already inside the console? (true/false -- case sensitive) ");
      boolean isCD = input.nextBoolean();
      Console b = new Console(brandName, selectedPrice, randomStartPercentage, controllersConnectedAmt, isCD);
      System.out.print(b);     // Prints object info
    }

  Phone c = new Phone(); // New Phone so the price can be set using the scanner
  System.out.println("\nSet a new price for a NEW phone (different): "); 
  double newPriceForPhone = input.nextDouble();
  if (newPriceForPhone > 0.00) {
    c.setPrice(newPriceForPhone); // Sets price if the number isn't negative
    System.out.println(c); // Prints Object Info
  }
  Console d = new Console();
  System.out.println("Get the controllers connected for the " + d.getBrand() + ": " + d.getControllers()); // Returns the controllers connected
  Device e = new Device("Brand Example", 99.99, 69);
  System.out.println(d); // Prints Object Info




    // Closes the Scanner object
    input.close();
    
  }
}