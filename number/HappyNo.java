public class HappyNo
{
    public static void getNumnber(int num)
    {
        while(num!=1  && num !=4)
        {
            int sum=0;
            while(num > 0)
            {
                int rem=num%10;
                sum=sum+(rem*rem);
                num=num/10;
            }
            num=sum;
        }
        if(num==1)
        {
            System.out.println("Happy Number");
        }
        else{
            System.out.println("Not happ number");
        }
    }
    
    public static void main(String[] args)
    {
        getNumnber(19);
    }
}