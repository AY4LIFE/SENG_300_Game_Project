package ca.ucalgary.seng300;

/**
 * Starts {@link CentralServer} inside the JavaFX app process so a host can run the server
 * and connect as a client to {@code localhost} without a separate JVM.
 */
public final class EmbeddedServer {

    private static CentralServer instance;
    private static final Object LOCK = new Object();

    private EmbeddedServer() {}

    /**
     * Ensures the in-process server is listening. Safe to call from UI threads; blocks until the socket is bound.
     */
    public static CentralServer ensureStarted() {
        synchronized (LOCK) {
            if (instance != null) {
                return instance;
            }
            CentralServer server = new CentralServer();
            Thread t = new Thread(server::startServer, "embedded-central-server");
            t.setDaemon(true);
            t.start();
            try {
                server.awaitReady();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while starting embedded server", e);
            }
            instance = server;
            return instance;
        }
    }
}
