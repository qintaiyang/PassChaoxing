package org.apache.commons.httpclient.auth;

import io.noties.markwon.ext.latex.C34207e;
import org.apache.commons.httpclient.util.LangUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class AuthScope {
    public static final AuthScope ANY = new AuthScope(null, -1, null, null);
    public static final String ANY_HOST = null;
    public static final int ANY_PORT = -1;
    public static final String ANY_REALM = null;
    public static final String ANY_SCHEME = null;
    private String host;
    private int port;
    private String realm;
    private String scheme;

    public AuthScope(String str, int i11, String str2, String str3) {
        this.scheme = null;
        this.realm = null;
        this.host = null;
        this.port = -1;
        this.host = str == null ? ANY_HOST : str.toLowerCase();
        this.port = i11 < 0 ? -1 : i11;
        this.realm = str2 == null ? ANY_REALM : str2;
        this.scheme = str3 == null ? ANY_SCHEME : str3.toUpperCase();
    }

    private static boolean paramsEqual(int i11, int i12) {
        return i11 == i12;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AuthScope)) {
            return super.equals(obj);
        }
        AuthScope authScope = (AuthScope) obj;
        return paramsEqual(this.host, authScope.host) && paramsEqual(this.port, authScope.port) && paramsEqual(this.realm, authScope.realm) && paramsEqual(this.scheme, authScope.scheme);
    }

    private static boolean paramsEqual(String str, String str2) {
        return str == null ? str == str2 : str.equals(str2);
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    public String getRealm() {
        return this.realm;
    }

    public String getScheme() {
        return this.scheme;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(17, this.host), this.port), this.realm), this.scheme);
    }

    public int match(AuthScope authScope) {
        int i11;
        if (paramsEqual(this.scheme, authScope.scheme)) {
            i11 = 1;
        } else {
            String str = this.scheme;
            String str2 = ANY_SCHEME;
            if (str != str2 && authScope.scheme != str2) {
                return -1;
            }
            i11 = 0;
        }
        if (paramsEqual(this.realm, authScope.realm)) {
            i11 += 2;
        } else {
            String str3 = this.realm;
            String str4 = ANY_REALM;
            if (str3 != str4 && authScope.realm != str4) {
                return -1;
            }
        }
        if (paramsEqual(this.port, authScope.port)) {
            i11 += 4;
        } else if (this.port != -1 && authScope.port != -1) {
            return -1;
        }
        if (paramsEqual(this.host, authScope.host)) {
            return i11 + 8;
        }
        String str5 = this.host;
        String str6 = ANY_HOST;
        if (str5 == str6 || authScope.host == str6) {
            return i11;
        }
        return -1;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = this.scheme;
        if (str != null) {
            stringBuffer.append(str.toUpperCase());
            stringBuffer.append(C34207e.f129636e);
        }
        if (this.realm != null) {
            stringBuffer.append('\'');
            stringBuffer.append(this.realm);
            stringBuffer.append('\'');
        } else {
            stringBuffer.append("<any realm>");
        }
        if (this.host != null) {
            stringBuffer.append('@');
            stringBuffer.append(this.host);
            if (this.port >= 0) {
                stringBuffer.append(':');
                stringBuffer.append(this.port);
            }
        }
        return stringBuffer.toString();
    }

    public AuthScope(String str, int i11, String str2) {
        this(str, i11, str2, ANY_SCHEME);
    }

    public AuthScope(String str, int i11) {
        this(str, i11, ANY_REALM, ANY_SCHEME);
    }

    public AuthScope(AuthScope authScope) {
        this.scheme = null;
        this.realm = null;
        this.host = null;
        this.port = -1;
        if (authScope != null) {
            this.host = authScope.getHost();
            this.port = authScope.getPort();
            this.realm = authScope.getRealm();
            this.scheme = authScope.getScheme();
            return;
        }
        throw new IllegalArgumentException("Scope may not be null");
    }
}
