package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.InterfaceC35450i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.internal.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36970f implements InterfaceC35450i {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final Throwable f137123a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC35450i f137124b;

    @Override // kotlin.coroutines.InterfaceC35450i
    public <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
        return (R) this.f137124b.fold(r11, interfaceC39214p);
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @Nullable
    public <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> cVar) {
        return (E) this.f137124b.get(cVar);
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> cVar) {
        return this.f137124b.minusKey(cVar);
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i plus(@NotNull InterfaceC35450i interfaceC35450i) {
        return this.f137124b.plus(interfaceC35450i);
    }

    public C36970f(@NotNull Throwable th2, @NotNull InterfaceC35450i interfaceC35450i) {
        this.f137123a = th2;
        this.f137124b = interfaceC35450i;
    }
}
