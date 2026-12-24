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
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter text to encrypt: ");
    String inputText = scanner.nextLine();

    System.out.print("Enter shift value (1-25): ");
    int shiftValue = scanner.nextInt();

    String encrypted = encrypt(inputText, shiftValue);
    System.out.println("Encrypted text: " + encrypted);

    String decrypted = decrypt(encrypted, shiftValue);
    System.out.println("Decrypted text: " + decrypted);
} 



