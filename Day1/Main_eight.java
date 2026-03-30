protected class base{
    /** 
     * @return String
     */
    String method(){
        return "Wow";
    }
}
class derived extends base{
    public void useD(){
        base z=new base();
        System.out.println("base says,"+z.ethod());
    }
}