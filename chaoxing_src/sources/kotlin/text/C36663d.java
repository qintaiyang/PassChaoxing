package kotlin.text;

import j50.InterfaceC35063f;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Char.kt\nkotlin/text/CharsKt__CharKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,339:1\n1#2:340\n*E\n"})
/* renamed from: kotlin.text.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36663d extends C36661c {
    @InterfaceC35332b1(version = "1.5")
    /* renamed from: E */
    public static final char m149779E(int i11, int i12) {
        if (2 > i12 || i12 >= 37) {
            throw new IllegalArgumentException("Invalid radix: " + i12 + ". Valid radix values are in range 2..36");
        }
        if (i11 >= 0 && i11 < i12) {
            return (char) (i11 < 10 ? i11 + 48 : ((char) (i11 + 65)) - '\n');
        }
        throw new IllegalArgumentException("Digit " + i11 + " does not represent a valid digit in radix " + i12);
    }

    /* renamed from: J */
    public static final boolean m149784J(char c11, char c12, boolean z11) {
        if (c11 == c12) {
            return true;
        }
        if (!z11) {
            return false;
        }
        char upperCase = Character.toUpperCase(c11);
        char upperCase2 = Character.toUpperCase(c12);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: D */
    public static final char m149778D(int i11) {
        if (i11 >= 0 && i11 < 10) {
            return (char) (i11 + 48);
        }
        throw new IllegalArgumentException("Int " + i11 + " is not a decimal digit");
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: F */
    public static final int m149780F(char c11) {
        int iM149712b = C36661c.m149712b(c11, 10);
        if (iM149712b >= 0) {
            return iM149712b;
        }
        throw new IllegalArgumentException("Char " + c11 + " is not a decimal digit");
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: H */
    public static final Integer m149782H(char c11) {
        Integer numValueOf = Integer.valueOf(C36661c.m149712b(c11, 10));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    /* renamed from: K */
    public static /* synthetic */ boolean m149785K(char c11, char c12, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m149784J(c11, c12, z11);
    }

    @InterfaceC35063f
    /* renamed from: M */
    public static final String m149787M(char c11, String other) {
        C35645f0.m144276p(other, "other");
        return c11 + other;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: G */
    public static final int m149781G(char c11, int i11) {
        Integer numM149783I = m149783I(c11, i11);
        if (numM149783I != null) {
            return numM149783I.intValue();
        }
        throw new IllegalArgumentException("Char " + c11 + " is not a digit in the given radix=" + i11);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: I */
    public static final Integer m149783I(char c11, int i11) {
        C36661c.m149711a(i11);
        Integer numValueOf = Integer.valueOf(C36661c.m149712b(c11, i11));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    /* renamed from: L */
    public static final boolean m149786L(char c11) {
        if (55296 > c11 || c11 >= 57344) {
            return false;
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: N */
    public static final String m149788N(char c11) {
        return C36706y0.m150544a(c11);
    }
}
