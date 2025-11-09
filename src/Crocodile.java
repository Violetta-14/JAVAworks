public class Crocodile extends Amphibians implements IWalk, ISwim, ISpeak {
    
    public void walk(){
        System.out.println("Crocodile walk");
    }

    public void swim(){
        System.out.println("Crocodile swim");
    }

    public void speak(){
        System.out.println("Crocodile speak grrrrrr");
    }

}
