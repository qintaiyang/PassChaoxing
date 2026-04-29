package kotlin.collections;

import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35400n1<E> extends AbstractC35368d<E> implements RandomAccess {

    /* renamed from: a */
    @NotNull
    public final List<E> f133444a;

    /* renamed from: b */
    public int f133445b;

    /* renamed from: c */
    public int f133446c;

    /* JADX WARN: Multi-variable type inference failed */
    public C35400n1(@NotNull List<? extends E> list) {
        C35645f0.m144276p(list, "list");
        this.f133444a = list;
    }

    /* renamed from: d */
    public final void m142792d(int i11, int i12) {
        AbstractC35368d.Companion.m142478d(i11, i12, this.f133444a.size());
        this.f133445b = i11;
        this.f133446c = i12 - i11;
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    public E get(int i11) {
        AbstractC35368d.Companion.m142476b(i11, this.f133446c);
        return this.f133444a.get(this.f133445b + i11);
    }

    @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
    public int getSize() {
        return this.f133446c;
    }
}
