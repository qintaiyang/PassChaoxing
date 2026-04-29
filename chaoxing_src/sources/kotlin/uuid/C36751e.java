package kotlin.uuid;

import com.alibaba.fastjson2.InterfaceC3877j;
import junit.framework.C35212b;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36673i;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nUuid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uuid.kt\nkotlin/uuid/UuidKt__UuidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,648:1\n1#2:649\n*E\n"})
/* renamed from: kotlin.uuid.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36751e extends C36750d {
    /* renamed from: q */
    public static final void m150888q(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        if (str.charAt(i11) == '-') {
            return;
        }
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index " + i11 + ", but was '" + str.charAt(i11) + '\'').toString());
    }

    @InterfaceC36747a
    /* renamed from: r */
    public static final void m150889r(long j11, @NotNull byte[] dst, int i11, int i12, int i13) {
        C35645f0.m144276p(dst, "dst");
        int i14 = 7 - i12;
        int i15 = 8 - i13;
        if (i15 > i14) {
            return;
        }
        while (true) {
            int i16 = C36673i.m149999m()[(int) ((j11 >> (i14 << 3)) & 255)];
            int i17 = i11 + 1;
            dst[i11] = (byte) (i16 >> 8);
            i11 += 2;
            dst[i17] = (byte) i16;
            if (i14 == i15) {
                return;
            } else {
                i14--;
            }
        }
    }

    /* renamed from: s */
    public static final long m150890s(@NotNull byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        return (bArr[i11 + 7] & 255) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
    }

    /* renamed from: t */
    public static final void m150891t(@NotNull byte[] bArr, int i11, long j11) {
        C35645f0.m144276p(bArr, "<this>");
        int i12 = 7;
        while (-1 < i12) {
            bArr[i11] = (byte) (j11 >> (i12 << 3));
            i12--;
            i11++;
        }
    }

    /* renamed from: v */
    public static final String m150893v(byte[] bArr, int i11) {
        return C35340a0.m142071ph(bArr, null, "[", "]", i11, null, null, 49, null);
    }

    @InterfaceC36747a
    @NotNull
    /* renamed from: w */
    public static final Uuid m150894w(@NotNull byte[] randomBytes) {
        C35645f0.m144276p(randomBytes, "randomBytes");
        byte b11 = (byte) (randomBytes[6] & 15);
        randomBytes[6] = b11;
        randomBytes[6] = (byte) (b11 | InterfaceC3877j.a.f7832g0);
        byte b12 = (byte) (randomBytes[8] & 63);
        randomBytes[8] = b12;
        randomBytes[8] = (byte) (b12 | 128);
        return Uuid.Companion.m150861a(randomBytes);
    }

    @InterfaceC36747a
    @NotNull
    /* renamed from: x */
    public static final Uuid m150895x(@NotNull String hexString) {
        C35645f0.m144276p(hexString, "hexString");
        return Uuid.Companion.m150862b(C36673i.m149955G(hexString, 0, 16, null, 4, null), C36673i.m149955G(hexString, 16, 32, null, 4, null));
    }

    @InterfaceC36747a
    @NotNull
    /* renamed from: y */
    public static final Uuid m150896y(@NotNull String hexDashString) {
        C35645f0.m144276p(hexDashString, "hexDashString");
        long jM149955G = C36673i.m149955G(hexDashString, 0, 8, null, 4, null);
        m150888q(hexDashString, 8);
        long jM149955G2 = C36673i.m149955G(hexDashString, 9, 13, null, 4, null);
        m150888q(hexDashString, 13);
        long jM149955G3 = C36673i.m149955G(hexDashString, 14, 18, null, 4, null);
        m150888q(hexDashString, 18);
        long jM149955G4 = C36673i.m149955G(hexDashString, 19, 23, null, 4, null);
        m150888q(hexDashString, 23);
        return Uuid.Companion.m150862b((jM149955G2 << 16) | (jM149955G << 32) | jM149955G3, (jM149955G4 << 48) | C36673i.m149955G(hexDashString, 24, 36, null, 4, null));
    }

    /* renamed from: u */
    public static final String m150892u(String str, int i11) {
        if (str.length() <= i11) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        C35645f0.m144274n(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(0, i11);
        C35645f0.m144275o(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append(C35212b.f133044f);
        return sb2.toString();
    }
}
