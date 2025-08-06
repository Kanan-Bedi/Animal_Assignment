public class Fish extends Animal{
    public Fish(){}

    @Override
    public void eat() {

    }

    @Override
    void makeNoise() {

    }

    public Fish(String name){
        super(name);
    }
    public void play(){
        System.out.println(getName()+" plays in water.");
    }
}
