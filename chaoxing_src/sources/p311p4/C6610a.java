package p311p4;

import androidx.annotation.MainThread;
import java.util.concurrent.Executor;
import p321q4.C6684c;
import p321q4.C6687f;
import p321q4.C6692k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6610a {
    @MainThread
    /* renamed from: a */
    public static <T> InterfaceC6611b<T> m21745a(InterfaceC6612c<T> callable, Executor executor) {
        return new C6684c().mo21748b(callable, executor);
    }

    @MainThread
    /* renamed from: b */
    public static <T> InterfaceC6611b<T> m21746b(InterfaceC6612c<T> callable) {
        return new C6687f().mo21749a(callable);
    }

    @MainThread
    /* renamed from: c */
    public static <T> InterfaceC6611b<T> m21747c(InterfaceC6612c<T> callable) {
        return new C6692k().mo21749a(callable);
    }
}
