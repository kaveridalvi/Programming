public class SpyNo 
{
    public static void getNumber(int num)
    {
        int sum=0;
        int product=1;
        while(num>0)
        {
            int rem=num%10;
            sum=sum+rem;
            product=product*rem;
            num=num/10;
        }
        if(sum==product)
        {
            System.out.println("Spy Number");
        }
        else{
            System.out.println("Not Spy Number");
        }
    }
    public static void main(String[] args) {
        getNumber(123);
    }   
}
