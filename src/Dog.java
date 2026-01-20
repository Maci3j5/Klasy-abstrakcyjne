public class Dog extends Animal {
    String breed;

    public Dog(String name, int birhtYear, String breed) {
        super(name, birhtYear);
        this.breed = breed;
    }


    @Override
    public void makeSound() {
        System.out.println("wooof, wooof");
    }
}
