package com.landicorp.liu.comm.api;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FrameParseException extends Exception {
    private static final long serialVersionUID = -1972772397310692462L;
    private int errorType;

    public FrameParseException() {
    }

    public FrameParseException(String str) {
        super(str);
    }

    public int getErrorType() {
        return this.errorType;
    }

    public void setErrorType(int i11) {
        this.errorType = i11;
    }
}
