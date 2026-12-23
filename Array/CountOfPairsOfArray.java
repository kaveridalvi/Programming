public class CountOfPairsOfArray 
{
    public static void getArray(int[] a)
    {
        int count=0;
        for(int i=0;i<a.length;i++)
        {
            for(int j=i+1;j<a.length;j++)
            {
                count++;
            }
        }
        System.err.println(count);
    }
    public static void main(String[] args) {
        int[] a={2,4,6,8,10};
        getArray(a);
    } 
}
