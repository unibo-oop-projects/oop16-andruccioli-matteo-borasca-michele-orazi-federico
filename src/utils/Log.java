package utils;

import view.View;

/**
 * A logger used to update view console, when a player makes something.
 */
public final class Log {

    private View view = null;

    private static class LazyHolder {
        private static final Log SINGLETON = new Log();
    }

    private Log() { }

    /**
     * Gets the Log object.
     * @return
     *        the Log object.
     */
    public static Log getLog() {
        return LazyHolder.SINGLETON;
    }

    /**
     * Registers a new view. If a new view is recorded while another view already exits, 
     * the second view will overwrite the first.
     * @param view
     *            represents the view to be registered.
     */
    public void registerView(final View view) {
        this.view = view;
    }

    /**
     * Sends a message to registered view.
     * @param msg
     *           the message to be sent.
     */
    public void send(final String msg) {
        if (view == null) {
            throw new IllegalStateException("ERROR: the field view is empty!"); 
        }
        this.view.updateLog(msg);
    }

}
