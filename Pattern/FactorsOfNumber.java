public class FactorsOfNumber
{
    public static void getNumber(int num)
    {
        for(int i=1;i<=num;i++)
        {
            if(num%i==0)
            {
                System.out.println(i );
            }
        }
    }
    public static void main(String[] args) {
        getNumber(6);
    }
}
