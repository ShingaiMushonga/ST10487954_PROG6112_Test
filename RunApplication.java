import java.util.Scanner;
import java.util.ArrayList;


public class RunApplication {
    //Declaring a public and static Scanner and ArrayList because we will need to access the same seriesList and user_input from the other classes.
    public static Scanner user_input = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        //We have a exit variable that controls our application loop and ensures it keeps going until the user exits.
        boolean exit = false;
        //Next Page controls the navigation of the application. Set by PageDirectory.GoToPage()
        public static boolean c() {
            System.out.print("Enter Batsman");
            String Enter = user_input.nextLine();
            return (Enter.equals("1"));
        }
        public static boolean a() {
            System.out.print("Enter Field");
            String Enter = user_input.nextLine();
            return (Enter.equals("1"));
        }
        public static boolean v() {
            System.out.print("Enter Total");
            String Enter = user_input.nextLine();
            return (Enter.equals("1"));
        }

    }
}
