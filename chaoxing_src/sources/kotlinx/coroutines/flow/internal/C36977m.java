package kotlinx.coroutines.flow.internal;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37239y1
/* renamed from: kotlinx.coroutines.flow.internal.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36977m<T> implements InterfaceC36952f<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36825s<T> f137131a;

    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objMo151192x = this.f137131a.mo151192x(t11, interfaceC35446e);
        return objMo151192x == C35460b.m143544l() ? objMo151192x : C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36977m(@NotNull InterfaceC36825s<? super T> interfaceC36825s) {
        this.f137131a = interfaceC36825s;
    }
}
