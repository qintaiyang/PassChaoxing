package kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.name.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36206f implements Comparable<C36206f> {

    /* renamed from: a */
    @NotNull
    public final String f135302a;

    /* renamed from: b */
    public final boolean f135303b;

    /* renamed from: a */
    public static /* synthetic */ void m147333a(int i11) {
        String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? 2 : 3];
        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i11 == 1) {
            objArr[1] = "asString";
        } else if (i11 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i11 == 3 || i11 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "special";
                break;
            case 8:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36206f)) {
            return false;
        }
        C36206f c36206f = (C36206f) obj;
        return this.f135303b == c36206f.f135303b && this.f135302a.equals(c36206f.f135302a);
    }

    public C36206f(@NotNull String str, boolean z11) {
        if (str == null) {
            m147333a(0);
        }
        this.f135302a = str;
        this.f135303b = z11;
    }

    @NotNull
    /* renamed from: e */
    public static C36206f m147334e(@NotNull String str) {
        if (str == null) {
            m147333a(8);
        }
        return str.startsWith("<") ? m147337k(str) : m147335h(str);
    }

    @NotNull
    /* renamed from: h */
    public static C36206f m147335h(@NotNull String str) {
        if (str == null) {
            m147333a(5);
        }
        return new C36206f(str, false);
    }

    /* renamed from: j */
    public static boolean m147336j(@NotNull String str) {
        if (str == null) {
            m147333a(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: k */
    public static C36206f m147337k(@NotNull String str) {
        if (str == null) {
            m147333a(7);
        }
        if (str.startsWith("<")) {
            return new C36206f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    @NotNull
    /* renamed from: b */
    public String m147338b() {
        String str = this.f135302a;
        if (str == null) {
            m147333a(1);
        }
        return str;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(C36206f c36206f) {
        return this.f135302a.compareTo(c36206f.f135302a);
    }

    @NotNull
    /* renamed from: d */
    public String m147340d() {
        if (this.f135303b) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strM147338b = m147338b();
        if (strM147338b == null) {
            m147333a(2);
        }
        return strM147338b;
    }

    public int hashCode() {
        return (this.f135302a.hashCode() * 31) + (this.f135303b ? 1 : 0);
    }

    /* renamed from: i */
    public boolean m147341i() {
        return this.f135303b;
    }

    public String toString() {
        return this.f135302a;
    }
}
