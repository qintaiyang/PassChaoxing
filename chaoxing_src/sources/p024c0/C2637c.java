package p024c0;

import androidx.annotation.RestrictTo;
import java.util.List;
import p190e0.C5788k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: c0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2637c {

    /* renamed from: a */
    public final List<C5788k> f2043a;

    /* renamed from: b */
    public final char f2044b;

    /* renamed from: c */
    public final double f2045c;

    /* renamed from: d */
    public final double f2046d;

    /* renamed from: e */
    public final String f2047e;

    /* renamed from: f */
    public final String f2048f;

    /* renamed from: c */
    public static int m2035c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* renamed from: a */
    public List<C5788k> m2036a() {
        return this.f2043a;
    }

    /* renamed from: b */
    public double m2037b() {
        return this.f2046d;
    }

    public int hashCode() {
        return m2035c(this.f2044b, this.f2048f, this.f2047e);
    }

    public C2637c(List<C5788k> list, char c10, double d10, double d11, String str, String str2) {
        this.f2043a = list;
        this.f2044b = c10;
        this.f2045c = d10;
        this.f2046d = d11;
        this.f2047e = str;
        this.f2048f = str2;
    }
}
