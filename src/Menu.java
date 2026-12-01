import java.io.FileNotFoundException;
import java.util.Scanner;

public class Menu {
    public static void main (String [] args) throws FileNotFoundException {
        // shift cipher
        boolean stop = false;
        while(!stop) {
            printMenuOptions();
            int choice = userIntInput();
            switch(choice){
                case 1:
                    System.out.println("You chose Option 1 - Encrypt File");
                    break;
                case 2:
                    System.out.println("You chose Option 2 - Decrypt File");
                    break;
                case 3:
                    System.out.println("You chose Option 3 - Exit");
                    stop = true;
                    break;
                default:
                    System.out.println("The option you entered was not valid, please try again.");
                    break;
            }
        }
    }

    public static void printMenuOptions(){
        System.out.println("CA Menu");
        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");
        System.out.println("3. Exit");
        System.out.println("Enter your choice");
    }

    public static int userIntInput(){
        boolean correctInputType = false;
        int choice = 0;
        while(!correctInputType){
            Scanner keyboard = new Scanner(System.in);
            try {
                choice = keyboard.nextInt();
                correctInputType = true;
            }
            catch(Exception e){
                System.out.println("The option you entered was not valid, please enter an integer.");
            }
        }
        return choice;
    }

}
