package p402y4;

import io.reactivex.z;
import java.util.List;
import r40.o;
import r40.r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7809a {

    /* renamed from: a */
    public final String f24233a;

    /* renamed from: b */
    public final boolean f24234b;

    /* renamed from: c */
    public final boolean f24235c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.a$a */
    public class a implements r40.b<StringBuilder, String> {
        public a() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(StringBuilder s9, String s22) throws Exception {
            if (s9.length() == 0) {
                s9.append(s22);
            } else {
                s9.append(", ");
                s9.append(s22);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.a$b */
    public class b implements o<C7809a, String> {
        public b() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(C7809a permission) throws Exception {
            return permission.f24233a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.a$c */
    public class c implements r<C7809a> {
        public c() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C7809a permission) throws Exception {
            return permission.f24234b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.a$d */
    public class d implements r<C7809a> {
        public d() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C7809a permission) throws Exception {
            return permission.f24235c;
        }
    }

    public C7809a(String name, boolean granted) {
        this(name, granted, false);
    }

    public C7809a(String name, boolean granted, boolean shouldShowRequestPermissionRationale) {
        this.f24233a = name;
        this.f24234b = granted;
        this.f24235c = shouldShowRequestPermissionRationale;
    }

    public boolean equals(final Object o9) {
        if (this == o9) {
            return true;
        }
        if (o9 == null || getClass() != o9.getClass()) {
            return false;
        }
        C7809a c7809a = (C7809a) o9;
        if (this.f24234b == c7809a.f24234b && this.f24235c == c7809a.f24235c) {
            return this.f24233a.equals(c7809a.f24233a);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f24233a.hashCode() * 31) + (this.f24234b ? 1 : 0)) * 31) + (this.f24235c ? 1 : 0);
    }

    public String toString() {
        return "Permission{name='" + this.f24233a + "', granted=" + this.f24234b + ", shouldShowRequestPermissionRationale=" + this.f24235c + '}';
    }

    /* renamed from: a */
    public final Boolean m25770a(List<C7809a> permissions) {
        return (Boolean) z.fromIterable(permissions).all(new c()).i();
    }

    /* renamed from: b */
    public final String m25771b(List<C7809a> permissions) {
        return ((StringBuilder) z.fromIterable(permissions).map(new b()).collectInto(new StringBuilder(), new a()).i()).toString();
    }

    /* renamed from: c */
    public final Boolean m25772c(List<C7809a> permissions) {
        return (Boolean) z.fromIterable(permissions).any(new d()).i();
    }

    public C7809a(List<C7809a> permissions) {
        this.f24233a = m25771b(permissions);
        this.f24234b = m25770a(permissions).booleanValue();
        this.f24235c = m25772c(permissions).booleanValue();
    }
}
