public abstract class Animal {
    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String name;

    public Animal(){
        name = "Unknown";
    }

abstract public void eat();

abstract void makeNoise();
    void sleep(){
        System.out.println("The " + name + " is asleep.");
    }


}
