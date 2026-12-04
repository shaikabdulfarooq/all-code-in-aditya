package MP2;
import MP1.*;
public class Y
{
public void diplay1()
{
System.out.println("second package");
}
public static void main(String args[])
{
X obj1=new X();
Y obj2=new Y();
obj1.display();
obj2.display();
}
}