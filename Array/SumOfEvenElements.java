public class SumOfEvenElements 
{
    //Print the sum of even elements from array
    public static void getArray(int[]a)
    {
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {
                sum=sum+a[i];
            }
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        int[] a={10,20,45,7};
        getArray(a);
    }
}
