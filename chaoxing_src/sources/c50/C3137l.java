package c50;

import java.util.Comparator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c50.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C3137l<T> implements Comparator<T> {

    /* renamed from: a */
    @NotNull
    public final Comparator<T> f3766a;

    public C3137l(@NotNull Comparator<T> comparator) {
        C35645f0.m144276p(comparator, "comparator");
        this.f3766a = comparator;
    }

    @NotNull
    /* renamed from: a */
    public final Comparator<T> m5249a() {
        return this.f3766a;
    }

    @Override // java.util.Comparator
    public int compare(T t11, T t12) {
        return this.f3766a.compare(t12, t11);
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<T> reversed() {
        return this.f3766a;
    }
}
