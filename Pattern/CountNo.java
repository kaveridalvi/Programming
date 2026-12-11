public class CountNo 
{
    public static void getNumber(int num)
    {
        int count=0;
        while(num>0)
        {
            count++;
            num=num/10;
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        getNumber( 12378);
    }
    
}
