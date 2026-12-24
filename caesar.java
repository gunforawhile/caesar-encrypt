import java.util.Scanner;

public static String encrypt(String text, int shift){
    StringBuilder result = new StringBuilder();

    // for-each loop
    for (char character : text.toCharArray()){
        // do something with the character to encrypt it 
        if(Character.isLetter(character)){
            char base = Character.isLowerCase(character) ? 'a' : 'A';   
            char shifted = (char) ((character - base + shift) % 26 + base);
            result.append(shifted);
        }else{
            result.append(character);
        }
    }

    return result.toString();
}

public static String decrypt(String text, int shift){
    StringBuilder result = new StringBuilder();

    // for-each loop
    for (char character : text.toCharArray()){
        // decrypt the character by shifitng it back 
        if(Character.isLetter(character)){
            char base = Character.isLowerCase(character) ? 'a' : 'A';   
            char shifted = (char) ((character - base - shift + 26) % 26 + base);
            result.append(shifted);
        }else{
            result.append(character);
        }
    }

    return result.toString();
}

public static void main(String[] args){
    //check if the arguments are valid
    if (args.length != 3){
        System.out.println("Commands: ");
        System.out.println("java caesar.java -e \"text_to_encrypt\" shift_value ");
        System.out.println("java caesar.java -d \"text_to_decrypt\" shift_value ");
        return;
    }

    String mode = args[0];
    String text = args[1];
    int shift = Integer.parseInt(args[2]);

    if(mode.equals("-e")){
        System.out.println("Encrypted text: " + encrypt(text, shift));
    }else if(mode.equals("-d")){
        System.out.println("Decrypted text: " + decrypt(text, shift));
    }else{ // if command is invalid, eg.: -x
        System.out.println("Invalid mode. Use -e for encryption or -d for decryption.");
    }
} 



