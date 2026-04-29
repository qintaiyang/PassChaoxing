package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.internal.C37068s;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.scheduling.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37177c extends C37182h {

    /* renamed from: g */
    @NotNull
    public static final C37177c f137449g = new C37177c();

    public C37177c() {
        super(C37188n.f137470c, C37188n.f137471d, C37188n.f137472e, C37188n.f137468a);
    }

    @Override // kotlinx.coroutines.scheduling.C37182h, kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return "Dispatchers.Default";
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InterfaceC37170s1
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i11) {
        C37068s.m152564a(i11);
        if (i11 >= C37188n.f137470c) {
            return this;
        }
        return super.limitedParallelism(i11);
    }

    /* renamed from: r0 */
    public final void m152974r0() {
        super.close();
    }
}
