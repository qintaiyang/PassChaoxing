package kotlin.reflect.jvm.internal.impl.name;

import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.C35340a0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.name.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36204d {

    /* renamed from: e */
    public static final C36206f f135294e = C36206f.m147337k("<root>");

    /* renamed from: f */
    public static final Pattern f135295f = Pattern.compile("\\.");

    /* renamed from: g */
    public static final InterfaceC39210l<String, C36206f> f135296g = new a();

    /* renamed from: a */
    @NotNull
    public final String f135297a;

    /* renamed from: b */
    public transient C36203c f135298b;

    /* renamed from: c */
    public transient C36204d f135299c;

    /* renamed from: d */
    public transient C36206f f135300d;

    public C36204d(@NotNull String str, @NotNull C36203c c36203c) {
        if (str == null) {
            m147312a(0);
        }
        if (c36203c == null) {
            m147312a(1);
        }
        this.f135297a = str;
        this.f135298b = c36203c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C36204d) && this.f135297a.equals(((C36204d) obj).f135297a);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.name.d$a */
    public static class a implements InterfaceC39210l<String, C36206f> {
        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C36206f invoke(String str) {
            return C36206f.m147334e(str);
        }
    }

    @NotNull
    /* renamed from: m */
    public static C36204d m147313m(@NotNull C36206f c36206f) {
        if (c36206f == null) {
            m147312a(16);
        }
        return new C36204d(c36206f.m147338b(), C36203c.f135291c.m147311j(), c36206f);
    }

    @NotNull
    /* renamed from: b */
    public String m147314b() {
        String str = this.f135297a;
        if (str == null) {
            m147312a(4);
        }
        return str;
    }

    @NotNull
    /* renamed from: c */
    public C36204d m147315c(@NotNull C36206f c36206f) {
        String strM147338b;
        if (c36206f == null) {
            m147312a(9);
        }
        if (m147317e()) {
            strM147338b = c36206f.m147338b();
        } else {
            strM147338b = this.f135297a + C3734b.f7400h + c36206f.m147338b();
        }
        return new C36204d(strM147338b, this, c36206f);
    }

    /* renamed from: d */
    public final void m147316d() {
        int iLastIndexOf = this.f135297a.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f135300d = C36206f.m147334e(this.f135297a.substring(iLastIndexOf + 1));
            this.f135299c = new C36204d(this.f135297a.substring(0, iLastIndexOf));
        } else {
            this.f135300d = C36206f.m147334e(this.f135297a);
            this.f135299c = C36203c.f135291c.m147311j();
        }
    }

    /* renamed from: e */
    public boolean m147317e() {
        return this.f135297a.isEmpty();
    }

    /* renamed from: f */
    public boolean m147318f() {
        return this.f135298b != null || m147314b().indexOf(60) < 0;
    }

    @NotNull
    /* renamed from: g */
    public C36204d m147319g() {
        C36204d c36204d = this.f135299c;
        if (c36204d != null) {
            if (c36204d == null) {
                m147312a(7);
            }
            return c36204d;
        }
        if (m147317e()) {
            throw new IllegalStateException("root");
        }
        m147316d();
        C36204d c36204d2 = this.f135299c;
        if (c36204d2 == null) {
            m147312a(8);
        }
        return c36204d2;
    }

    public int hashCode() {
        return this.f135297a.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public C36206f m147321i() {
        C36206f c36206f = this.f135300d;
        if (c36206f != null) {
            if (c36206f == null) {
                m147312a(10);
            }
            return c36206f;
        }
        if (m147317e()) {
            throw new IllegalStateException("root");
        }
        m147316d();
        C36206f c36206f2 = this.f135300d;
        if (c36206f2 == null) {
            m147312a(11);
        }
        return c36206f2;
    }

    /* renamed from: k */
    public boolean m147323k(@NotNull C36206f c36206f) {
        if (c36206f == null) {
            m147312a(15);
        }
        if (m147317e()) {
            return false;
        }
        int iIndexOf = this.f135297a.indexOf(46);
        String strM147338b = c36206f.m147338b();
        String str = this.f135297a;
        if (iIndexOf == -1) {
            iIndexOf = Math.max(str.length(), strM147338b.length());
        }
        return str.regionMatches(0, strM147338b, 0, iIndexOf);
    }

    @NotNull
    /* renamed from: l */
    public C36203c m147324l() {
        C36203c c36203c = this.f135298b;
        if (c36203c != null) {
            if (c36203c == null) {
                m147312a(5);
            }
            return c36203c;
        }
        C36203c c36203c2 = new C36203c(this);
        this.f135298b = c36203c2;
        return c36203c2;
    }

    /* renamed from: a */
    public static /* synthetic */ void m147312a(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                i12 = 2;
                break;
            case 9:
            case 15:
            case 16:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        if (i11 != 1) {
            switch (i11) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 17:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i11) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 17:
                objArr[1] = "toString";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                break;
            case 9:
                objArr[2] = MapBundleKey.OfflineMapKey.OFFLINE_CHILD;
                break;
            case 15:
                objArr[2] = "startsWith";
                break;
            case 16:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    /* renamed from: h */
    public List<C36206f> m147320h() {
        List<C36206f> listM142328xi;
        if (m147317e()) {
            listM142328xi = Collections.EMPTY_LIST;
        } else {
            listM142328xi = C35340a0.m142328xi(f135295f.split(this.f135297a), f135296g);
        }
        if (listM142328xi == null) {
            m147312a(14);
        }
        return listM142328xi;
    }

    @NotNull
    /* renamed from: j */
    public C36206f m147322j() {
        if (m147317e()) {
            C36206f c36206f = f135294e;
            if (c36206f == null) {
                m147312a(12);
            }
            return c36206f;
        }
        C36206f c36206fM147321i = m147321i();
        if (c36206fM147321i == null) {
            m147312a(13);
        }
        return c36206fM147321i;
    }

    @NotNull
    public String toString() {
        String strM147338b;
        if (m147317e()) {
            strM147338b = f135294e.m147338b();
        } else {
            strM147338b = this.f135297a;
        }
        if (strM147338b == null) {
            m147312a(17);
        }
        return strM147338b;
    }

    public C36204d(@NotNull String str) {
        if (str == null) {
            m147312a(2);
        }
        this.f135297a = str;
    }

    public C36204d(@NotNull String str, C36204d c36204d, C36206f c36206f) {
        if (str == null) {
            m147312a(3);
        }
        this.f135297a = str;
        this.f135299c = c36204d;
        this.f135300d = c36206f;
    }
}
