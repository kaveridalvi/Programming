public class SwapArrayElements 
{
    public static void getArray(int[] a)
    {
        int start=0;
        int end=a.length-1;
        while (start<end)
            {
                int temp=a[start];
                a[start]=a[end];
                a[end]=temp;
                start++;
                end--;
            } 
            for(int i=0;i<a.length;i++)
            {
                System.out.println(a[i]);
            }
    }
    public static void main(String[] args) {
        int[] a={10,45,33,40,20,60};
        getArray(a);
    }
    
}
