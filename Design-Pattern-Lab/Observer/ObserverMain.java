package Observer;

public class ObserverMain {
    public static void main(String[] args) {
        StockSubject subject = new StockSubject();

        subject.register(new StockObserver());
        subject.register(new StockObserver());

        subject.setPrice(120.50);
        subject.setPrice(130.75);
    }
}