package pattern.observer.NotifyMeAmazon;

public interface IStockProductObservable {
    void add(IStockProductObserver iStockProductObserver);
    void remove(IStockProductObserver iStockProductObserver);
    void notifyObserver();
}
