class Avengers
{
    void display()
    {
        System.out.println("Avengers... Assemble");
    }
}

class IronMan extends Avengers
{
    void display()
    {
        System.out.println("And...I'm.. Iron Man");
    }
}

public class methods {
    public void display()
    {
        System.out.println("Methods: Block of code that performs specific task.");
    }

    //Types of methods in Java
    //1. No parameters No return value
    //2. Parameters No return value
    //3. No parameters but return value
    //4. Parameters and returns a value
    public static void greet()
    {
        System.out.println("Hakuna Matata");
    }

    public static void displayName(String name)
    {
        System.out.println("Hola " +name);
    }

    public static int getID()
    {
        int id = 101;
        return id;
    }

    public static int efficiency(int power, int days)
    {
        return power * days;
    }

    //Static Methods: a method which uses "static" keyword and belongs to the class rather than a individual object.
    public static void displayStatic()
    {
        System.out.println("I'm inevitable");
    }

    //Non-Static Methods: a method which do not use 'static' keyword and belongs to object of the class.
    public void displayNonStatic()
    {
        System.out.println("And.. I'm... Iron Man");
    }

    //Method Overloading: defining multiple methods with same name but different parameters
    //Different number of parameters
    public static int add(int a, int b)
    {
        return a+b;
    }
    public static int add(int a, int b, int c)
    {
        return a+b+c;
    }

    //Different Data Types
    public static void display(int a)
    {
        System.out.println(a);
    }
    public static void display(String str)
    {
        System.out.println(str);
    }

    //Different order of parameters
    public static void display(int a, String str)
    {
        System.out.println("Hi, I'm "+str+" and I have a message for you that I love you "+a);
    }
    public static void display(String str, int a)
    {
        System.out.println("Hi, I'm "+str+" and I have a message for you that I love you "+a);
    }

    public static void main(String[] args)
    {
        methods m = new methods();
        m.display();
        greet();
        displayName("Thor");
        int id = getID();
        System.out.println("Your ID is: " +id);
        int eff = efficiency(3500, 30);
        System.out.println("Hits with efficiency: " +eff);

        //static methods can be called without creating any objects.
        displayStatic();

        //we can call a static method directly from another staic method in the same class.
        methods.displayStatic();

        //we create an object of the Main class, and we invoke the non - static method using that object.
        methods obj = new methods();
        obj.displayNonStatic();

        //method overloading: 1
        int add2 = add(22,12);
        System.out.println("Result of Method Overloading calling a method with same name but with 2 different paramters: " +add2);
        int add3 = add(22,12,7);
        System.out.println("Result of Method Overloading calling a method with same name butwith 3 different parameters: " +add3);

        //method overloading: 2
        display(3000);
        display("IronMan");

        //method overloading: 3
        display(3000, "Iron Man");
        display("Iron Man", 3000);

        IronMan obj1 = new IronMan();
        obj1.display();
    }
}
