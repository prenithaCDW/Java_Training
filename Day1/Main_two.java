class Main_two{
    static int sa=10;
    static long sb;
    static char sc;
    static double sd;
    static short se;
    static float sf;
    static boolean sg;
    static byte sh;

    int var1;
    long var2;
    char var3;
    double var4;
    short var5;
    float var6;
    boolean var7;
    byte var8;

    /** 
     * @param args
     */
    public static void main(String[] args)
    {
        Main_two obj=new Main_two();
        int a=10;
        long b=87226;
        char c='a';
        // double d=456.78;
        short e=2;
        float f=24;
        boolean g;
        byte h=1;
        //Implicit
        sd=sa;
        System.out.println("Implicit:"+sd);
       

        //Explicit
        double d=(double)f;
        System.out.println("Explicit:"+d);
    }
}