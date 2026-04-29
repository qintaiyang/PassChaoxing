package h50;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h50.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C33551i implements InterfaceC35446e<C35487h2> {

    /* renamed from: a */
    @Nullable
    public Result<C35487h2> f128375a;

    /* renamed from: a */
    public final void m135809a() {
        synchronized (this) {
            while (true) {
                try {
                    Result<C35487h2> result = this.f128375a;
                    if (result == null) {
                        C35645f0.m144274n(this, "null cannot be cast to non-null type java.lang.Object");
                        wait();
                    } else {
                        C35328a1.m140697n(result.m170515unboximpl());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    public void resumeWith(@NotNull Object obj) {
        synchronized (this) {
            this.f128375a = Result.m170505boximpl(obj);
            C35645f0.m144274n(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
    }

    @Nullable
    /* renamed from: b */
    public final Result<C35487h2> m135810b() {
        return this.f128375a;
    }

    /* renamed from: c */
    public final void m135811c(@Nullable Result<C35487h2> result) {
        this.f128375a = result;
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }
}
