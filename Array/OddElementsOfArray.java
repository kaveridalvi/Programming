public class OddElementsOfArray 
{
    //print the odd elements from array
    public static void getArray(int[] a)
    {
        for(int i=0;i<a.length;i++)
        {
            if(a[i]%2==1)
            {
                System.out.println(a[i]);
            }
        }
    }
    public static void main(String[] args) {
        int[] a={10,25,44,9};
        getArray(a);
    }  
}
