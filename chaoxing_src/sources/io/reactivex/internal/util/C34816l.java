package io.reactivex.internal.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34816l {
    /* renamed from: b */
    public static int m138488b(int i11) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i11 - 1));
    }

    /* renamed from: a */
    public static boolean m138487a(int i11) {
        return (i11 & (i11 + (-1))) == 0;
    }

    public C34816l() {
        throw new IllegalStateException("No instances!");
    }
}
