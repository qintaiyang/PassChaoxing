package kotlin.reflect.jvm.internal.impl.name;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.android.arouter.utils.C3734b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.name.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36202b {

    /* renamed from: d */
    public static final /* synthetic */ boolean f135287d = false;

    /* renamed from: a */
    public final C36203c f135288a;

    /* renamed from: b */
    public final C36203c f135289b;

    /* renamed from: c */
    public final boolean f135290c;

    public C36202b(@NotNull C36203c c36203c, @NotNull C36203c c36203c2, boolean z11) {
        if (c36203c == null) {
            m147288a(1);
        }
        if (c36203c2 == null) {
            m147288a(2);
        }
        this.f135288a = c36203c;
        this.f135289b = c36203c2;
        this.f135290c = z11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C36202b.class == obj.getClass()) {
            C36202b c36202b = (C36202b) obj;
            if (this.f135288a.equals(c36202b.f135288a) && this.f135289b.equals(c36202b.f135289b) && this.f135290c == c36202b.f135290c) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m147288a(int i11) {
        String str;
        int i12;
        if (i11 != 5 && i11 != 6 && i11 != 7 && i11 != 9) {
            switch (i11) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 5 && i11 != 6 && i11 != 7 && i11 != 9) {
            switch (i11) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    i12 = 3;
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 3:
                objArr[0] = "packageFqName";
                break;
            case 2:
                objArr[0] = "relativeClassName";
                break;
            case 4:
                objArr[0] = "topLevelName";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 10:
                objArr[0] = "segment";
                break;
            case 11:
            case 12:
                objArr[0] = TypedValues.Custom.S_STRING;
                break;
            default:
                objArr[0] = "topLevelFqName";
                break;
        }
        if (i11 == 5) {
            objArr[1] = "getPackageFqName";
        } else if (i11 == 6) {
            objArr[1] = "getRelativeClassName";
        } else if (i11 == 7) {
            objArr[1] = "getShortClassName";
        } else if (i11 != 9) {
            switch (i11) {
                case 13:
                case 14:
                    objArr[1] = "asString";
                    break;
                case 15:
                case 16:
                    objArr[1] = "asFqNameString";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                    break;
            }
        } else {
            objArr[1] = "asSingleFqName";
        }
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[2] = "<init>";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                break;
            case 8:
                objArr[2] = "createNestedClassId";
                break;
            case 10:
                objArr[2] = "startsWith";
                break;
            case 11:
            case 12:
                objArr[2] = "fromString";
                break;
            default:
                objArr[2] = "topLevel";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 5 && i11 != 6 && i11 != 7 && i11 != 9) {
            switch (i11) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    /* renamed from: e */
    public static C36202b m147289e(@NotNull String str) {
        if (str == null) {
            m147288a(11);
        }
        return m147290f(str, false);
    }

    @NotNull
    /* renamed from: f */
    public static C36202b m147290f(@NotNull String str, boolean z11) {
        String str2;
        if (str == null) {
            m147288a(12);
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            str2 = "";
        } else {
            String strReplace = str.substring(0, iLastIndexOf).replace('/', '.');
            str = str.substring(iLastIndexOf + 1);
            str2 = strReplace;
        }
        return new C36202b(new C36203c(str2), new C36203c(str), z11);
    }

    @NotNull
    /* renamed from: m */
    public static C36202b m147291m(@NotNull C36203c c36203c) {
        if (c36203c == null) {
            m147288a(0);
        }
        return new C36202b(c36203c.m147306e(), c36203c.m147308g());
    }

    @NotNull
    /* renamed from: b */
    public C36203c m147292b() {
        if (this.f135288a.m147305d()) {
            C36203c c36203c = this.f135289b;
            if (c36203c == null) {
                m147288a(9);
            }
            return c36203c;
        }
        return new C36203c(this.f135288a.m147303b() + C3734b.f7400h + this.f135289b.m147303b());
    }

    @NotNull
    /* renamed from: c */
    public String m147293c() {
        if (this.f135288a.m147305d()) {
            String strM147303b = this.f135289b.m147303b();
            if (strM147303b == null) {
                m147288a(13);
            }
            return strM147303b;
        }
        String str = this.f135288a.m147303b().replace('.', '/') + "/" + this.f135289b.m147303b();
        if (str == null) {
            m147288a(14);
        }
        return str;
    }

    @NotNull
    /* renamed from: d */
    public C36202b m147294d(@NotNull C36206f c36206f) {
        if (c36206f == null) {
            m147288a(8);
        }
        return new C36202b(m147296h(), this.f135289b.m147304c(c36206f), this.f135290c);
    }

    @Nullable
    /* renamed from: g */
    public C36202b m147295g() {
        C36203c c36203cM147306e = this.f135289b.m147306e();
        if (c36203cM147306e.m147305d()) {
            return null;
        }
        return new C36202b(m147296h(), c36203cM147306e, this.f135290c);
    }

    @NotNull
    /* renamed from: h */
    public C36203c m147296h() {
        C36203c c36203c = this.f135288a;
        if (c36203c == null) {
            m147288a(5);
        }
        return c36203c;
    }

    public int hashCode() {
        return (((this.f135288a.hashCode() * 31) + this.f135289b.hashCode()) * 31) + Boolean.valueOf(this.f135290c).hashCode();
    }

    @NotNull
    /* renamed from: i */
    public C36203c m147297i() {
        C36203c c36203c = this.f135289b;
        if (c36203c == null) {
            m147288a(6);
        }
        return c36203c;
    }

    @NotNull
    /* renamed from: j */
    public C36206f m147298j() {
        C36206f c36206fM147308g = this.f135289b.m147308g();
        if (c36206fM147308g == null) {
            m147288a(7);
        }
        return c36206fM147308g;
    }

    /* renamed from: k */
    public boolean m147299k() {
        return this.f135290c;
    }

    /* renamed from: l */
    public boolean m147300l() {
        return !this.f135289b.m147306e().m147305d();
    }

    public String toString() {
        if (!this.f135288a.m147305d()) {
            return m147293c();
        }
        return "/" + m147293c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C36202b(@NotNull C36203c c36203c, @NotNull C36206f c36206f) {
        this(c36203c, C36203c.m147302k(c36206f), false);
        if (c36203c == null) {
            m147288a(3);
        }
        if (c36206f == null) {
            m147288a(4);
        }
    }
}
