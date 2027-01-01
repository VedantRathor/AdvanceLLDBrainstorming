package pattern.observer.NotifyMeAmazon;

import java.util.ArrayList;
import java.util.List;

public class MacBookVersion1 implements IStockProductObservable {
    private final List<IStockProductObserver> observers;
    private Integer qty;

    public MacBookVersion1(Integer qty) {
        this.observers = new ArrayList<>();
        this.qty = qty;
    }

    @Override
    public void add(IStockProductObserver iStockProductObserver) {
        observers.add(iStockProductObserver);
    }

    @Override
    public void remove(IStockProductObserver iStockProductObserver) {
        observers.remove(iStockProductObserver);
    }

    @Override
    public void notifyObserver() {
        for (IStockProductObserver observer: observers) {
            observer.update();
        }
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        Integer curr = this.qty;
        this.qty += qty;

        if (curr == 0) {
            // notify users
            this.notifyObserver();
        }
    }
}
