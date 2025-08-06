public class Dog extends Animal {
    public Dog(){}
    public Dog(String name){
        super(name);
    }

    public void makeNoise(){
        System.out.println(getName() + " says bhau bhau.");
    }

    public void eat(){
        System.out.println(getName() +" is eating bones.");
    }

    public void play(){
        System.out.println(getName()+" is playing.");
    }

}
