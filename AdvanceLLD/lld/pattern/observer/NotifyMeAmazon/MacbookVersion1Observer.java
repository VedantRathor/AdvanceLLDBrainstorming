package pattern.observer.NotifyMeAmazon;

public class MacbookVersion1Observer implements IStockProductObserver {
    private final Integer id;
    private String name;
    private IStockProductObservable observable;

    public MacbookVersion1Observer(Integer id, String name, IStockProductObservable observable) {
        this.id = id;
        this.name = name;
        this.observable = observable;
    }

    @Override
    public void update() {
        System.out.println("Notified User: " + this.name + ", Id: " + this.id + ", Product: MacbookVersion1");
    }
}
