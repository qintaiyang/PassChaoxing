package kotlinx.coroutines.internal;

import kotlin.text.C36668f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class C37073u0 {
    /* renamed from: a */
    public static final int m152578a(@NotNull String str, int i11, int i12, int i13) {
        return (int) C37069s0.m152567c(str, i11, i12, i13);
    }

    /* renamed from: e */
    public static /* synthetic */ int m152582e(String str, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            i12 = 1;
        }
        if ((i14 & 8) != 0) {
            i13 = Integer.MAX_VALUE;
        }
        return C37069s0.m152566b(str, i11, i12, i13);
    }

    /* renamed from: f */
    public static /* synthetic */ long m152583f(String str, long j11, long j12, long j13, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j12 = 1;
        }
        long j14 = j12;
        if ((i11 & 8) != 0) {
            j13 = Long.MAX_VALUE;
        }
        return C37069s0.m152567c(str, j11, j14, j13);
    }

    /* renamed from: b */
    public static final long m152579b(@NotNull String str, long j11, long j12, long j13) {
        String strM152568d = C37069s0.m152568d(str);
        if (strM152568d == null) {
            return j11;
        }
        Long lM149845r1 = C36668f0.m149845r1(strM152568d);
        if (lM149845r1 != null) {
            long jLongValue = lM149845r1.longValue();
            if (j12 <= jLongValue && jLongValue <= j13) {
                return jLongValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j12 + ".." + j13 + ", but is '" + jLongValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM152568d + '\'').toString());
    }

    @NotNull
    /* renamed from: c */
    public static final String m152580c(@NotNull String str, @NotNull String str2) {
        String strM152568d = C37069s0.m152568d(str);
        if (strM152568d == null) {
            return str2;
        }
        return strM152568d;
    }

    /* renamed from: d */
    public static final boolean m152581d(@NotNull String str, boolean z11) {
        String strM152568d = C37069s0.m152568d(str);
        if (strM152568d != null) {
            return Boolean.parseBoolean(strM152568d);
        }
        return z11;
    }
}
