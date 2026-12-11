public class MixTrinagle2
{
    public static void getNumber(int num)
    {
        for(int i=1;i<=num;i++)
        {
            for(int j=1; j< num*2; j++)
            {
                if(i+j<=num+1 || j-i >=num-1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        int num=4;
        getNumber(num);
    }
    
}
