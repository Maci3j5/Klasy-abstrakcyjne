public abstract class Animal {
    String name;
    int birthYear;

    public Animal (String name, int birhtYear) {
        this.name = name;
        this.birthYear = birhtYear;
    }

    public abstract void makeSound();


}

