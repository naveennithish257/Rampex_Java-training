public class house {
    String colour = "Sky blue";
    int doors = 3;
    String owner = " ";
    int rooms = 4;
    int windows = 2;
    int bhk = 2;

    public void opendoors(){
        System.out.println("doors opened");
    }

    public static void main(String[] args){
        house xhouse = new house();
        house Yhouse = new house();
        xhouse.opendoors();
        System.out.println(xhouse.colour );
        xhouse.owner = "QWERTY";
        System.out.println( xhouse.owner);
    }




}
