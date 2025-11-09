public class Eagle extends Birds implements IWalk, IFly, ISpeak {

    public void walk(){
        System.out.println("Eagle walk");
    }

    public void fly(){
        System.out.println("Eagle fly");
    }

    public void speak(){
        System.out.println("Eagle speak kriiiiii");
    }
}
