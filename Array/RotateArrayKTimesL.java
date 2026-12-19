import java.util.Scanner;
public class RotateArrayKTimesL 
{
    public static void getRev(int[] a,int start,int end)
    {
        while(start<end)
        {
            int temp=a[start];
            a[start]=a[end];
            a[end]=temp;
            start++;
            end--;
        }
    }
    public static void getRotate(int[] a,int k)
    {
        getRev(a,0,a.length-1);
        getRev(a,0,k-2);
        getRev(a,k-1,a.length-1);
    }
    public static void getDisplay(int[] a)
    {
        System.out.println("K Times rotate array from left side:");
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size=sc.nextInt();

        System.out.println("Enter the array elements:");
        int[] a=new int[size];
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }

        System.out.println("Enter the size of k to rotate the array:");
        int k=sc.nextInt();

        getRotate(a, k);
        getDisplay(a);
        
    }
}
