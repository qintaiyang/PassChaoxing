package org.android.spdy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SpdyErrorException extends RuntimeException {
    private static final long serialVersionUID = 4422888579699220045L;
    private int error;

    public SpdyErrorException(int i11) {
        this.error = i11;
    }

    public int SpdyErrorGetCode() {
        return this.error;
    }

    public SpdyErrorException(String str, int i11) {
        super(str);
        this.error = i11;
    }

    public SpdyErrorException(String str, Throwable th2, int i11) {
        super(str, th2);
        this.error = i11;
    }

    public SpdyErrorException(Throwable th2, int i11) {
        super(th2);
        this.error = i11;
    }
}
