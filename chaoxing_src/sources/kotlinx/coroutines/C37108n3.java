package kotlinx.coroutines;

import kotlin.coroutines.InterfaceC35450i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.n3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37108n3 implements InterfaceC35450i.b, InterfaceC35450i.c<C37108n3> {

    /* renamed from: a */
    @NotNull
    public static final C37108n3 f137297a = new C37108n3();

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    public <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
        return (R) InterfaceC35450i.b.a.m143529a(this, r11, interfaceC39214p);
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @Nullable
    public <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> cVar) {
        return (E) InterfaceC35450i.b.a.m143530b(this, cVar);
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> cVar) {
        return InterfaceC35450i.b.a.m143531c(this, cVar);
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i plus(@NotNull InterfaceC35450i interfaceC35450i) {
        return InterfaceC35450i.b.a.m143532d(this, interfaceC35450i);
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b
    @NotNull
    public InterfaceC35450i.c<?> getKey() {
        return this;
    }
}
