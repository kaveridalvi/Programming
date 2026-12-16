public class AutomorphicNo 
{
    public static void getNumber(int num)
    {
        int square=num*num;
        while(num>0)
        {
            if(num%10 != square%10)
            {
                System.out.println("The given number is not automorphic number.");
                return ;
            }
            num=num/10;
            square=square/10;
        }
        System.out.println("The given number is automorphic number");
    }
    public static void main(String[] args) {
        getNumber(6);
    }
    
}
