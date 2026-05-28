public class MobilePhone {
 
   private String brand;
   private String model;
   private double price;
   private int batteryLevel;
   private boolean isOn;

  public MobilePhone (){
    
   this.brand = "Unknown";
   this.model = "Unknown";
   this.price = 0;
   this.batteryLevel = 100;
   this.isOn = true;
  } 

  public MobilePhone(String brand,String model,double price) {
	  this.brand = brand;
	  this.model = model;
	  this.price = price;
	  this.batteryLevel = 100;
	  this.isOn = true;
  }

  public String getBrand() {
	  return brand;
  }
  public String getModel() {
	  return model;
  }
  public double getPrice () {
	  return price;
  }
  public int getBatteryLevel () {
	  return batteryLevel;
  }
  public boolean getIsOn () {
	  return isOn;
  }

  public void setBrand(String brand){
	this.brand = brand;
  }
  public void setModel(String model){
        this.model = model;
  }
  public void setPrice(double price){
	if(price >= 0){
	  this.price = price; 
	}
	else {
	  System.out.println("No price are maked");
	}
  }
  public void setBatteryLevel(int batteryLevel){
	  if(batteryLevel <= 100 && batteryLevel >= 0){
		  this.batteryLevel = batteryLevel;
	  }
	  else{
		  System.out.println("Battery are damage");
	  }
  }
  public void setIsOn(boolean isOn){
	  this.isOn = isOn;
  }

  public void turnOn() {
     if (batteryLevel >= 0) {
         this.isOn = true;
         System.out.println(brand + " " + model + " is ON.");
      }
     else {
            System.out.println( brand + " " + model + " is OFF. ");
      }
    }

  public void turnOff() {
      this.isOn = false;
      System.out.println(brand + " " + model + " is OFF.");
 }

 public void makeCall(String contactName) {
     if (!isOn) {
          System.out.println("No call is make Phone is OFF.");
          return;
      }
       if (batteryLevel >= 5) {
            System.out.println("Calling " + contactName );
            batteryLevel -= 5;
        }
       else {
            System.out.println(" Battery Level is low " + batteryLevel + "%. connect charge");
        }
    }

 public void chargeBattery(int minutes){
	int increaseCharge = minutes * 2;
	batteryLevel += increaseCharge;

	if(batteryLevel > 100){
	   this.batteryLevel = 100;
	}
	else{
	    this.batteryLevel = 75;
	}
 }

 public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price + " TZS");
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Power Status : " + (isOn ? "ON" : "OFF"));
    }
 public static void main(String [] args){
     
	 MobilePhone Phone1 = new MobilePhone();
            Phone1.displayInfo();

	System.out.println(" ");

	MobilePhone Phone2 = new MobilePhone("Samsung", "Galaxy S24", 2500000);
           Phone2.displayInfo();

	System.out.println(" ");
      Phone2.makeCall("Custumer Care");
      Phone2.makeCall("Ali Hamad");
      Phone2.makeCall("Kombo Alawi");
	Phone2.displayInfo();

	System.out.println(" ");
	Phone2.chargeBattery(10);
	Phone2.displayInfo();

 }
}
