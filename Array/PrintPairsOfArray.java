public class PrintPairsOfArray 
{
    //print all the possible pairs of array
    public static void getArray(int[] a)
    {
        for(int i=0;i<a.length;i++)
        {
            for(int j=i+1;j<a.length;j++)
            {
                System.out.println(a[i]+" "+a[j]);
            }
        }
    }
    public static void main(String[] args) {
        int[] a={2,4,6,8,10};
        getArray(a);
    }
    
}
