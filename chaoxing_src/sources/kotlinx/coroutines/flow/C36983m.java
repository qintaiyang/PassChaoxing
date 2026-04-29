package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36983m<T> extends AbstractFlow<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC39214p<InterfaceC36952f<? super T>, InterfaceC35446e<? super C35487h2>, Object> f137138a;

    @Override // kotlinx.coroutines.flow.AbstractFlow
    @Nullable
    /* renamed from: d */
    public Object mo151788d(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objInvoke = this.f137138a.invoke(interfaceC36952f, interfaceC35446e);
        return objInvoke == C35460b.m143544l() ? objInvoke : C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36983m(@NotNull InterfaceC39214p<? super InterfaceC36952f<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        this.f137138a = interfaceC39214p;
    }
}
