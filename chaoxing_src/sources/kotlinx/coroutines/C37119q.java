package kotlinx.coroutines;

import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37119q {

    /* renamed from: a */
    public static final int f137311a = 0;

    /* renamed from: b */
    public static final int f137312b = 1;

    /* renamed from: c */
    public static final int f137313c = 2;

    /* renamed from: d */
    public static final int f137314d = 29;

    /* renamed from: e */
    public static final int f137315e = 536870911;

    /* renamed from: f */
    public static final int f137316f = 536870911;

    /* renamed from: g */
    @InterfaceC38922g
    @NotNull
    public static final C37063p0 f137317g = new C37063p0("RESUME_TOKEN");

    /* renamed from: a */
    public static final int m152729a(int i11, int i12) {
        return (i11 << 29) + i12;
    }

    /* renamed from: b */
    public static final int m152730b(int i11) {
        return i11 >> 29;
    }

    /* renamed from: c */
    public static final int m152731c(int i11) {
        return i11 & 536870911;
    }
}
