class Main_ten{
    /** 
     * @param a
     */
    public static void value(int a)
    {
        a=100;

    }
    /** 
     * @param arr
     */
    public static void reference(int[] arr)
    {
        arr[2]=10;
    }
    /** 
     * @param args
     */
    public static void main(String[] args)
    {
        int a=9;
        int[] arr={1,2,3};
        value(a);
        reference(arr);
        System.out.println(a);
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}