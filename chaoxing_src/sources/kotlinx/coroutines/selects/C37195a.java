package kotlinx.coroutines.selects;

import kotlin.coroutines.InterfaceC35446e;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC37170s1;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.selects.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37195a {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC37170s1
    /* renamed from: a */
    public static final <R> void m153076a(@NotNull InterfaceC37196b<? super R> interfaceC37196b, long j11, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l) {
        interfaceC37196b.mo153039a(new OnTimeout(j11).m153010b(), interfaceC39210l);
    }

    @InterfaceC37170s1
    /* renamed from: b */
    public static final <R> void m153077b(@NotNull InterfaceC37196b<? super R> interfaceC37196b, long j11, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l) {
        m153076a(interfaceC37196b, DelayKt.m151021e(j11), interfaceC39210l);
    }
}
