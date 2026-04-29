package p054c0;

import androidx.annotation.RestrictTo;
import java.util.List;
import p531e0.C32680k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: c0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3042c {

    /* renamed from: a */
    public final List<C32680k> f3403a;

    /* renamed from: b */
    public final char f3404b;

    /* renamed from: c */
    public final double f3405c;

    /* renamed from: d */
    public final double f3406d;

    /* renamed from: e */
    public final String f3407e;

    /* renamed from: f */
    public final String f3408f;

    /* renamed from: c */
    public static int m4839c(char c11, String str, String str2) {
        return (((c11 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* renamed from: a */
    public List<C32680k> m4840a() {
        return this.f3403a;
    }

    /* renamed from: b */
    public double m4841b() {
        return this.f3406d;
    }

    public int hashCode() {
        return m4839c(this.f3404b, this.f3408f, this.f3407e);
    }

    public C3042c(List<C32680k> list, char c11, double d11, double d12, String str, String str2) {
        this.f3403a = list;
        this.f3404b = c11;
        this.f3405c = d11;
        this.f3406d = d12;
        this.f3407e = str;
        this.f3408f = str2;
    }
}
