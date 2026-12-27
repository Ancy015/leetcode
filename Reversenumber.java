public class Reversenumber {
    public static void main(String args[]){
        int number =12345;
        int answer = 0;
         while(number>0){
            int rev = number%10;
            answer = answer*10+rev;
         }


        System.out.println(answer);
    }
}
