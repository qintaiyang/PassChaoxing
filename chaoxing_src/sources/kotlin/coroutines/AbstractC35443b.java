package kotlin.coroutines;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36742u;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.InterfaceC35450i.b;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC36742u
/* renamed from: kotlin.coroutines.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35443b<B extends InterfaceC35450i.b, E extends B> implements InterfaceC35450i.c<E> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC39210l<InterfaceC35450i.b, E> f133492a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35450i.c<?> f133493b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.i$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, q50.l<? super kotlin.coroutines.i$b, ? extends E extends B>, q50.l<kotlin.coroutines.i$b, E extends B>] */
    public AbstractC35443b(@NotNull InterfaceC35450i.c<B> baseKey, @NotNull InterfaceC39210l<? super InterfaceC35450i.b, ? extends E> safeCast) {
        C35645f0.m144276p(baseKey, "baseKey");
        C35645f0.m144276p(safeCast, "safeCast");
        this.f133492a = safeCast;
        this.f133493b = baseKey instanceof AbstractC35443b ? (InterfaceC35450i.c<B>) ((AbstractC35443b) baseKey).f133493b : baseKey;
    }

    /* renamed from: a */
    public final boolean m143509a(@NotNull InterfaceC35450i.c<?> key) {
        C35645f0.m144276p(key, "key");
        return key == this || this.f133493b == key;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lkotlin/coroutines/i$b;)TE; */
    @Nullable
    /* renamed from: b */
    public final InterfaceC35450i.b m143510b(@NotNull InterfaceC35450i.b element) {
        C35645f0.m144276p(element, "element");
        return (InterfaceC35450i.b) this.f133492a.invoke(element);
    }
}
