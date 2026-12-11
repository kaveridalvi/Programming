public class PrimeNoBetweenRange 
{
    public static void getNumber(int n1,int n2)
    {
        
        for(int i=n1;i<=n2;i++)
        {
            int count=0;
            for(int j=1; j<=i;j++)
            {
                if(i%j==0)
                {
                    count++;
                }
            }
            if(count==2)
            {
                System.out.println(i);
            }
        }
        
    }
    public static void main(String[] args) {
        getNumber(1,100);
    }
    
}
