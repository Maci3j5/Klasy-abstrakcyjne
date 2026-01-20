public class OilChange extends Service {

    public OilChange(String name, int laborPrice) {
        super(name, laborPrice);
    }

    @Override
    public int partsCost() {
        return 120;
    }
}
