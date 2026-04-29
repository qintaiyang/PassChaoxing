package kotlinx.coroutines;

import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37063p0;
import kotlinx.coroutines.internal.C37079x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/ThreadLocalEventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
/* renamed from: kotlinx.coroutines.e3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36855e3 {

    /* renamed from: a */
    @NotNull
    public static final C36855e3 f136889a = new C36855e3();

    /* renamed from: b */
    @NotNull
    public static final ThreadLocal<AbstractC37091k1> f136890b = C37079x0.m152606b(new C37063p0("ThreadLocalEventLoop"));

    @Nullable
    /* renamed from: a */
    public final AbstractC37091k1 m151749a() {
        return f136890b.get();
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC37091k1 m151750b() {
        ThreadLocal<AbstractC37091k1> threadLocal = f136890b;
        AbstractC37091k1 abstractC37091k1 = threadLocal.get();
        if (abstractC37091k1 != null) {
            return abstractC37091k1;
        }
        AbstractC37091k1 abstractC37091k1M152695a = C37106n1.m152695a();
        threadLocal.set(abstractC37091k1M152695a);
        return abstractC37091k1M152695a;
    }

    /* renamed from: c */
    public final void m151751c() {
        f136890b.set(null);
    }

    /* renamed from: d */
    public final void m151752d(@NotNull AbstractC37091k1 abstractC37091k1) {
        f136890b.set(abstractC37091k1);
    }
}
