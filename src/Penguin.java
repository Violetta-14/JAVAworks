public class Penguin extends Birds implements IWalk, ISwim, ISpeak {

    public void walk(){
        System.out.println("Penguin walk");
    }

    public void swim(){
        System.out.println("Penguin swim");
    }

    public void speak(){
        System.out.println("Penguin speak vuuu-vuuu");
    }
}
