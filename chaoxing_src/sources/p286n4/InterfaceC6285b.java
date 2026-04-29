package p286n4;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC6285b<T> {

    /* renamed from: a */
    public static final int f19353a = 0;

    /* renamed from: b */
    public static final int f19354b = 1;

    /* renamed from: c */
    public static final int f19355c = 10;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n4.b$a */
    public interface a extends b {
        /* renamed from: b */
        <T> InterfaceC6285b<T> mo20991b(InterfaceC6286c<T> callable, Executor executor);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n4.b$b */
    public interface b {
        /* renamed from: a */
        <T> InterfaceC6285b<T> mo20992a(InterfaceC6286c<T> callable);
    }

    /* renamed from: a */
    void mo20990a(InterfaceC6287d<T> callback);

    boolean cancel();

    boolean isCanceled();

    boolean isDone();
}
