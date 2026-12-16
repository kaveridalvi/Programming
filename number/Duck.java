public class Duck 
{
    public static void getNumber(int num)
    {
        int count=0;
        while(num>0)
        {
            int rem=num%10;
            if(rem==0)
            {
                count++;
            }
            num=num/10;
        }
        if(count>0)
        {
            System.out.println("Duck Number");
        }
        else{
            System.out.println("Not Duck Number");
        }
    }
    public static void main(String[] args) {
        getNumber(589502);
    }
    
}
