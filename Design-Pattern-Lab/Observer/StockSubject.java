package Observer;

import java.util.ArrayList;
import java.util.List;

public class StockSubject implements Subject<StockData> {
    private List<Observer<StockData>> observers = new ArrayList<>();

    @Override
    public void register(Observer<StockData> observer) {
        observers.add(observer);
    }

    @Override
    public void notifyObservers(StockData data) {
        for (Observer<StockData> o : observers) {
            o.update(data);
        }
    }

    public void setPrice(double price) {
        notifyObservers(new StockData(price));
    }
}