package Day_14;

class interfacetest {
    public static void main(String[] args) {

        C c1 = new C();
        c1.run();
    }
}

class A {
    public void run() {
        System.out.println("A is running");
    }
}

interface B {
    void run();
}

class C extends A implements B {

    @Override
    public void run() {
        System.out.println("C is running");
    }
}