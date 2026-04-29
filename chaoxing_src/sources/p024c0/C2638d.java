package p024c0;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2638d {

    /* renamed from: c */
    public static final C2638d f2049c = new C2638d("COMPOSITION");

    /* renamed from: a */
    public final List<String> f2050a;

    /* renamed from: b */
    @Nullable
    public InterfaceC2639e f2051b;

    public C2638d(String... strArr) {
        this.f2050a = Arrays.asList(strArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2638d c2638d = (C2638d) obj;
            if (!this.f2050a.equals(c2638d.f2050a)) {
                return false;
            }
            InterfaceC2639e interfaceC2639e = this.f2051b;
            InterfaceC2639e interfaceC2639e2 = c2638d.f2051b;
            if (interfaceC2639e != null) {
                return interfaceC2639e.equals(interfaceC2639e2);
            }
            if (interfaceC2639e2 == null) {
                return true;
            }
        }
        return false;
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public C2638d m2038a(String str) {
        C2638d c2638d = new C2638d(this);
        c2638d.f2050a.add(str);
        return c2638d;
    }

    /* renamed from: b */
    public final boolean m2039b() {
        return this.f2050a.get(r0.size() - 1).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public boolean m2040c(String str, int i9) {
        if (i9 >= this.f2050a.size()) {
            return false;
        }
        boolean z9 = i9 == this.f2050a.size() - 1;
        String str2 = this.f2050a.get(i9);
        if (!str2.equals("**")) {
            return (z9 || (i9 == this.f2050a.size() + (-2) && m2039b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z9 && this.f2050a.get(i9 + 1).equals(str)) {
            return i9 == this.f2050a.size() + (-2) || (i9 == this.f2050a.size() + (-3) && m2039b());
        }
        if (z9) {
            return true;
        }
        int i10 = i9 + 1;
        if (i10 < this.f2050a.size() - 1) {
            return false;
        }
        return this.f2050a.get(i10).equals(str);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: d */
    public InterfaceC2639e m2041d() {
        return this.f2051b;
    }

    /* renamed from: f */
    public final boolean m2043f(String str) {
        return "__container".equals(str);
    }

    /* renamed from: g */
    public String m2044g() {
        return this.f2050a.toString();
    }

    public int hashCode() {
        int iHashCode = this.f2050a.hashCode() * 31;
        InterfaceC2639e interfaceC2639e = this.f2051b;
        return iHashCode + (interfaceC2639e != null ? interfaceC2639e.hashCode() : 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: i */
    public boolean m2046i(String str, int i9) {
        return "__container".equals(str) || i9 < this.f2050a.size() - 1 || this.f2050a.get(i9).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: j */
    public C2638d m2047j(InterfaceC2639e interfaceC2639e) {
        C2638d c2638d = new C2638d(this);
        c2638d.f2051b = interfaceC2639e;
        return c2638d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f2050a);
        sb.append(",resolved=");
        sb.append(this.f2051b != null);
        sb.append('}');
        return sb.toString();
    }

    public C2638d(C2638d c2638d) {
        this.f2050a = new ArrayList(c2638d.f2050a);
        this.f2051b = c2638d.f2051b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: e */
    public int m2042e(String str, int i9) {
        if (m2043f(str)) {
            return 0;
        }
        if (!this.f2050a.get(i9).equals("**")) {
            return 1;
        }
        if (i9 == this.f2050a.size() - 1 || !this.f2050a.get(i9 + 1).equals(str)) {
            return 0;
        }
        return 2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: h */
    public boolean m2045h(String str, int i9) {
        if (m2043f(str)) {
            return true;
        }
        if (i9 >= this.f2050a.size()) {
            return false;
        }
        if (this.f2050a.get(i9).equals(str) || this.f2050a.get(i9).equals("**") || this.f2050a.get(i9).equals("*")) {
            return true;
        }
        return false;
    }
}
