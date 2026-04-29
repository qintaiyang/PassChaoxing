package org.apache.commons.httpclient.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TimeoutController {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TimeoutException extends Exception {
    }

    public static void execute(Thread thread, long j11) throws InterruptedException, TimeoutException {
        thread.start();
        try {
            thread.join(j11);
        } catch (InterruptedException unused) {
        }
        if (thread.isAlive()) {
            thread.interrupt();
            throw new TimeoutException();
        }
    }

    private TimeoutController() {
    }

    public static void execute(Runnable runnable, long j11) throws InterruptedException, TimeoutException {
        Thread thread = new Thread(runnable, "Timeout guard");
        thread.setDaemon(true);
        execute(thread, j11);
    }
}
