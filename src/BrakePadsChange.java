public class BrakePadsChange extends Service {

    public BrakePadsChange(String name, int laborPrice) {
        super(name, laborPrice);
    }

    @Override
    public int partsCost() {
        return 300;
    }
}
