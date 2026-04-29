package p1110y4;

import io.reactivex.AbstractC34882z;
import java.util.List;
import r40.InterfaceC39427b;
import r40.InterfaceC39440o;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41538a {

    /* renamed from: a */
    public final String f150905a;

    /* renamed from: b */
    public final boolean f150906b;

    /* renamed from: c */
    public final boolean f150907c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.a$a */
    public class a implements InterfaceC39427b<StringBuilder, String> {
        public a() {
        }

        @Override // r40.InterfaceC39427b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(StringBuilder s11, String s22) throws Exception {
            if (s11.length() == 0) {
                s11.append(s22);
            } else {
                s11.append(", ");
                s11.append(s22);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.a$b */
    public class b implements InterfaceC39440o<C41538a, String> {
        public b() {
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(C41538a permission) throws Exception {
            return permission.f150905a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.a$c */
    public class c implements InterfaceC39443r<C41538a> {
        public c() {
        }

        @Override // r40.InterfaceC39443r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C41538a permission) throws Exception {
            return permission.f150906b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.a$d */
    public class d implements InterfaceC39443r<C41538a> {
        public d() {
        }

        @Override // r40.InterfaceC39443r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C41538a permission) throws Exception {
            return permission.f150907c;
        }
    }

    public C41538a(String name, boolean granted) {
        this(name, granted, false);
    }

    public C41538a(String name, boolean granted, boolean shouldShowRequestPermissionRationale) {
        this.f150905a = name;
        this.f150906b = granted;
        this.f150907c = shouldShowRequestPermissionRationale;
    }

    public boolean equals(final Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        C41538a c41538a = (C41538a) o11;
        if (this.f150906b == c41538a.f150906b && this.f150907c == c41538a.f150907c) {
            return this.f150905a.equals(c41538a.f150905a);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f150905a.hashCode() * 31) + (this.f150906b ? 1 : 0)) * 31) + (this.f150907c ? 1 : 0);
    }

    public String toString() {
        return "Permission{name='" + this.f150905a + "', granted=" + this.f150906b + ", shouldShowRequestPermissionRationale=" + this.f150907c + '}';
    }

    /* renamed from: a */
    public final Boolean m168033a(List<C41538a> permissions) {
        return AbstractC34882z.fromIterable(permissions).all(new c()).m138087i();
    }

    /* renamed from: b */
    public final String m168034b(List<C41538a> permissions) {
        return ((StringBuilder) AbstractC34882z.fromIterable(permissions).map(new b()).collectInto(new StringBuilder(), new a()).m138087i()).toString();
    }

    /* renamed from: c */
    public final Boolean m168035c(List<C41538a> permissions) {
        return AbstractC34882z.fromIterable(permissions).any(new d()).m138087i();
    }

    public C41538a(List<C41538a> permissions) {
        this.f150905a = m168034b(permissions);
        this.f150906b = m168033a(permissions).booleanValue();
        this.f150907c = m168035c(permissions).booleanValue();
    }
}
