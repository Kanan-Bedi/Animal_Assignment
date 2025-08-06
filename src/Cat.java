public class Cat extends Animal{

    public Cat(){}

    @Override
    public void eat() {

    }

    public Cat(String name){
    super(name);
    }

    public void jump(){
        System.out.println(getName() + " is jumping.");
    }

   @Override
    public void makeNoise(){
        System.out.println(getName() + " says Meaw Meaw");

    }
}
