public abstract class Bird extends Animal{

    public Bird(){
        super();
    }

    public Bird(String name){
        super(name);
    }

    public void hasBeak(){
        System.out.println("Yes beak");

    }

    public abstract void fly();




}
