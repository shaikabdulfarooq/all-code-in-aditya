public class excpetion {
    public static void main(String[] args) {
        try{
            int a[]=new int[5];
            a[5]=30/0;
        
        }
        catch(ArithmeticException e)
        {
          System.out.println("Arthemtic Exception occurs");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("ArrayIndexOutOfBounds Exception Occurs");
        }
        catch(NullPointerException e)
        {
            System.out.println("Parent Exception occurs");
        }
        System.out.println("rest of the code");
    }
}
