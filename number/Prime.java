public class Prime {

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
    if(num<2)
    {
        System.out.println("Not Prime Number");
    }
    else if(count==2)
    {
        System.out.println("Prime Number");
    }
    else{
        System.out.println("Not Prime Number");
    }
    }

    public static void main(String[] args) {
        getNumber(12);
    }
    
}
