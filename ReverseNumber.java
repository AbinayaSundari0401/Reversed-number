import java.util.*;
public class ReverseNumber {
    public static void main(String[] args){
        System.out.print("Enter a number: ");
         Scanner in=new Scanner(System.in);
         int num=in.nextInt();
         int res=0;
         while(num>0){
            int rem=num%10;
            res=(res*10)+rem;
            num/=10;
         }
         System.out.print("reversed number: ");
         System.out.print(res);
    }
}
