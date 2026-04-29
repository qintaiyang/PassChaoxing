package kotlinx.coroutines;

import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37111o1 {

    /* renamed from: b */
    public static final int f137299b = 0;

    /* renamed from: c */
    public static final int f137300c = 1;

    /* renamed from: d */
    public static final int f137301d = 2;

    /* renamed from: e */
    public static final long f137302e = 1000000;

    /* renamed from: f */
    public static final long f137303f = 9223372036854L;

    /* renamed from: g */
    public static final long f137304g = 4611686018427387903L;

    /* renamed from: a */
    @NotNull
    public static final C37063p0 f137298a = new C37063p0("REMOVED_TASK");

    /* renamed from: h */
    @NotNull
    public static final C37063p0 f137305h = new C37063p0("CLOSED_EMPTY");

    /* renamed from: d */
    public static final long m152706d(long j11) {
        if (j11 <= 0) {
            return 0L;
        }
        if (j11 >= f137303f) {
            return Long.MAX_VALUE;
        }
        return j11 * 1000000;
    }

    /* renamed from: c */
    public static final long m152705c(long j11) {
        return j11 / 1000000;
    }
}
