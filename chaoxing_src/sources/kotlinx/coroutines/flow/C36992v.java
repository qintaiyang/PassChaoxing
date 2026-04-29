package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.C36976l;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import p001a0.AbstractC0000a;
import q50.InterfaceC39210l;
import yt.C41767e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,428:1\n1#2:429\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36992v {

    /* renamed from: a */
    @NotNull
    public static final C37063p0 f137150a = new C37063p0(C41767e.f151484g);

    /* renamed from: b */
    @NotNull
    public static final C37063p0 f137151b = new C37063p0("PENDING");

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36980j<T> m152299a(T t11) {
        if (t11 == null) {
            t11 = (T) C36976l.f137128a;
        }
        return new StateFlowImpl(t11);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC36951e<T> m152302d(@NotNull InterfaceC36991u<? extends T> interfaceC36991u, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return (((i11 < 0 || i11 >= 2) && i11 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? C36985o.m152288e(interfaceC36991u, interfaceC35450i, i11, bufferOverflow) : interfaceC36991u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
    /* renamed from: e */
    public static final <T> T m152303e(@NotNull InterfaceC36980j<T> interfaceC36980j, @NotNull InterfaceC39210l<? super T, ? extends T> interfaceC39210l) {
        ?? r02;
        do {
            r02 = (Object) interfaceC36980j.getValue();
        } while (!interfaceC36980j.compareAndSet(r02, interfaceC39210l.invoke(r02)));
        return r02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final <T> void m152304f(@NotNull InterfaceC36980j<T> interfaceC36980j, @NotNull InterfaceC39210l<? super T, ? extends T> interfaceC39210l) {
        AbstractC0000a.b bVar;
        do {
            bVar = (Object) interfaceC36980j.getValue();
        } while (!interfaceC36980j.compareAndSet(bVar, interfaceC39210l.invoke(bVar)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static final <T> T m152305g(@NotNull InterfaceC36980j<T> interfaceC36980j, @NotNull InterfaceC39210l<? super T, ? extends T> interfaceC39210l) {
        AbstractC0000a.b bVar;
        T tInvoke;
        do {
            bVar = (Object) interfaceC36980j.getValue();
            tInvoke = interfaceC39210l.invoke(bVar);
        } while (!interfaceC36980j.compareAndSet(bVar, tInvoke));
        return tInvoke;
    }
}
