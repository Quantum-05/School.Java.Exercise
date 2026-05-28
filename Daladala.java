//add attribute
public class Daladala{
   private String plateNumber;
   private String routeName;
   private int capacity;
   private int currentPassengers;

//create construtors
  public Daladala(String plateNumber, String routeName, int capacity) {
    this.plateNumber = plateNumber;
    this.routeName = routeName;
    this.capacity = capacity;
    this.currentPassengers = 0;
  }

//Adding getter for all attributes
 public String getPlateNumber() {
   return plateNumber;
 }
 public void setPlateNumber(String plateNumber){
   this.plateNumber = plateNumber;
 }
 public String getrouteName(){
   return routeName;
 }
 public void setrouteName() {
   this.routeName = routeName;
 }
 public int getcapacity() {
   return capacity;
 }
 public void setcapacity() {
   this.capacity = capacity;
 }
 public int getcurrentPassengers() {
   return currentPassengers;
 }
 public boolean boardPassengers(int count){
	 if (currentPassengers + count <= capacity){
		 currentPassengers += count;
		 return true;
	 }
	 else {
		 return false;
	 }
 }
 public boolean alightPassengers(int count){
	 if (count <= currentPassengers){
	     currentPassengers -= count;
	     return true;
	 }
	 else {
	     System.out.println("Error: Not enough passengers to alight.");
	     return false;
	 }
 }
  public static void main(String [] args){
	Daladala dala1 = new Daladala ("T123ABC","Downtown to uptwon",30);
	Daladala dala2 = new Daladala ("T456DEF","Eastiside to Westside",20);
	
	dala1.boardPassengers(25);
	dala2.boardPassengers(5);

	System.out.println("After alighting:");
	System.out.println("Daladala 1 - Current Passengers: "+dala1.getcurrentPassengers());
	System.out.println("Daladala 2 - Current Passengers: "+dala2.getcurrentPassengers());
  } 
}
