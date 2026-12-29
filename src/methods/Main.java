package methods;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //instance method
    int add(int a, int b) {
        return a + b;
    }
    //static method

    static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
            Main obj = new Main();

            //call instance method
            System.out.println(obj.add(10,20));

            //call static method
             System.out.println(Main.multiply(10,20));

             //call predefined method
             System.out.println(Math.max(19,20));


        }
    }
