package org.apache.commons.httpclient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class InvalidRedirectLocationException extends RedirectException {
    private final String location;

    public InvalidRedirectLocationException(String str, String str2) {
        super(str);
        this.location = str2;
    }

    public String getLocation() {
        return this.location;
    }

    public InvalidRedirectLocationException(String str, String str2, Throwable th2) {
        super(str, th2);
        this.location = str2;
    }
}
