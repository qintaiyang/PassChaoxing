package io.agora.rtm;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ErrorInfo {
    private int errorCode;
    private String errorDesc;

    public ErrorInfo(int i11) {
        this.errorDesc = "";
        this.errorCode = i11;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorDescription() {
        return this.errorDesc;
    }

    public String toString() {
        return "RTM ERROR " + this.errorCode + " " + this.errorDesc;
    }

    public ErrorInfo(int i11, String str) {
        this.errorCode = i11;
        this.errorDesc = str;
    }
}
