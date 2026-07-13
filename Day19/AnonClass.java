package Day19;

public class AnonClass {
    public static void main(String[] args){
        System.out.println("Sandhya".toUpperCase());

human h = new human() {
    public void shout() {
        System.out.print("Someone is Shouting");

    }
};
h.shout();
    }
}



interface human{
   void shout();
    }






