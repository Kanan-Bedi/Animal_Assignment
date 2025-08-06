public class Parrot extends Bird{
    public Parrot(){
        super();
    }

    @Override
    public void eat() {

    }

    public Parrot(String name){
        super(name);
    }

    @Override
    public void makeNoise(){
        System.out.println(getName() + " says Squack.");
    }

    @Override
    public void fly() {
        System.out.println(" is flying.");
    }
}
