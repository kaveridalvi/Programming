public class ProductOfDigit 
{
    public static void getNumber(int num)
    {
        int product=1;
        while(num>0)
        {
            int rem=num%10;
            product=product*rem;
            num=num/10;
        }
        System.out.println(product);
    }
    public static void main(String[] args) {
        getNumber(55);
    }
    
}
