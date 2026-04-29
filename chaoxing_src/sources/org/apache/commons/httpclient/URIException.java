package org.apache.commons.httpclient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class URIException extends HttpException {
    public static final int ESCAPING = 3;
    public static final int PARSING = 1;
    public static final int PUNYCODE = 4;
    public static final int UNKNOWN = 0;
    public static final int UNSUPPORTED_ENCODING = 2;
    protected String reason;
    protected int reasonCode;

    public URIException() {
    }

    public URIException(int i11) {
        this.reasonCode = i11;
    }

    @Override // org.apache.commons.httpclient.HttpException
    public String getReason() {
        return this.reason;
    }

    @Override // org.apache.commons.httpclient.HttpException
    public int getReasonCode() {
        return this.reasonCode;
    }

    @Override // org.apache.commons.httpclient.HttpException
    public void setReason(String str) {
        this.reason = str;
    }

    @Override // org.apache.commons.httpclient.HttpException
    public void setReasonCode(int i11) {
        this.reasonCode = i11;
    }

    public URIException(int i11, String str) {
        super(str);
        this.reason = str;
        this.reasonCode = i11;
    }

    public URIException(String str) {
        super(str);
        this.reason = str;
        this.reasonCode = 0;
    }
}
