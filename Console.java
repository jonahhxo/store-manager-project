public class Console extends Device {

    /*
    Console Sub Class of Super Class Device (Console is-a Device)
    Has TWO methods to get if a CD is inside the console and how many controllers are connected
    Has TWO methods to set the value for when a CD is in or out of the console and to update the controllers connected
    Has a TO STRING method to format what is printed in the console
    */
    
      
      private boolean hasCD;
      private int howManyControllersConnected;
    
      public int getControllers() { return howManyControllersConnected;} // Gets how many controllers are connected to the console
    
      public boolean getCD() { return hasCD; } // Gets if there is a CD in the console
    
      public void setControllers(int howManyControllersConnected) { // Sets/Changes the value of controllers connected to the console
        if (howManyControllersConnected > 0) {
          this.howManyControllersConnected = howManyControllersConnected;
        }
      }
    
      public void setCD(boolean hasCD) { // Updates/Sets the status if there's a CD in the console or not
        this.hasCD = hasCD;
      }
    
      public Console() { // No Parameter Constructor (Defaul Values, Brand: Playstation, Price: 900.00, Percent: 100%, Controllers: 0, hasCD in: false)
        super("Playstation", 900.00, 100); // Calls the parameter constructor from the super class "Device"
        howManyControllersConnected = 0;
        hasCD = false;
      }

    
      public Console(String brand, double price, int batteryPercentage) { 
        super(brand, price, batteryPercentage); // Calls the parameter constructor from the super class "Device"
        howManyControllersConnected = 2;
        this.hasCD = false;
      }
    
       public String toString() { // To String Method
        return "Brand: " + getBrand() // Calls super class method getBrand
             + "\nPrice: $" + getPrice() // Calls super class method getPrie
             + "\nBattery Percentage: " + getBatteryPercent() + "%" // Calls super clas method Battery Percentage
             + "\nHas CD? " + hasCD
             + "\nHow many controllers connected? " + howManyControllersConnected;
      }
    }
    