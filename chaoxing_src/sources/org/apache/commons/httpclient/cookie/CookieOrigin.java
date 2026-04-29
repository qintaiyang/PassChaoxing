package org.apache.commons.httpclient.cookie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CookieOrigin {
    private final String host;
    private final String path;
    private final int port;
    private final boolean secure;

    public String getHost() {
        return this.host;
    }

    public String getPath() {
        return this.path;
    }

    public int getPort() {
        return this.port;
    }

    public boolean isSecure() {
        return this.secure;
    }

    public CookieOrigin(String str, int i11, String str2, boolean z11) {
        if (str != null) {
            if (!str.trim().equals("")) {
                if (i11 >= 0) {
                    if (str2 != null) {
                        this.host = str;
                        this.port = i11;
                        this.path = str2;
                        this.secure = z11;
                        return;
                    }
                    throw new IllegalArgumentException("Path of origin may not be null.");
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid port: ");
                stringBuffer.append(i11);
                throw new IllegalArgumentException(stringBuffer.toString());
            }
            throw new IllegalArgumentException("Host of origin may not be blank");
        }
        throw new IllegalArgumentException("Host of origin may not be null");
    }
}
