import java.util.*;

class StringMenu {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the main string: ");
        String str = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        System.out.print("Enter a character to search: ");
        char ch = sc.next().charAt(0);

        int choice;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Change case");
            System.out.println("2. Reverse without function");
            System.out.println("3. Reverse using predefined function");
            System.out.println("4. Compare two strings");
            System.out.println("5. Insert one string into another");
            System.out.println("6. Convert to upper and lower case");
            System.out.println("7. Search character position");
            System.out.println("8. Count words, vowels and consonants");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    String changed = "";
                    for(int i = 0; i < str.length(); i++) {
                        char c = str.charAt(i);
                        if(Character.isUpperCase(c))
                            changed += Character.toLowerCase(c);
                        else
                            changed += Character.toUpperCase(c);
                    }
                    System.out.println("Changed case: " + changed);
                    break;

                case 2:
                    String rev = "";
                    for(int i = str.length() - 1; i >= 0; i--) {
                        rev += str.charAt(i);
                    }
                    System.out.println("Reverse (without function): " + rev);
                    break;

                case 3:
                    StringBuffer sb = new StringBuffer(str);
                    System.out.println("Reverse (using function): " + sb.reverse());
                    break;

                case 4:
                    if(str.equals(str2))
                        System.out.println("Strings are equal");
                    else
                        System.out.println("Strings are not equal");
                    break;

                case 5:
                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();
                    String result = str.substring(0, pos) + str2 + str.substring(pos);
                    System.out.println("After insertion: " + result);
                    break;

                case 6:
                    System.out.println("Upper case: " + str.toUpperCase());
                    System.out.println("Lower case: " + str.toLowerCase());
                    break;

                case 7:
                    int index = str.indexOf(ch);
                    if(index != -1)
                        System.out.println("Character found at position: " + index);
                    else
                        System.out.println("Character not found");
                    break;

                case 8:
                    int words = str.trim().split("\\s+").length;
                    int vowels = 0, consonants = 0;

                    for(int i = 0; i < str.length(); i++) {
                        char c = Character.toLowerCase(str.charAt(i));
                        if(c >= 'a' && c <= 'z') {
                            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
                                vowels++;
                            else
                                consonants++;
                        }
                    }

                    System.out.println("Words: " + words);
                    System.out.println("Vowels: " + vowels);
                    System.out.println("Consonants: " + consonants);
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 9);
    }
}