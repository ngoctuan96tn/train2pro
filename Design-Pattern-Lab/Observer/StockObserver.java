package Observer;

public class StockObserver implements Observer<StockData> {

    @Override
    public void update(StockData data) {
        System.out.println(data.price);
    }
}
