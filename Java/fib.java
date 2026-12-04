// this is done in class
public class fib{
    public static int Ren(int n){
        if(n <= 1){
            return n;
        }
        return Ren(n - 1) + Ren(n - 2);
    }
    public static void main(String [] args){
      int count = 5;
      for (int i=0; i<count; i++){
        System.out.print(Ren(i)+" ");
      }
    }
}