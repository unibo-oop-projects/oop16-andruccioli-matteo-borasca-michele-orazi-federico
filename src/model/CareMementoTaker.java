package model;

/**
 * 
 * Class that manages the actual saved memento, is a thread-safe Singleton.
 *
 */
public final class CareMementoTaker {

    private ModelMemento memento;

    private static class CareMementoTakerHolder {
        private static final CareMementoTaker SINGLETON = new CareMementoTaker();
    }

    private CareMementoTaker() {
    }

    /**
     * 
     * @return The instance of CareMementoTaker.
     */
    public static CareMementoTaker getInstance() {
        return CareMementoTakerHolder.SINGLETON;
    }

    /**
     * 
     * @param memento
     *            Memento to save.
     */
    public void addMemento(final ModelMemento memento) {
        this.memento = memento;
    }

    /**
     * 
     * @return The memento
     */
    public ModelMemento getMemento() {
        return this.memento;
    }
}
