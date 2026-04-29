package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35659m0<T> {

    /* renamed from: a */
    public final int f133675a;

    /* renamed from: b */
    public int f133676b;

    /* renamed from: c */
    @NotNull
    public final T[] f133677c;

    /* renamed from: c */
    public abstract int mo144238c(@NotNull T t11);

    /* renamed from: a */
    public final void m144325a(@NotNull T spreadArgument) {
        C35645f0.m144276p(spreadArgument, "spreadArgument");
        T[] tArr = this.f133677c;
        int i11 = this.f133676b;
        this.f133676b = i11 + 1;
        tArr[i11] = spreadArgument;
    }

    /* renamed from: b */
    public final int m144326b() {
        return this.f133676b;
    }

    /* renamed from: e */
    public final void m144327e(int i11) {
        this.f133676b = i11;
    }

    /* renamed from: f */
    public final int m144328f() {
        int i11 = this.f133675a - 1;
        int iMo144238c = 0;
        if (i11 >= 0) {
            int i12 = 0;
            while (true) {
                T t11 = this.f133677c[i12];
                iMo144238c += t11 != null ? mo144238c(t11) : 1;
                if (i12 == i11) {
                    break;
                }
                i12++;
            }
        }
        return iMo144238c;
    }

    @NotNull
    /* renamed from: g */
    public final T m144329g(@NotNull T values, @NotNull T result) {
        int i11;
        C35645f0.m144276p(values, "values");
        C35645f0.m144276p(result, "result");
        int i12 = this.f133675a - 1;
        int i13 = 0;
        if (i12 >= 0) {
            int i14 = 0;
            int i15 = 0;
            i11 = 0;
            while (true) {
                T t11 = this.f133677c[i14];
                if (t11 != null) {
                    if (i15 < i14) {
                        int i16 = i14 - i15;
                        System.arraycopy(values, i15, result, i11, i16);
                        i11 += i16;
                    }
                    int iMo144238c = mo144238c(t11);
                    System.arraycopy(t11, 0, result, i11, iMo144238c);
                    i11 += iMo144238c;
                    i15 = i14 + 1;
                }
                if (i14 == i12) {
                    break;
                }
                i14++;
            }
            i13 = i15;
        } else {
            i11 = 0;
        }
        int i17 = this.f133675a;
        if (i13 < i17) {
            System.arraycopy(values, i13, result, i11, i17 - i13);
        }
        return result;
    }

    public AbstractC35659m0(int i11) {
        this.f133675a = i11;
        this.f133677c = (T[]) new Object[i11];
    }

    /* renamed from: d */
    public static /* synthetic */ void m144324d() {
    }
}
