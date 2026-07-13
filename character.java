public class character{
    public static void main(String[] args) {
        char ch = 'A';

        if (Character.isUpperCase(ch))
            System.out.println("UpperCase");
        else if (Character.isLowerCase(ch))
            System.out.println("LowerCase");
        else if (Character.isDigit(ch))
            System.out.println("Digit");
        else
            System.out.println("Special Character");
    }
}