import java.util.Scanner;
public class MergerArray 
{
    public static void getArray(int[] a,int[] b)
    {
        int[] c=new int[a.length+b.length];
        int k=0;
        for(int i=0;i<c.length;i++)
        {
            if(i<a.length)
            {
                c[k]=a[i];
                k++;
            }
            if(i<b.length)
            {
                c[k]=b[i];
                k++;
            }
        }
        getDisplay(c);
    }
    public static void getDisplay(int[] c)
    {
        System.out.println("The merge array is:");
        for(int i=0;i<c.length;i++)
        {
            System.out.println(c[i]);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the size of array1");
        int size1=sc.nextInt();

        int[] arr1=new int[size1];
        System.out.println("Enter the array elements of size1 array:");
        for(int i=0;i<arr1.length;i++)
        {
            arr1[i]=sc.nextInt();
        }
      
        System.out.println("Enter the size of array2");
        int size2=sc.nextInt();

        int[] arr2=new int[size2];
        System.out.println("Enter the array elements of size1 array:");
        for(int i=0;i<arr2.length;i++)
        {
            arr2[i]=sc.nextInt();
        }

        getArray(arr1, arr2);


    }
    
}
