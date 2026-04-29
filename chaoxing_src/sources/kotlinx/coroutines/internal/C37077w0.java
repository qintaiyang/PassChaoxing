package kotlinx.coroutines.internal;

import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.internal.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37077w0 implements InterfaceC35450i.c<C37075v0<?>> {

    /* renamed from: a */
    @NotNull
    public final ThreadLocal<?> f137237a;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C37077w0) && C35645f0.m144267g(this.f137237a, ((C37077w0) obj).f137237a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ C37077w0 m152594c(C37077w0 c37077w0, ThreadLocal threadLocal, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            threadLocal = c37077w0.f137237a;
        }
        return c37077w0.m152596b(threadLocal);
    }

    /* renamed from: a */
    public final ThreadLocal<?> m152595a() {
        return this.f137237a;
    }

    @NotNull
    /* renamed from: b */
    public final C37077w0 m152596b(@NotNull ThreadLocal<?> threadLocal) {
        return new C37077w0(threadLocal);
    }

    public int hashCode() {
        return this.f137237a.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f137237a + ')';
    }

    public C37077w0(@NotNull ThreadLocal<?> threadLocal) {
        this.f137237a = threadLocal;
    }
}
