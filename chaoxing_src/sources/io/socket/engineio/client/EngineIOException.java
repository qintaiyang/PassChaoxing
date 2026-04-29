package io.socket.engineio.client;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EngineIOException extends Exception {
    public Object code;
    public String transport;

    public EngineIOException() {
    }

    public EngineIOException(String str) {
        super(str);
    }

    public EngineIOException(String str, Throwable th2) {
        super(str, th2);
    }

    public EngineIOException(Throwable th2) {
        super(th2);
    }
}
