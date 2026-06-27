package Observer;

public interface Subject<T> {
    void register(Observer<T> observer);
    void notifyObservers(T data);
}