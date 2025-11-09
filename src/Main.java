//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Deer Bambi = new Deer();

        System.out.println(Bambi.name);
        System.out.println(Bambi.age);
        System.out.println(Bambi.size);
        System.out.println(Bambi.herbivorous);
        System.out.println(Bambi.numEnclosure);
        System.out.println(Bambi.caretaker);
        
        Bambi.walk();
        Bambi.run();
        Bambi.speak();
    }
}