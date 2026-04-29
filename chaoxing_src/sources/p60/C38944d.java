package p60;

import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p60.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38944d {

    /* renamed from: a */
    public final String f141911a;

    /* renamed from: b */
    public C36203c f141912b;

    public C38944d(@NotNull String str) {
        if (str == null) {
            m158904a(5);
        }
        this.f141911a = str;
    }

    /* renamed from: a */
    public static /* synthetic */ void m158904a(int i11) {
        String str = (i11 == 3 || i11 == 6 || i11 == 7 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 3 || i11 == 6 || i11 == 7 || i11 == 8) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "classId";
                break;
            case 2:
            case 4:
                objArr[0] = "fqName";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 5:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i11 == 3) {
            objArr[1] = "byFqNameWithoutInnerClasses";
        } else if (i11 == 6) {
            objArr[1] = "getFqNameForClassNameWithoutDollars";
        } else if (i11 == 7) {
            objArr[1] = "getPackageFqName";
        } else if (i11 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
        } else {
            objArr[1] = "getInternalName";
        }
        switch (i11) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
            case 4:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                break;
            case 5:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 3 && i11 != 6 && i11 != 7 && i11 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    /* renamed from: b */
    public static C38944d m158905b(@NotNull C36202b c36202b) {
        if (c36202b == null) {
            m158904a(1);
        }
        C36203c c36203cM147296h = c36202b.m147296h();
        String strReplace = c36202b.m147297i().m147303b().replace('.', '$');
        if (c36203cM147296h.m147305d()) {
            return new C38944d(strReplace);
        }
        return new C38944d(c36203cM147296h.m147303b().replace('.', '/') + "/" + strReplace);
    }

    @NotNull
    /* renamed from: c */
    public static C38944d m158906c(@NotNull C36203c c36203c) {
        if (c36203c == null) {
            m158904a(2);
        }
        C38944d c38944d = new C38944d(c36203c.m147303b().replace('.', '/'));
        c38944d.f141912b = c36203c;
        return c38944d;
    }

    @NotNull
    /* renamed from: d */
    public static C38944d m158907d(@NotNull String str) {
        if (str == null) {
            m158904a(0);
        }
        return new C38944d(str);
    }

    @NotNull
    /* renamed from: e */
    public C36203c m158908e() {
        return new C36203c(this.f141911a.replace('/', '.'));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f141911a.equals(((C38944d) obj).f141911a);
    }

    @NotNull
    /* renamed from: f */
    public String m158909f() {
        String str = this.f141911a;
        if (str == null) {
            m158904a(8);
        }
        return str;
    }

    @NotNull
    /* renamed from: g */
    public C36203c m158910g() {
        int iLastIndexOf = this.f141911a.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return new C36203c(this.f141911a.substring(0, iLastIndexOf).replace('/', '.'));
        }
        C36203c c36203c = C36203c.f135291c;
        if (c36203c == null) {
            m158904a(7);
        }
        return c36203c;
    }

    public int hashCode() {
        return this.f141911a.hashCode();
    }

    public String toString() {
        return this.f141911a;
    }
}
