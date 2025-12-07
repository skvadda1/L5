class Mammals{
    void mam(){
        System.out.println("Inside Mammals Class");
    }
}
class Lions extends Mammals{
    void roar(){
        System.out.println("Inside Lion Class");
    }
}
class Human extends Mammals{
    void hum(){
        System.out.println("Inside Humans Class");
    }
}
public class L5_activity3 {
    public static void main(String args[]) {
        Lion obj = new Lion();
        obj.roar();
        Human skibidi = new Human();
        skibidi.hum();
        Mammals aura = new Mammals();
        aura.mam();
    }   
}
