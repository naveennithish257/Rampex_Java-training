class Main1 {
    public static void main(String[] args) {
        int n = 123;
        int rev = (n % 10) * 100 + ((n / 10) % 10) * 10 + (n / 100);
        System.out.println(rev);
    }
}