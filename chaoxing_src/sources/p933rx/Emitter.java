package p933rx;

import p933rx.functions.InterfaceC39657m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface Emitter<T> extends InterfaceC39631f<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum BackpressureMode {
        NONE,
        ERROR,
        BUFFER,
        DROP,
        LATEST
    }

    long requested();

    void setCancellation(InterfaceC39657m interfaceC39657m);

    void setSubscription(InterfaceC39924m interfaceC39924m);
}
