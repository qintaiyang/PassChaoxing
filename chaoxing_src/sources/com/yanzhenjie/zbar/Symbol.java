package com.yanzhenjie.zbar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Symbol {
    public static final int CODABAR = 38;
    public static final int CODE128 = 128;
    public static final int CODE39 = 39;
    public static final int CODE93 = 93;
    public static final int DATABAR = 34;
    public static final int DATABAR_EXP = 35;
    public static final int EAN13 = 13;
    public static final int EAN8 = 8;
    public static final int I25 = 25;
    public static final int ISBN10 = 10;
    public static final int ISBN13 = 14;
    public static final int NONE = 0;
    public static final int PARTIAL = 1;
    public static final int PDF417 = 57;
    public static final int QRCODE = 64;
    public static final int UPCA = 12;
    public static final int UPCE = 9;
    private long peer;
    private int type;

    private native void destroy(long j11);

    private native long getComponents(long j11);

    private native int getLocationSize(long j11);

    private native int getLocationX(long j11, int i11);

    private native int getLocationY(long j11, int i11);

    private native int getType(long j11);

    private static native void init();

    public synchronized void destroy() {
        long j11 = this.peer;
        if (j11 != 0) {
            destroy(j11);
            this.peer = 0L;
        }
    }

    public SymbolSet getComponents() {
        return new SymbolSet(getComponents(this.peer));
    }

    public native int getConfigMask();

    public native int getCount();

    public native String getData();

    public native byte[] getDataBytes();

    public native int getModifierMask();

    public native int getOrientation();

    public native int getQuality();

    public int getType() {
        if (this.type == 0) {
            this.type = getType(this.peer);
        }
        return this.type;
    }

    public native long next();

    public int[] getBounds() {
        int locationSize = getLocationSize(this.peer);
        if (locationSize <= 0) {
            return null;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MIN_VALUE;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < locationSize; i15++) {
            int locationX = getLocationX(this.peer, i15);
            if (i13 > locationX) {
                i13 = locationX;
            }
            if (i11 < locationX) {
                i11 = locationX;
            }
            int locationY = getLocationY(this.peer, i15);
            if (i14 > locationY) {
                i14 = locationY;
            }
            if (i12 < locationY) {
                i12 = locationY;
            }
        }
        return new int[]{i13, i14, i11 - i13, i12 - i14};
    }

    public int[] getLocationPoint(int i11) {
        return new int[]{getLocationX(this.peer, i11), getLocationY(this.peer, i11)};
    }

    static {
        System.loadLibrary("zbar");
        init();
    }

    public Symbol(long j11) {
        this.peer = j11;
    }

    public void finalize() {
        destroy();
    }
}
