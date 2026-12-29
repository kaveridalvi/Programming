public class ShiftZerosToRight 
{
    //Shift all zeros from the arrays to the right side of the array
    public static void getArray(int[] a)
    {
        int[]b= new int[a.length];
        int k=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]!=0)
            {
                b[k]=a[i];
                k++;
            }
        }
        
        for(int i=0;i<b.length;i++)
        {
            System.out.println(b[i]);
        }
    }
    public static void main(String[] args) {
        int[] a={10,20,0,45,0,4,0,7};
        getArray(a);
    }
}
