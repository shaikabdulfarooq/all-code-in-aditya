public class abstraction 
{
    int a = 2;
}
class y extends abstraction
{
  int a=20;
  void display()
  {
    System.out.println(a);
    System.out.println(super.a);
  }
}
class z 
{
   public static void main(String args[])
   {
     y obj=new y();
    obj.display();
   }

}
