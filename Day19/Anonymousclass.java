package Day19;

public class Anonymousclass {
    public static void main(String[] args) {

        Notification n1 = new Notification();
        new Thread(n1).start();

    }
}

    class Notification implements Runnable {
        public void run() {
            System.out.println("Notification....." + Thread.currentThread().getName());

            Messaging m1 = new Messaging();
            m1.sendMessage();

        }
    }

        class Messaging{
            public void sendMessage(){
                System.out.println("Sending message" );
            }
        }
