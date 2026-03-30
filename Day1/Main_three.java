import java.util.*;

class Main_three{
    /** 
     * @param arr
     * @param resize
     */
    public static void resize_array(int[] arr,int resize)
    {
        Scanner sc=new Scanner(System.in);
        int size=arr.length;
        int[] newarr=new int[size+resize];
        for(int i=0;i<size;i++)
        {
            newarr[i]=arr[i];
        }
        for(int i=size;i<resize;i++)
        {
            newarr[i]=sc.nextInt();
        }
        System.out.println("Resize"+newarr.length);

    }

    /** 
     * @param args
     */
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Original size:"+size);
        int resize=sc.nextInt();
        resize_array(arr,resize);
    }
}