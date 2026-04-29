package com.yanzhenjie.zbar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Image {
    private Object data;
    private long peer;

    public Image() {
        this.peer = create();
    }

    private native long convert(long j11, String str);

    private native long create();

    private native void destroy(long j11);

    private native long getSymbols(long j11);

    private static native void init();

    public Image convert(String str) {
        long jConvert = convert(this.peer, str);
        if (jConvert == 0) {
            return null;
        }
        return new Image(jConvert);
    }

    public synchronized void destroy() {
        long j11 = this.peer;
        if (j11 != 0) {
            destroy(j11);
            this.peer = 0L;
        }
    }

    public native int[] getCrop();

    public native byte[] getData();

    public native String getFormat();

    public native int getHeight();

    public native int getSequence();

    public native int[] getSize();

    public SymbolSet getSymbols() {
        return new SymbolSet(getSymbols(this.peer));
    }

    public native int getWidth();

    public native void setCrop(int i11, int i12, int i13, int i14);

    public native void setCrop(int[] iArr);

    public native void setData(byte[] bArr);

    public native void setData(int[] iArr);

    public native void setFormat(String str);

    public native void setSequence(int i11);

    public native void setSize(int i11, int i12);

    public native void setSize(int[] iArr);

    static {
        System.loadLibrary("zbar");
        init();
    }

    public Image(int i11, int i12) {
        this();
        setSize(i11, i12);
    }

    public void finalize() {
        destroy();
    }

    public Image(int i11, int i12, String str) {
        this();
        setSize(i11, i12);
        setFormat(str);
    }

    public Image(String str) {
        this();
        setFormat(str);
    }

    public Image(long j11) {
        this.peer = j11;
    }
}
