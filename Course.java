public class Course {

    private String courseCode;
    private String courseName;
    private String instructorName;
    private int creditHouse;
    private int maxCapacity;
    private int enrolledStudents;
    private boolean isActive;
    
    public Course() {
        this.courseCode = "Unknown";
        this.courseName = "Unknown";
        this.instructorName = "Unknown";
        this.creditHouse = 0;
        this.maxCapacity = 0;
        this.enrolledStudents = 0;
        this.isActive = true;
    }
    
    public Course(String code,String Name,int credit,int Capacity) {
        this.courseCode = code;
        this.courseName = Name;
        this.instructorName = "Unknown";
        this.creditHouse = credit;
        this.maxCapacity = Capacity;
        this.enrolledStudents = 0;
        this.isActive = true;
    }
    
    public String getCourseCode() {
        return courseCode;    
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public String getInstructorName() {
        return instructorName;
    }
    
    public int getCreditHouse() {
        return creditHouse;
    }
    
    public int getMaxCapacity() {
        return maxCapacity;
    }
    
    public int getEnrolledStudents() {
        return enrolledStudents;
    }
    
     public boolean getIsActive() {
        return isActive;
    }
    
    public void setCourseCode(String code){
        this.courseCode = code;
    }
    
    public void setCourseName(String name){
        this.courseName = name;
    }
    
    public void setInstructorName(String instructor){
        this.courseCode = instructor;
    }
    
    public void setCreditHouse(int credit){
        if (credit >= 1 && credit <= 6) {
            this.creditHouse = credit;
        }
        else {
            this.creditHouse  = 0;
        }
    }
    
    public void setMaxCapacity(int capacity){
        if (maxCapacity > 0) {
            this.maxCapacity = capacity;
        } 
        else {
            this.maxCapacity = 0;
        }
    }

    public void setEnrolledStudents(int enrolled){
        this.enrolledStudents = enrolled;
    }
    
    public void setIsActive(boolean active){
        this.isActive = active;
    
    }
    
    public void assignInstructor(String name) {
        this.instructorName = name;
        System.out.println("Instructor " + name + " assigned to " + courseCode);
    }
    
    public boolean enrollStudent() {
        if(isActive){
            System.out.println("You are Enroll to "+courseCode);
            return true;
        } 
        else if(!isActive) {
            System.out.println("You are not Enroll to " + courseCode );
            return false;
        }
        if (!isFull()) {
            return true;
        } else {
            return false; 
        }
    }
    
    public void dropStudent() {
        if (this.enrolledStudents > 0) {
            this.enrolledStudents -= this.enrolledStudents;
            System.out.println("A student dropped to course " + courseCode);
        } else {
            System.out.println("No students are enrolled in " + courseCode);
        }
    }

    public int getAvailableSeats() {
        return this.maxCapacity - this.enrolledStudents;
    }

    public boolean isFull() {
        if(this.enrolledStudents >= this.maxCapacity){
            return true;
        } else {
            return false; 
         }
    }
    
    public void cancelCourse() {
        if (this.enrolledStudents == 0) {
            this.isActive = false;
            System.out.println("Course " + courseCode + " has been successfully canceled.");
        } else {
            System.out.println("Error: Cannot cancel " + courseCode + ". Students are currently enrolled.");
        }
    }
    
     public void displayCourseInfo() {
        System.out.println("Course Code: "+courseCode);
        System.out.println("Course Name: "+courseName);
        System.out.println("Instructor : "+instructorName);
        System.out.println("Credit Hours: "+creditHouse);
        System.out.println("Available Seats: "+getAvailableSeats());
        System.out.println("Course Status: "+(isActive ? "ACTIVE" : "INACTIVE"));
        System.out.println("Is Course Full: "+(isFull() ? "YES" : "NO"));
    }
    
    public static void main(String[] args) {
        System.out.println("=== University Course Exercise ===\n");

        Course cours1 = new Course("PT821", "Object Oriented programming", 3,40);

        Course cours2 = new Course("PT822", "Database Systems", 3, 35);
        
        cours1.assignInstructor("Mr Pandu Ali");
        cours2.assignInstructor("Mr Muhammed Juma");
        
        int enrolledStud = 0;
        for (int i = 0; i < 38; i++) {
            if (cours1.enrollStudent()) {
                enrolledStud++;
            }
        }

        cours1.displayCourseInfo();
        System.out.println(" ");
        cours2.displayCourseInfo();
        
        System.out.println(" ");
       System.out.println("The Seats that Available is "+cours1.getAvailableSeats());
    
        for (int i = 1; i <= 5; i++) {
            boolean success = cours1.enrollStudent();
            if (success) {
                System.out.println("Student " + i + ": Enrollment successful.");
            } else {
                System.out.println("Student " + i + ": Enrollment failed not Capacity Available.");
            }
        }
        
        System.out.println(" ");
        System.out.println("Is Course 1 Full " + cours1.isFull());
        
        System.out.println(" ");
        cours1.dropStudent();
        cours1.dropStudent();
        cours1.dropStudent();
        
        System.out.println(" ");
        System.out.println("Final Note ");
        cours1.displayCourseInfo();
        System.out.println(" ");
        cours2.displayCourseInfo();
    } 
    
}

