
public class SumOFArrayElements 
{
    public static void getArray(int[] a)
    {
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            sum=sum+a[i];
        }
       System.out.println(sum);
    }
    public static void main(String[] args) {
        int[] a={10,20,30,40};
        getArray(a);
    }
    
}
