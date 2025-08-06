//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*Animal d = new Animal();
        d.setName("Dog");
        d.eat();
        d.makeNoise();
        d.sleep();*/

        Cat cat = new Cat("Arpita");
        cat.jump();
        cat.eat();
        cat.makeNoise();
        cat.sleep();

        //Animal animal1 = new Animal("Mrunali");
        //animal1.makeNoise();

        Animal animal2 = new Cat("billi");
        animal2.makeNoise();

        Cat c = (Cat)animal2;
        c.jump();
        c.makeNoise();

        Dog d = new Dog("Priyal");
        d.eat();

        Animal dogger = new Dog("dug");

        AnimalUtils util = new AnimalUtils();
        util.addAnimal(dogger);
        util.addAnimal(animal2);

        Parrot parrot = new Parrot("Tota");
        parrot.makeNoise();

        System.out.println();

        Animal[] zoo = {new Parrot("Tota"), new Cat("Billi"), new Dog("Kutta")};
        for (Animal a:zoo){
            a.makeNoise();
        }

    }
}