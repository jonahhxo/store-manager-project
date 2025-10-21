public class Phone extends Device {

    /*
    Phone Sub Class of Super Class Device (Phone is-a Device)
    Has TWO methods to get if the USB port on the phone and if the camera is enabled
    Has TWO methods to set the value/update the value of the charge port and to update if the camera is enabled 
    Has a TO STRING method to format what is printed in the console
    */
      private String typeOfChargePort;
      private boolean isCameraEnabled;
    
      public String getChargePort() {return typeOfChargePort;} // Returns the charge port of the phone
      public boolean isCameraEnabled() {return isCameraEnabled;} // Returns if the Camera is enabled
      public void setCamera(boolean isCameraEnabled) {this.isCameraEnabled = isCameraEnabled;} // Sets the camera to be enabled or disabled
      public void setChargePort(String typeOfChargePort) {this.typeOfChargePort = typeOfChargePort;} // Sets the Charge Port for the Phone
      
      public Phone() { // No-Paramater Constructor (Default Values, Brand: Apple, Price: 999.99, Battery: 100%, Charge Port: USB-C, Camera: false)
        super("Apple", 999.99, 100); // Paramater Constructor from the super class "Device"
        typeOfChargePort = "USB-C";
        isCameraEnabled = false;
      }

      public Phone(String brand, double price, int batteryPercentage) {
        super(brand, price, batteryPercentage); // Paramater Constructor from the super class "Device"
        typeOfChargePort = "USB-C";
        isCameraEnabled = false;
      }
    
      public Phone(String brand, double price, int batteryPercentage, String typeOfChargePort, boolean isCameraEnabled) { // Parameter Constructor
        super(brand, price, batteryPercentage); // Paramater Constructor from the super class "Device"
        this.typeOfChargePort = typeOfChargePort;
        this.isCameraEnabled = isCameraEnabled;
       
      }
    
       public String toString() { // To String Method
        return "Brand: " + getBrand() // Calls super class getBrand method
             + "\nPrice: $" + getPrice() // Calls super class getPrice method
             + "\nBattery Percentage: " + getBatteryPercent() + "%" // calls super class getBatteryPercent method
             + "\nCharge Port: " + typeOfChargePort
             + "\nIs the Camera Enabled? " + isCameraEnabled;
      }
    }
    