public class Rectangle { 
    private double length;
    private double width;
    private String color;
    private boolean isFilled;

    public Rectangle() {
        this.length = 1;
        this.width = 1;
        this.color = "White";
        this.isFilled = false;
    }

    public Rectangle(double length, double width) {
        this.length=length;
        this.width=width;
        this.color = "white";
        this.isFilled = false;
    }

    public Rectangle(double length, double width, String color, boolean filled) {
        this.length=length;
        this.width=width;
        this.color = color;
        this.isFilled = filled;
    }

    public double getLength() { 
        return length; 
    }
    public double getWidth() {
        return width; 
    }
    public String getColor() {
        return color; 
    }
    public boolean getIsFilled() {
        return isFilled; 
    }

    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            this.length = 0;
        }
    }

    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        } else {
            this.width = 0;
        }
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setIsFilled(boolean filled) {
        this.isFilled = filled;
    }

    public double calculateArea() {
        return length * width;
    }

    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    public double calculateDiagonal() {
        return Math.sqrt(Math.pow(length, 2) + Math.pow(width, 2));
    }

    public boolean isSquare() {
        return length == width;
    }

    public void resize(double factor) {
        if (factor > 0) {
            length *= factor;
            width *= factor;
        } else {
            System.out.println("Resize factor >= 0");
        }
    }

    public String compare(Rectangle other) {
        double thisArea = this.calculateArea();
        double otherArea = other.calculateArea();

        if (thisArea > otherArea) {
            return "larger";
        } else if (thisArea < otherArea) {
            return "smaller";
        } else {
            return "equal";
        }
    }

    public void displayInfo() {
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Color: " + color);
        System.out.println("Filled: " + isFilled);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
        System.out.println("Diagonal: " + calculateDiagonal());
        System.out.println("Is Square: " + isSquare());
    }

    public static void main(String[] args) {
        
        Rectangle recta1 = new Rectangle();

        Rectangle recta2 = new Rectangle(10, 5);

        Rectangle recta3 = new Rectangle(7, 7, "blue", true);

        recta1.displayInfo();
        System.out.println(" ");
        recta2.displayInfo();
        System.out.println(" ");
        recta3.displayInfo();

        System.out.println(" ");
        System.out.println("rectangle 1 is square " + recta1.isSquare());
        System.out.println("rectangle 2 is square " + recta2.isSquare());
        System.out.println("rectangle 3 is square " + recta3.isSquare());

        System.out.println(" ");
        System.out.println("rect1 compared to rect2: " + recta1.compare(recta2));
        recta1.resize(3);
        recta1.displayInfo();
        
        System.out.println(" ");
        double totalArea = recta1.calculateArea() + recta2.calculateArea() + recta3.calculateArea();
        System.out.println("Total area of all rectangles: " + totalArea);

    }
}