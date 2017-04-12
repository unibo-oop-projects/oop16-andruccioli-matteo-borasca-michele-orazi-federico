package controller;

/**
 * Implementation of {@link StatusManager} interface by using singleton pattern.
 */
public final class StatusManagerImpl implements StatusManager {
    private static StatusManager SINGLETON = null;
    private Status actualStatus;

    private StatusManagerImpl() {
        this.actualStatus = Status.INITIALIZATION;
    }

    /**
     * Getter of the object as required in singleton pattern.
     * @return the singleton object.
     */
    public static StatusManager getStatusManager() {
        if (SINGLETON == null) {
            SINGLETON = new StatusManagerImpl();
        }
        return SINGLETON;
    }

    @Override
    public Status getGameStatus() {
        return this.actualStatus;
    }

    @Override
    public void setGameStatus(final Status status) {
        this.actualStatus = status;
    }

}
