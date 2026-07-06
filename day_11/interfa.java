package day_11;

public class interfa {

    interface Phone1 {
        void call();
        void message();
    }

    class Vivo implements Phone1 {
        @Override
        public void call() {
            System.out.println("Calling from Vivo");
        }

        @Override
        public void message() {
            System.out.println("Messaging from Vivo");
        }
    }

    public static void main(String[] args) {
        interfa outer = new interfa();
        Vivo vivoPhone = outer.new Vivo();

        vivoPhone.call();
        vivoPhone.message();
    }
}
