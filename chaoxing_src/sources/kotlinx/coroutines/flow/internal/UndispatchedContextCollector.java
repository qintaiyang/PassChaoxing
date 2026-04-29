package kotlinx.coroutines.flow.internal;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class UndispatchedContextCollector<T> implements InterfaceC36952f<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35450i f137115a;

    /* renamed from: b */
    @NotNull
    public final Object f137116b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39214p<T, InterfaceC35446e<? super C35487h2>, Object> f137117c;

    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM152276c = C36968d.m152276c(this.f137115a, t11, this.f137116b, this.f137117c, interfaceC35446e);
        return objM152276c == C35460b.m143544l() ? objM152276c : C35487h2.f133515a;
    }

    public UndispatchedContextCollector(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35450i interfaceC35450i) {
        this.f137115a = interfaceC35450i;
        this.f137116b = ThreadContextKt.m152432b(interfaceC35450i);
        this.f137117c = new UndispatchedContextCollector$emitRef$1(interfaceC36952f, null);
    }
}
