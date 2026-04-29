package p20;

import io.reactivex.AbstractC34882z;
import java.util.List;
import r40.InterfaceC39427b;
import r40.InterfaceC39440o;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p20.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C38875b {

    /* renamed from: a */
    public final String f141758a;

    /* renamed from: b */
    public final boolean f141759b;

    /* renamed from: c */
    public final boolean f141760c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.b$a */
    public class a implements InterfaceC39427b<StringBuilder, String> {
        public a() {
        }

        @Override // r40.InterfaceC39427b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(StringBuilder sb2, String str) throws Exception {
            if (sb2.length() == 0) {
                sb2.append(str);
            } else {
                sb2.append(", ");
                sb2.append(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.b$b */
    public class b implements InterfaceC39440o<C38875b, String> {
        public b() {
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(C38875b c38875b) throws Exception {
            return c38875b.f141758a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.b$c */
    public class c implements InterfaceC39443r<C38875b> {
        public c() {
        }

        @Override // r40.InterfaceC39443r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C38875b c38875b) throws Exception {
            return c38875b.f141759b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.b$d */
    public class d implements InterfaceC39443r<C38875b> {
        public d() {
        }

        @Override // r40.InterfaceC39443r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C38875b c38875b) throws Exception {
            return c38875b.f141760c;
        }
    }

    public C38875b(String str, boolean z11) {
        this(str, z11, false);
    }

    public C38875b(String str, boolean z11, boolean z12) {
        this.f141758a = str;
        this.f141759b = z11;
        this.f141760c = z12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C38875b c38875b = (C38875b) obj;
        if (this.f141759b == c38875b.f141759b && this.f141760c == c38875b.f141760c) {
            return this.f141758a.equals(c38875b.f141758a);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f141758a.hashCode() * 31) + (this.f141759b ? 1 : 0)) * 31) + (this.f141760c ? 1 : 0);
    }

    public String toString() {
        return "Permission{name='" + this.f141758a + "', granted=" + this.f141759b + ", shouldShowRequestPermissionRationale=" + this.f141760c + '}';
    }

    /* renamed from: a */
    public final Boolean m158720a(List<C38875b> list) {
        return AbstractC34882z.fromIterable(list).all(new c()).m138087i();
    }

    /* renamed from: b */
    public final String m158721b(List<C38875b> list) {
        return ((StringBuilder) AbstractC34882z.fromIterable(list).map(new b()).collectInto(new StringBuilder(), new a()).m138087i()).toString();
    }

    /* renamed from: c */
    public final Boolean m158722c(List<C38875b> list) {
        return AbstractC34882z.fromIterable(list).any(new d()).m138087i();
    }

    public C38875b(List<C38875b> list) {
        this.f141758a = m158721b(list);
        this.f141759b = m158720a(list).booleanValue();
        this.f141760c = m158722c(list).booleanValue();
    }
}
