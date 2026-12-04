class Constructordemo
 {
    Constructordemo()
    {
        System.out.println("constructor with out arguments");
    }
    Constructordemo(int a)
    {
        System.out.println("constructor with arguments");
    }
}
    class Overload
    {
        public static void main(String[] args)
        {
            Constructordemo obj=new Constructordemo();
            Constructordemo  obj1=new Constructordemo(10);
        }
    }


public class Employee {
    String name;

    // This is the constructor
    public Employee(String employeeName) {
        name = employeeName;
    }

    public static void main(String[] args) {
        Employee worker = new Employee("Sarah");
    }
}
