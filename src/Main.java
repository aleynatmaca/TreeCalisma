import java.io.PrintStream;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static PrintStream AsciiTreePrinter;

    public static void main(String[] args) {
        Insert tree= new Insert();
        int [] data = {50,30,70,20,40,60,80,35,45,65};
        for( int v : data) {
            tree.insert(v);
        }
        AsciiTreePrinter.print(tree.root);
        Scanner input = new Scanner(System.in);
        System.out.println("enter a number");
        int number = input.nextInt();
        tree.insert(number);
        AsciiTreePrinter.print(tree.root);

    }
}