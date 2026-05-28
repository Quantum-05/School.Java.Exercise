import java.util.Scanner;
public class ArrayOper{
    
    public int sum(int[] number) {
        int sum = 0;
        for(int i = 0;i < number.length; i++){
            sum += number[i];
        }
        return sum;
    }
    
    public double average(int [] number){
        return (double) sum(number) / number.length;
    }
    
    public void maximum(int[] number){
        int max = number[0];
        for(int num : number){
            if(num > max){
                max = num;
            }
        }
        System.out.println("Maximum: "+max);
    }
    
    public void minimum(int[] number){
        int min = number[0];
        for(int num : number){
            if(num < min){
                min = num;
            }
        }
         System.out.println("Minimum: "+min);
    }

    public static void main(String [] args) {
       Scanner input = new Scanner(System.in);
       
       int[] number = new int[5]; //Declaration of array
       
       for(int i=0;i < number.length;i++){
        System.out.print("Enter a number "+(i+1)+" : ");
        number[i] = input.nextInt();
       }
       
       System.out.println("\n--- Your Numbers ---");
        System.out.print("[ ");
       for(int num : number){ //this explaing store number from num (int num = number)
           System.out.print(num +" ");    
       }
       System.out.print(" ]");
       
       
       ArrayOper answ = new ArrayOper();
       int result = answ.sum(number); 
       double avg = answ.average(number);
       
       System.out.println("\n--- Statistics ---");
       System.out.println("Sum: "+result);
       System.out.printf("Average: %.2f%n", avg);
       answ.maximum(number);
       answ.minimum(number);
       
    }
}