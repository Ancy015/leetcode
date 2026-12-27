public class Count {
    public static void main(String args[]){
        int count =0;
        int value = 1233345;
        while(value>0){
            int digit = value%10;
            if(digit==3){
                count++;}

                value = value/10;
        }
            System.out.println(count);
        }
    }

