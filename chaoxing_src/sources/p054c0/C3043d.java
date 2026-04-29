package p054c0;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3043d {

    /* renamed from: c */
    public static final C3043d f3409c = new C3043d("COMPOSITION");

    /* renamed from: a */
    public final List<String> f3410a;

    /* renamed from: b */
    @Nullable
    public InterfaceC3044e f3411b;

    public C3043d(String... strArr) {
        this.f3410a = Arrays.asList(strArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3043d c3043d = (C3043d) obj;
            if (!this.f3410a.equals(c3043d.f3410a)) {
                return false;
            }
            InterfaceC3044e interfaceC3044e = this.f3411b;
            InterfaceC3044e interfaceC3044e2 = c3043d.f3411b;
            if (interfaceC3044e != null) {
                return interfaceC3044e.equals(interfaceC3044e2);
            }
            if (interfaceC3044e2 == null) {
                return true;
            }
        }
        return false;
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public C3043d m4842a(String str) {
        C3043d c3043d = new C3043d(this);
        c3043d.f3410a.add(str);
        return c3043d;
    }

    /* renamed from: b */
    public final boolean m4843b() {
        return this.f3410a.get(r0.size() - 1).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public boolean m4844c(String str, int i11) {
        if (i11 >= this.f3410a.size()) {
            return false;
        }
        boolean z11 = i11 == this.f3410a.size() - 1;
        String str2 = this.f3410a.get(i11);
        if (!str2.equals("**")) {
            return (z11 || (i11 == this.f3410a.size() + (-2) && m4843b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z11 && this.f3410a.get(i11 + 1).equals(str)) {
            return i11 == this.f3410a.size() + (-2) || (i11 == this.f3410a.size() + (-3) && m4843b());
        }
        if (z11) {
            return true;
        }
        int i12 = i11 + 1;
        if (i12 < this.f3410a.size() - 1) {
            return false;
        }
        return this.f3410a.get(i12).equals(str);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: d */
    public InterfaceC3044e m4845d() {
        return this.f3411b;
    }

    /* renamed from: f */
    public final boolean m4847f(String str) {
        return "__container".equals(str);
    }

    /* renamed from: g */
    public String m4848g() {
        return this.f3410a.toString();
    }

    public int hashCode() {
        int iHashCode = this.f3410a.hashCode() * 31;
        InterfaceC3044e interfaceC3044e = this.f3411b;
        return iHashCode + (interfaceC3044e != null ? interfaceC3044e.hashCode() : 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: i */
    public boolean m4850i(String str, int i11) {
        return "__container".equals(str) || i11 < this.f3410a.size() - 1 || this.f3410a.get(i11).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: j */
    public C3043d m4851j(InterfaceC3044e interfaceC3044e) {
        C3043d c3043d = new C3043d(this);
        c3043d.f3411b = interfaceC3044e;
        return c3043d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f3410a);
        sb2.append(",resolved=");
        sb2.append(this.f3411b != null);
        sb2.append('}');
        return sb2.toString();
    }

    public C3043d(C3043d c3043d) {
        this.f3410a = new ArrayList(c3043d.f3410a);
        this.f3411b = c3043d.f3411b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: e */
    public int m4846e(String str, int i11) {
        if (m4847f(str)) {
            return 0;
        }
        if (!this.f3410a.get(i11).equals("**")) {
            return 1;
        }
        if (i11 == this.f3410a.size() - 1 || !this.f3410a.get(i11 + 1).equals(str)) {
            return 0;
        }
        return 2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: h */
    public boolean m4849h(String str, int i11) {
        if (m4847f(str)) {
            return true;
        }
        if (i11 >= this.f3410a.size()) {
            return false;
        }
        if (this.f3410a.get(i11).equals(str) || this.f3410a.get(i11).equals("**") || this.f3410a.get(i11).equals("*")) {
            return true;
        }
        return false;
    }
}
