package com.yanzhenjie.zbar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageScanner {
    private long peer = create();

    private native long create();

    private native void destroy(long j11);

    private native long getResults(long j11);

    private static native void init();

    public synchronized void destroy() {
        long j11 = this.peer;
        if (j11 != 0) {
            destroy(j11);
            this.peer = 0L;
        }
    }

    public native void enableCache(boolean z11);

    public SymbolSet getResults() {
        return new SymbolSet(getResults(this.peer));
    }

    public native void parseConfig(String str);

    public native int scanImage(Image image);

    public native void setConfig(int i11, int i12, int i13) throws IllegalArgumentException;

    static {
        System.loadLibrary("zbar");
        init();
    }

    public void finalize() {
        destroy();
    }
}
