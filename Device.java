public class Device {
  
    private String brand;
    private double price;
    private int batteryPercentage;
  
  
    public double getPrice() {return price;} // Returns the price of the device
    public String getBrand() { return brand; } // Returns the brand of the device
  
     public int getBatteryPercent() {return batteryPercentage; } // Return the Battery Percentage
  
    public void setPrice(double price) { // Set the price for the device
      this.price = price;
    }
  
     public void setBrand(String brand) { // Set the brand for the device
      this.brand = brand;
    }
  
     public void setBatteryPercent(int batteryPercentage) { // Changes/sets the battery percentage for the device
      this.batteryPercentage = batteryPercentage;
    }
  
    public Device() { // No-Parameter Constructor w/ Default Vales (Brand: Microsoft, Price: 999.99, Battery: 100%)
      this("Microsoft", 999.99, 100);
    }
  
    public Device(String brand, double price, int batteryPercentage) { // Parameter Constructor
   if (batteryPercentage < 0  || price < 0.00) { // Checks if battery percentage and price are NOT negative numbers
        System.out.println("Price and/or batteryPercentage is not valid");
     this.brand = brand;
     price = 0.00;
     batteryPercentage = 0;
      } else {
      this.brand = brand;
      this.price = price;
      this.batteryPercentage = batteryPercentage;
      }
  
     
    }
  public String toString() { // To-String Method
    return "Brand: " + brand +
    "\nPrice: " + price +
    "\nBattery Percentage: " + batteryPercentage;
  }
     
  }