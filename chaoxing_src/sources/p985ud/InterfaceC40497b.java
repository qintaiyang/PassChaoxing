package p985ud;

import androidx.lifecycle.LifecycleOwner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ud.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC40497b<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ud.b$a */
    public interface a {
        /* renamed from: a */
        <T> InterfaceC40497b<T> mo31222a(InterfaceC40498c<T> jobCallable);
    }

    /* renamed from: a */
    void mo31204a(LifecycleOwner owner, InterfaceC40499d<T> callback);

    /* renamed from: b */
    void mo31205b(InterfaceC40499d<T> callback);

    void cancel();

    void execute();

    boolean isCanceled();
}
