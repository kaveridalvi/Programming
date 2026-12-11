public class PrimeNo
{
    public static void getNumber(int num)
    {
        int count=0;
        for(int i=1;i<=num;i++)
        {
            if(num%i==0)
            {
                count++;
            }
        }
        if(count==2)
        {
            System.out.println("prime no");
        }
        else{
            System.out.println("Not prime no");
        }
    }

    public static void main(String[] args) {
        getNumber(16);
    }
    
}
