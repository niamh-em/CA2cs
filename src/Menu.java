import java.security.NoSuchAlgorithmException;
import java.util.Scanner;
// initial imports gotten from: https://www.youtube.com/watch?v=t1WqZ75VCA8&t=197s
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
// initial imports gotten from: https://www.w3schools.com/java/java_bufferedreader.asp
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// secret key for the decrypt file -> G4XnLJGzTNhj2uiPzSQNPg==

public class Menu {
    public static void main (String [] args) throws Exception {
        // shift cipher
        boolean stop = false;
        while(!stop) {
            int choice = userIntInput("CA Menu \n1. Encrypt File \n2. Decrypt File \n3. Exit \nEnter your choice: ");
            // TODO: how to work with the different key and block sizes
            switch(choice){
                case 1:
                    System.out.println("You chose Option 1 - Encrypt File");
                    // TODO: decide if i want to just print the encryption or write it to a file, bc like write is better surely? (for decryption purposes?)
                    String encryptFilename = userFileInput("Enter filename: ");
                    SecretKey encryptKey = generateKey();
                    System.out.println("Secret Key: "+convertSecretKeyToString(encryptKey));
                    printEncryption(encryptFilename, encryptKey);
                    break;
                case 2:
                    System.out.println("You chose Option 2 - Decrypt File");
                    String decryptFilename = userFileInput("Enter filename: ");
                    String initialSecretKey = userSecretKeyInput("Enter the Secret Key: ");
                    SecretKey decryptKey = convertStringToSecretKey(initialSecretKey);
                    printDecryption(decryptFilename, decryptKey);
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

    // checking if the user inputted an integer or not, and waiting until they enter an integer properly
    public static int userIntInput(String message){
        boolean correctInputType = false;
        int choice = 0;
        while(!correctInputType){
            Scanner keyboard = new Scanner(System.in);
            System.out.println(message);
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

    // initial code gotten from: https://www.youtube.com/watch?v=t1WqZ75VCA8&t=197s
    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        return keyGen.generateKey();
    }

    // initial code gotten from: https://www.youtube.com/watch?v=t1WqZ75VCA8&t=197s
    public static String encrypt(String plaintext, SecretKey key) throws Exception{
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedBytes = cipher.doFinal(plaintext.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    // initial code gotten from: https://www.youtube.com/watch?v=t1WqZ75VCA8&t=197s
    public static String decrypt(String ciphertext, SecretKey key) throws Exception{
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(ciphertext));
        return new String(decryptedBytes);
    }

    // printing for now
    public static void printEncryption(String filename, SecretKey thisKey){
        // () beside the try: https://www.w3schools.com/java/java_try_catch_resources.asp
        // to have the file closed by java automatically when the block finishes, even if an error occurs
        // BufferedReader and FileReader (recommended for bigger files): https://www.w3schools.com/java/java_bufferedreader.asp
        try(BufferedReader br = new BufferedReader(new FileReader(filename))){
            String line;
            System.out.println("Ciphertext: ");
            while ((line = br.readLine()) != null){
                String ciphertext = encrypt(line, thisKey);
                System.out.println(ciphertext);
            }
            System.out.println("File encrypted successfully");
        }
        catch(IOException e){
            System.out.println("Error while reading file");
        }
        catch (Exception e) {
            // https://www.w3schools.com/java/ref_errors_runtimeexception.asp
            // parent class of the exceptions that can happen while a program runs, often because of a mistake in the code
            throw new RuntimeException("Something went wrong: "+e);
        }
    }

    // secret key to string code from: https://www.baeldung.com/java-secret-key-to-string
    public static String convertSecretKeyToString(SecretKey secretKey) throws NoSuchAlgorithmException {
        byte[] rawData = secretKey.getEncoded();
        return Base64.getEncoder().encodeToString(rawData);
    }

    // string to secret key code from: https://www.baeldung.com/java-secret-key-to-string
    public static SecretKey convertStringToSecretKey(String encodedKey) {
        byte[] decodedKey = Base64.getDecoder().decode(encodedKey);
        return new SecretKeySpec(decodedKey, 0, decodedKey.length, "AES");
    }

    public static String userFileInput(String message){
        boolean correctInputType = false;
        String filename = "";
        while(!correctInputType){
            Scanner keyboard = new Scanner(System.in);
            System.out.println(message);
            try {
                filename = keyboard.nextLine();
                // then error checking if it is a usable file name
                // regex gotten from: https://stackoverflow.com/questions/38100140/regex-for-txt
                String fileRegex = ".+\\.txt";
                if (filename.matches(fileRegex)){
                    // then error checking again to see if it's a file we have
                    try(BufferedReader br = new BufferedReader(new FileReader(filename))){
                        String line;
                        // then error checking again again to make sure the file isn't blank
                        if ((line = br.readLine()) != null){
                            System.out.println("File found");
                            correctInputType = true;
                        }
                        else {
                            System.out.println("File was empty");
                        }
                    }
                    catch(IOException e){
                        System.out.println("Error while reading the file");
                    }
                }
                else {
                    System.out.println("Please enter the name of a txt file");
                }
            }
            catch(Exception e){
                System.out.println("The filename you entered was not valid, please enter a txt filename");
            }
        }
        return filename;
    }

    public static String userSecretKeyInput(String message){
        System.out.println(message);
        boolean correctInputType = false;
        String words = "";
        while (!correctInputType){
            Scanner keyboard = new Scanner(System.in);
            try {
                words = keyboard.nextLine();
                // making sure the secret key is the right length
                if (words.length() == 24){
                    // making sure the secret key doesn't contain any spaces
                    if (words.indexOf(' ') == -1){
                        correctInputType = true;
                    }
                    else {
                        System.out.println("The Secret Key cannot have any spaces in it, please try again");
                    }
                }
                else if (words.length() > 24){
                    System.out.println("The Secret Key you entered was too long, please try again");
                }
                else {
                    System.out.println("The Secret Key you entered was too short, please try again");
                }
            }
            catch(Exception e){
                System.out.println("The option you entered was not valid, please try again");
            }
        }
        return words;
    }

    public static void printDecryption(String filename, SecretKey thisKey){
        try(BufferedReader br = new BufferedReader(new FileReader(filename))){
            String line;
            System.out.println("Plaintext: ");
            while((line = br.readLine()) != null){
                String plaintext = decrypt(line, thisKey);
                System.out.println(plaintext);
            }
            System.out.println("File decrypted successfully");
        }
        catch(IOException e){
            System.out.println("Error while reading file");
        }
        catch (Exception e) {
            throw new RuntimeException("Something went wrong: "+ e);
        }
    }
}
