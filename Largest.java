import java.util.Scanner;
public class Largest{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int largest = scan.nextInt();
        for(int i=1 ;i<largest;i++){
            if(num>largest){
                largest = num;
            }
        }
        System.out.println(largest);
        
    }
}