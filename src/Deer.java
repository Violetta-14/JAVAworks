public class Deer extends Mammals implements IWalk, IRun, ISpeak {

    public void walk(){
        System.out.println("Deer walk");
    }

    public void run(){
        System.out.println("Deer run");
    }
    public void speak(){
        System.out.println("Deer speak bim-bim");
    }
}
