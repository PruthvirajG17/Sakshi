
package sin.CAL;

public class App {

    public static int addition(int a, int b) {
        return a + b;
    }

    public static int subtraction(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
    	App app=new App();
        System.out.println("Addition: " + addition(5, 6));
        System.out.println("Subtraction: " + subtraction(5, 6));
    }
}
