package kotlin.reflect.jvm.internal.impl.name;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.name.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36203c {

    /* renamed from: c */
    public static final C36203c f135291c = new C36203c("");

    /* renamed from: a */
    @NotNull
    public final C36204d f135292a;

    /* renamed from: b */
    public transient C36203c f135293b;

    public C36203c(@NotNull String str) {
        if (str == null) {
            m147301a(1);
        }
        this.f135292a = new C36204d(str, this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C36203c) && this.f135292a.equals(((C36203c) obj).f135292a);
    }

    @NotNull
    /* renamed from: k */
    public static C36203c m147302k(@NotNull C36206f c36206f) {
        if (c36206f == null) {
            m147301a(13);
        }
        return new C36203c(C36204d.m147313m(c36206f));
    }

    @NotNull
    /* renamed from: b */
    public String m147303b() {
        String strM147314b = this.f135292a.m147314b();
        if (strM147314b == null) {
            m147301a(4);
        }
        return strM147314b;
    }

    @NotNull
    /* renamed from: c */
    public C36203c m147304c(@NotNull C36206f c36206f) {
        if (c36206f == null) {
            m147301a(8);
        }
        return new C36203c(this.f135292a.m147315c(c36206f), this);
    }

    /* renamed from: d */
    public boolean m147305d() {
        return this.f135292a.m147317e();
    }

    @NotNull
    /* renamed from: e */
    public C36203c m147306e() {
        C36203c c36203c = this.f135293b;
        if (c36203c != null) {
            if (c36203c == null) {
                m147301a(6);
            }
            return c36203c;
        }
        if (m147305d()) {
            throw new IllegalStateException("root");
        }
        C36203c c36203c2 = new C36203c(this.f135292a.m147319g());
        this.f135293b = c36203c2;
        return c36203c2;
    }

    @NotNull
    /* renamed from: f */
    public List<C36206f> m147307f() {
        List<C36206f> listM147320h = this.f135292a.m147320h();
        if (listM147320h == null) {
            m147301a(11);
        }
        return listM147320h;
    }

    @NotNull
    /* renamed from: g */
    public C36206f m147308g() {
        C36206f c36206fM147321i = this.f135292a.m147321i();
        if (c36206fM147321i == null) {
            m147301a(9);
        }
        return c36206fM147321i;
    }

    @NotNull
    /* renamed from: h */
    public C36206f m147309h() {
        C36206f c36206fM147322j = this.f135292a.m147322j();
        if (c36206fM147322j == null) {
            m147301a(10);
        }
        return c36206fM147322j;
    }

    public int hashCode() {
        return this.f135292a.hashCode();
    }

    /* renamed from: i */
    public boolean m147310i(@NotNull C36206f c36206f) {
        if (c36206f == null) {
            m147301a(12);
        }
        return this.f135292a.m147323k(c36206f);
    }

    @NotNull
    /* renamed from: j */
    public C36204d m147311j() {
        C36204d c36204d = this.f135292a;
        if (c36204d == null) {
            m147301a(5);
        }
        return c36204d;
    }

    public String toString() {
        return this.f135292a.toString();
    }

    public C36203c(@NotNull C36204d c36204d) {
        if (c36204d == null) {
            m147301a(2);
        }
        this.f135292a = c36204d;
    }

    /* renamed from: a */
    public static /* synthetic */ void m147301a(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i12 = 2;
                break;
            case 8:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i11) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = MapBundleKey.OfflineMapKey.OFFLINE_CHILD;
                break;
            case 12:
                objArr[2] = "startsWith";
                break;
            case 13:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public C36203c(@NotNull C36204d c36204d, C36203c c36203c) {
        if (c36204d == null) {
            m147301a(3);
        }
        this.f135292a = c36204d;
        this.f135293b = c36203c;
    }
}
