package c50;

import java.util.Comparator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c50.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C3135j implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    @NotNull
    public static final C3135j f3764a = new C3135j();

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(@NotNull Comparable<Object> a11, @NotNull Comparable<Object> b11) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        return a11.compareTo(b11);
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<Comparable<? super Object>> reversed() {
        return C3136k.f3765a;
    }
}
