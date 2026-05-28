public class Product {

   private String productCode;
   private String productName;
   private String category;
   private double unitPrice;
   private int quantityInStock;
   private int reorderLevel;

   public Product (){
      this.productCode = "Unknown";
      this.productName = "Unknown";
      this.category = "Unknown";
      this.unitPrice = 0;
      this.quantityInStock = 0;
      this.reorderLevel = 0;
   }

 public Product (String productCode,String productName,String category,double unitPrice,int quantityInStock){
 this.productCode = productCode;
 this.productName = productName;
 this.category = category;
 this.unitPrice = unitPrice;
 this.quantityInStock = quantityInStock;
 this.reorderLevel = 10;
 }

  public String getProductCode() {
	return productCode;
  }
  public String getProductName() {
	return productName;
  }
  public String getCategory() {
	return category;
  }
  public double getUnitPrice() {
	return unitPrice;
  }
  public int getQuantityInStock() {
	return quantityInStock;
  }
  public int getReorderLevel() {
	return reorderLevel;
  }
 

  public void setProductCode(String productCode){
	this.productCode = productCode;
  }
  public void setProductName(String productName){
	this.productName = productName;
  }
  public void setCategory(String category){
	this.category = category;
  }
  public void setUnitPrice(double unitPrice){
	  if(unitPrice > 0){
	      this.unitPrice = unitPrice;
	  }
	  else{
	      this.unitPrice = 0.0;
	  }
  }
  public void setQuantityInStock(int quantityInStock){
	  if(quantityInStock >= 0){
	     this.quantityInStock = quantityInStock;
	  }
	  else {
	     this.quantityInStock = 0;
	  }
  }
  public void setReorderLevel(int reorderLevel){
	  if(reorderLevel > 0){
	     this.reorderLevel = reorderLevel;
	  }
	  else {
	     this.reorderLevel = 0;
	  }
  }
public void addStock(int quantity){
 if(quantity > 0){
  quantityInStock += quantity;
   System.out.println(quantityInStock +" Quntity added");
 }
 else {
    System.out.println("No Quntity");
 }
}
public boolean sellProduct(int quantity){
  if(quantity <= quantityInStock){
     quantityInStock -=quantityInStock -= quantity;
        return true;
  }
  else {
    System.out.println("Stock is enough");
    return false;
  }
}
public double calculateStockValue() {
     return unitPrice * quantityInStock; 
}
public boolean needReorder() {
   if(quantityInStock <= reorderLevel){
	 return true;
   }
   else{
	 return false;
   }
}
public void applyDiscount (double percentage){
   double percentDisc = (percentage / 100);
   double result = unitPrice * percentDisc;
    unitPrice -= result;
    System.out.println("The Discount "+unitPrice);
}
public void dispalayProductInfo() {
  System.out.println("Product Code: "+productCode);
  System.out.println("Product Name: "+productName);
  System.out.println("Category: "+category);
  System.out.println("Unit Price: "+unitPrice);
  System.out.println("Quantity In Stock: "+quantityInStock);
  
}

   public static void main(String [] args){
       System.out.println("=== Product Inventory Exercise ===\n");

       Product product1 = new Product("PRD001","Laptop","Electronics",1500000,25);
         product1.dispalayProductInfo();

	System.out.println(" ");
       Product product2 = new Product("PRD002","Office Chair","Furniture",350000,8);
         product2.dispalayProductInfo();

	System.out.println(" ");
       Product product3 = new Product("PRD003","Notebook","Stationery",5000,100);
         product3.dispalayProductInfo();

	System.out.println(" ");
	boolean answ;
	answ = product1.sellProduct(20);
	System.out.println("Laptop sele success: "+answ);

	 boolean reorder;
	 reorder = product2.needReorder();
	 System.out.println("Office Chair needs reorder "+reorder);

	 product2.addStock(50);

	 product3.applyDiscount(15);

	System.out.println(" ");
	product1.dispalayProductInfo();
	System.out.println(" ");
	product2.dispalayProductInfo();
	System.out.println(" ");
	product3.dispalayProductInfo();

	System.out.println("\n=== Exercise Complete ===");
	 
   }
}
