public class MixPattern4
{
    public static void getNumber(int num)
    {
        for(int i=1;i<num*2;i++)
        {
            for(int j=1; j<=num; j++)
            {
                if(j>=i || i+j >= num*2)
                {
                    System.out.print("* ");
                }
                else{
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
