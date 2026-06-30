public class print_rev_of_num {
    public static void main(String[] args) {
        int a = 5;
        for (int i = 1; i < 6; i++) {

            for (int j = 1; j<=a; j++) {
                System.out.print(j);
            }

            System.out.println();
             a--;
        }

    }

}