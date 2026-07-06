package day_8;

public class ReverseString {
    public static void main(String[] args) {
        String name = "Naveen";
        int n = name.length();

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(name.charAt(i));
        }
    }
}
