public class BinarySearch 
{
    public static int  getArray(int[] a, int key)
    {
        int start=0;
        int end=a.length-1;
        while(start<=end)
        {
            int mid=(start+end)/2;
            if(a[mid]==key)
            {
                return mid;
            }
            else if(a[mid]<key)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] a={2,4,6,8,10,12,14};
        int key=10;

        int index=getArray(a,key);
        if(index==-1)
        {
            System.out.println("Key Not Exist");
        }
        else{
            System.out.println("Key is exist at "+index+" index");
        }
    } 
}
