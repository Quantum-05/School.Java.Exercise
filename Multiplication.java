import java.util.Scanner;
public class Multiplication{
    public void multipTable(int num) {
        for(int i = 1; i <= 12;i++){
            int result = num * i;
            System.out.printf("%d x %2d = %3d\n",num,i,result);
        }
    }
    
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int x = input.nextInt();
        
        Multiplication answer = new Multiplication();
        
        answer.multipTable(x);
    }
}