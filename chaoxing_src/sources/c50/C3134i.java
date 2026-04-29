package c50;

import java.util.Comparator;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c50.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3134i extends C3133h {
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: A0 */
    public static final <T> T m5241A0(T t11, @NotNull T[] other, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(comparator, "comparator");
        for (T t12 : other) {
            if (comparator.compare(t11, t12) < 0) {
                t11 = t12;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: B0 */
    public static final <T> T m5242B0(T t11, T t12, T t13, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(comparator, "comparator");
        return (T) m5243C0(t11, m5243C0(t12, t13, comparator), comparator);
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: C0 */
    public static final <T> T m5243C0(T t11, T t12, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(comparator, "comparator");
        return comparator.compare(t11, t12) <= 0 ? t11 : t12;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: D0 */
    public static final <T> T m5244D0(T t11, @NotNull T[] other, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(comparator, "comparator");
        for (T t12 : other) {
            if (comparator.compare(t11, t12) > 0) {
                t11 = t12;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: y0 */
    public static final <T> T m5245y0(T t11, T t12, T t13, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(comparator, "comparator");
        return (T) m5246z0(t11, m5246z0(t12, t13, comparator), comparator);
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: z0 */
    public static final <T> T m5246z0(T t11, T t12, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(comparator, "comparator");
        return comparator.compare(t11, t12) >= 0 ? t11 : t12;
    }
}
