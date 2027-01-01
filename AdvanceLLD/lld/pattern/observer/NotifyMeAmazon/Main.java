package pattern.observer.NotifyMeAmazon;

public class Main {
    public static void main(String[] args) {
        MacBookVersion1 observable = new MacBookVersion1(0);

        IStockProductObserver observer1 = new MacbookVersion1Observer(101, "Vedant", observable);
        IStockProductObserver observer2 = new MacbookVersion1Observer(102, "Avishi", observable);

        observable.add(observer1);
        observable.add(observer2);

        observable.setQty(10);
    }
}
