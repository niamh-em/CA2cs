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

    // AES Encryption
    // Plaintext + Round Key 0

    // for n-1 rounds
    // 1. SubBytes
    // 2. ShiftRows
    // 3. MixColumns
    // 4. Add Round Key (1, 2, ... n-1)

    // for nth round
    // 1. SubBytes
    // 2. ShiftRows
    // 4. Add Round Key (n)
    // (no MixColumn)

    // Result = Ciphertext

    // 1. SubBytes
    // substitute using the AES S-Box Substitution Table
    // (there is an inverse table for decrypting)

    // 2. ShiftRows
    // Row 1 - unchanged
    // Row 2 - rotate bytes 1 place left
    // Row 3 - rotate bytes 2 places left
    // Row 4 - rotate bytes 3 places left

    // 3. MixColumns
    // Awkward not really matrix XOR multiplication with the predefine matrix

    // 4. Add Round Key
    // new round key everytime

    // TODO: figure out whether to use 2D arrays or not
    // TODO: figure out how to generate a random key
    // TODO: decide if i want to use salts or not
    // TODO: create a test functions for each part separately and then see if they all work first before combining
    // TODO: how to store round keys for decryption??
    // TODO: read from file and print output or write to file (probably write to file)
    //

}
