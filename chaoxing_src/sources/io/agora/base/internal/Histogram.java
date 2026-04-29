package io.agora.base.internal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class Histogram {
    private final long handle;

    private static native void nativeAddSample(long j11, int i11);

    private static native long nativeCreateCounts(String str, int i11, int i12, int i13);

    private static native long nativeCreateEnumeration(String str, int i11);

    public static Histogram createCounts(String str, int i11, int i12, int i13) {
        return new Histogram(nativeCreateCounts(str, i11, i12, i13));
    }

    public static Histogram createEnumeration(String str, int i11) {
        return new Histogram(nativeCreateEnumeration(str, i11));
    }

    public void addSample(int i11) {
        nativeAddSample(this.handle, i11);
    }

    private Histogram(long j11) {
        this.handle = j11;
    }
}
