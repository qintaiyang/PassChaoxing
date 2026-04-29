package kotlinx.coroutines.flow.internal;

import h50.C33548f;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannelFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelFlow.kt\nkotlinx/coroutines/flow/internal/ChannelFlowKt\n+ 2 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,245:1\n95#2,5:246\n*S KotlinDebug\n*F\n+ 1 ChannelFlow.kt\nkotlinx/coroutines/flow/internal/ChannelFlowKt\n*L\n226#1:246,5\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.internal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36968d {
    @NotNull
    /* renamed from: b */
    public static final <T> ChannelFlow<T> m152275b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        ChannelFlow<T> channelFlow = interfaceC36951e instanceof ChannelFlow ? (ChannelFlow) interfaceC36951e : null;
        if (channelFlow == null) {
            return new C36969e(interfaceC36951e, null, 0, null, 14, null);
        }
        return channelFlow;
    }

    /* renamed from: d */
    public static /* synthetic */ Object m152277d(InterfaceC35450i interfaceC35450i, Object obj, Object obj2, InterfaceC39214p interfaceC39214p, InterfaceC35446e interfaceC35446e, int i11, Object obj3) {
        if ((i11 & 4) != 0) {
            obj2 = ThreadContextKt.m152432b(interfaceC35450i);
        }
        return m152276c(interfaceC35450i, obj, obj2, interfaceC39214p, interfaceC35446e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final <T> InterfaceC36952f<T> m152278e(InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35450i interfaceC35450i) {
        return interfaceC36952f instanceof C36977m ? true : interfaceC36952f instanceof C36975k ? interfaceC36952f : new UndispatchedContextCollector(interfaceC36952f, interfaceC35450i);
    }

    @Nullable
    /* renamed from: c */
    public static final <T, V> Object m152276c(@NotNull InterfaceC35450i interfaceC35450i, V v11, @NotNull Object obj, @NotNull InterfaceC39214p<? super V, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        Object objM152433c = ThreadContextKt.m152433c(interfaceC35450i, obj);
        try {
            Object objInvoke = ((InterfaceC39214p) C35679w0.m144486q(interfaceC39214p, 2)).invoke(v11, new C36978n(interfaceC35446e, interfaceC35450i));
            ThreadContextKt.m152431a(interfaceC35450i, objM152433c);
            if (objInvoke == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            return objInvoke;
        } catch (Throwable th2) {
            ThreadContextKt.m152431a(interfaceC35450i, objM152433c);
            throw th2;
        }
    }
}
