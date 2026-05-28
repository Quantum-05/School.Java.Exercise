public class Employee{
    private String employeeId;
    private String fullName;
    private String department;
    private double basicSalary;
    private int yearsOfService;
    
    public Employee(){
        this.employeeId = "Unknown";
        this.fullName = "Unknown";
        this.department = "Unknown";
        this.basicSalary = 500000;
        this.yearsOfService = 1; 
    }
    
    public Employee(String Id,String name,String DP,double salary){
        this.employeeId = Id;
        this.fullName = name;
        this.department = DP;
        this.basicSalary = salary;
        this.yearsOfService = 1;
    }
    
    public String getEmployeeId(){
        return employeeId;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public double getBasicSalary() {
        return basicSalary;
    }
    
    public int getYearsOfService() {
        return yearsOfService;
    }
    
    public void setEmployeeId(String ID){
        this.employeeId = ID;
    }
    
    public void setFullName(String name){
        this.fullName = name;
    }
    
    public void setDepartment(String Dp){
        this.department = Dp;
    }
    
    public void setBasicSalary(double salary){
        if(salary >= 500000){
            this.basicSalary = salary;
        }
        else{
        System.out.println("Error Basic salary = 0");
        }
    }
    
    public void setYearsOfService(int years){
        if(years >= 0){
            this.yearsOfService = years;
        }
        else{
            this.yearsOfService = 0;
        }
    }
    
    public  double calculateBonus(){
        double parcentBonus = this.yearsOfService * 0.1;
        if(parcentBonus > 0.5){
            parcentBonus = 0.5;
        }
        return this.basicSalary * parcentBonus;
    }
    
    public double calculateNetSalary() {
        double tax = 0.15;
        return basicSalary + calculateBonus() - tax;
    }

    public void promote(String newDepartment, double salaryIncrease){
         if(salaryIncrease > 0){
            this.department = newDepartment;
            this.basicSalary += salaryIncrease;
            System.out.println(this.fullName + " is promote to " + newDepartment);
        } else {
            System.out.println("the salary that increase must be positive");

         }
 }
    
    public void displayPayslip() {
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Employee Name: "+fullName);
        System.out.println("Department Name: "+department);
        System.out.println("Salary: "+basicSalary);
        System.out.println("Years Of Service: "+yearsOfService);
        System.out.println("Bonus: "+calculateBonus());
        System.out.println("Net Salary: "+calculateNetSalary());
    }

    public static void main(String [] args) {
        System.out.println("=== Employee Payroll Exercise ===\n");
        
        Employee employ1 = new Employee("EMP001","ALI HASSAN","IT",1500000);
        
        Employee employ2 = new Employee("EMP002","FATMA SAID","HR",1200000);
        
        employ1.setYearsOfService(5);
        employ2.setYearsOfService(2);
        System.out.println(" ");
        employ1.displayPayslip();
        System.out.println(" ");
        employ2.displayPayslip();
        
	System.out.println(" ");
	employ1.promote("Senior IT", 300000);

        System.out.println(" ");
        employ1.displayPayslip();
    }
}



