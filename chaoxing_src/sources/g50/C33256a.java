package g50;

import j50.InterfaceC35063f;
import java.util.concurrent.CancellationException;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.InterfaceC35673t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCancellationException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellationException.kt\nkotlin/coroutines/cancellation/CancellationExceptionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
/* renamed from: g50.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C33256a {
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: a */
    public static final CancellationException m134982a(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: b */
    public static final CancellationException m134983b(Throwable th2) {
        CancellationException cancellationException = new CancellationException(th2 != null ? String.valueOf(th2) : null);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: c */
    public static /* synthetic */ void m134984c() {
    }
}
