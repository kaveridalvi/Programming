public class SumOfDigits
{
    public static void getNumber(int num)
    {
         int sum=0;
         while(num>0)
         {
            int rem=num%10;
            sum=sum+rem;
            num=num/10;
         }
         System.out.println(sum);
    }
    public static void main(String[] args)
    {
        getNumber(235);
    }
}
