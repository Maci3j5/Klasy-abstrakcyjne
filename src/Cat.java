public class Cat extends Animal {
    String color;


    public Cat(String name, int birhtYear, String color) {
        super(name, birhtYear);
        this.color = color;
    }

    @Override
    public void makeSound() {
        System.out.println("miauuuuu");
    }
}
