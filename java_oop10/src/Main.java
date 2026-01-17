//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var m = new Mammalia(Color.BROWN, Size.HUGE, 1);
        var d = new Dog(Color.GREY, Size.MEDIUM, 2, false);
        var t = new ThaiRidgeBack(Color.WHITE, Size.LAGRE, 3, false, true);
        var a = new Aves(Color.WHITE, Size.SMALL);
        var h = new HummingBird(Color.BLACK, Size.MEDIUM, "Egg HummingBird");

        m.info();
        System.out.println();
        d.info();
        System.out.println();
        t.info();
        System.out.println();
        a.info();
        System.out.println();
        h.info();

    }
}


abstract class Animal{
    Color color;
    Size size;

    public Animal(Color color, Size size) {
        this.color = color;
        this.size = size;
    }

    public abstract String sound();
    public abstract String eat();
}

class Mammalia extends Animal{
    protected int numberBabies;

    public Mammalia(Color color, Size size, int numberBabies) {
        super(color, size);
        this.numberBabies = numberBabies;
    }


    @Override
    public String sound() {
        return "Mammalia Sound";
    }

    @Override
    public String eat() {
        return "Mammalia eat";
    }

    public String run(){
        return "Mammalia Running";
    }

    public void info(){
        System.out.println("==== Mammalia ====");
        System.out.println("Color: " + color + ", Size: " + size + ", Sound: " + sound() + ", Eat: " + eat() + ", Run:  " + run() + ", NumberBabies: " + numberBabies);
    }
}

sealed class Dog extends Mammalia permits ThaiRidgeBack{
    protected boolean fierce;

    public Dog(Color color, Size size, int numberBabies, boolean fierce) {
        super(color, size, numberBabies);
        this.fierce = fierce;
    }

    @Override
    public String sound() {
        return "Dog Sound";
    }

    @Override
    public String eat() {
        return "Dog eat";
    }

    @Override
    public String run(){
        return "Dog Running";
    }

    public String bark(){
        return "Dog Bark";
    }

    public String bite(){
        return "Dog bite";
    }

    public void info(){
        System.out.println("==== Dog ====");
        System.out.println("Color: " + color + ", Size: " + size + ", Sound: " + sound() + ", Eat: " + eat() +
                            ", Run:  " + run() + ", NumberBabies: " + numberBabies + ", Fierce: " + fierce);
    }
}

final class ThaiRidgeBack extends Dog{
    protected boolean origin;

    public ThaiRidgeBack(Color color, Size size, int numberBabies, boolean fierce, boolean origin) {
        super(color, size, numberBabies, fierce);
        this.origin = origin;
    }

    @Override
    public String sound() {
        return "dog sound";
    }

    @Override
    public String eat() {
        return "dog eat";
    }

    @Override
    public String run(){
        return "dog Running";
    }

    public String bark(){
        return "sog Bark";
    }

    public String bite(){
        return "dog bite";
    }

    public void info(){
        System.out.println("==== ThaiRidgeBack ====");
        System.out.println("Color: " + color + ", Size: " + size + ", Sound: " + sound() + ", Eat: " + eat() +
                ", Run:  " + run() + ", NumberBabies: " + numberBabies + ", Fierce: " + fierce + ", Origin: " + origin);
    }
}


class Aves extends Animal{

    public Aves(Color color, Size size) {
        super(color, size);
    }

    @Override
    public String sound() {
        return "Aves Sound";
    }

    @Override
    public String eat() {
        return "Aves Eat";
    }

    public String fly(){
        return "Aves Fly";
    }

    public void info(){
        System.out.println("==== Aves ====");
        System.out.println("Color: " + color + ", Size: " + size + ", Sound: " + sound() + ", Eat: " + eat() + ", Fly: " + fly());
    }
}

class Bird extends Aves{
    protected String egg;

    public Bird(Color color, Size size, String egg) {
        super(color, size);
        this.egg = egg;
    }
}

final class HummingBird extends Bird{

    public HummingBird(Color color, Size size, String egg) {
        super(color, size, egg);
    }

    @Override
    public String sound() {
        return "HummingBird Sound";
    }

    @Override
    public String eat() {
        return "HummingBird Eat";
    }

    @Override
    public String fly(){
        return "HummingBird Fly";
    }

    public void info(){
        System.out.println("==== HummingBird ====");
        System.out.println("Color: " + color + ", Size: " + size + ", Sound: " + sound() + ", Eat: " + eat() + ", Fly: " + fly() + ", Egg: " + egg);
    }
}
