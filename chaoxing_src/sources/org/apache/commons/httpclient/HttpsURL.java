package org.apache.commons.httpclient;

import anet.channel.util.HttpConstant;
import org.apache.commons.httpclient.util.URIUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpsURL extends HttpURL {
    public static final int DEFAULT_PORT = 443;
    public static final char[] DEFAULT_SCHEME;
    public static final int _default_port = 443;
    public static final char[] _default_scheme;
    static final long serialVersionUID = 887844277028676648L;

    static {
        char[] cArr = {'h', 't', 't', 'p', 's'};
        DEFAULT_SCHEME = cArr;
        _default_scheme = cArr;
    }

    public HttpsURL() {
    }

    public HttpsURL(char[] cArr, String str) throws URIException, NullPointerException {
        this.protocolCharset = str;
        parseUriReference(new String(cArr), true);
        checkValid();
    }

    @Override // org.apache.commons.httpclient.HttpURL
    public void checkValid() throws URIException {
        if (!equals(this._scheme, DEFAULT_SCHEME) && this._scheme != null) {
            throw new URIException(1, "wrong class use");
        }
    }

    @Override // org.apache.commons.httpclient.HttpURL, org.apache.commons.httpclient.URI
    public int getPort() {
        int i11 = this._port;
        if (i11 == -1) {
            return 443;
        }
        return i11;
    }

    @Override // org.apache.commons.httpclient.HttpURL, org.apache.commons.httpclient.URI
    public char[] getRawScheme() {
        if (this._scheme == null) {
            return null;
        }
        return DEFAULT_SCHEME;
    }

    @Override // org.apache.commons.httpclient.HttpURL, org.apache.commons.httpclient.URI
    public String getScheme() {
        if (this._scheme == null) {
            return null;
        }
        return new String(DEFAULT_SCHEME);
    }

    public HttpsURL(char[] cArr) throws URIException, NullPointerException {
        parseUriReference(new String(cArr), true);
        checkValid();
    }

    public HttpsURL(String str, String str2) throws URIException {
        this.protocolCharset = str2;
        parseUriReference(str, false);
        checkValid();
    }

    public HttpsURL(String str) throws URIException {
        parseUriReference(str, false);
        checkValid();
    }

    public HttpsURL(String str, int i11, String str2) throws URIException {
        this((String) null, str, i11, str2, (String) null, (String) null);
    }

    public HttpsURL(String str, int i11, String str2, String str3) throws URIException {
        this((String) null, str, i11, str2, str3, (String) null);
    }

    public HttpsURL(String str, String str2, String str3) throws URIException {
        this(str, str2, str3, -1, null, null, null);
    }

    public HttpsURL(String str, String str2, String str3, int i11) throws URIException {
        this(str, str2, str3, i11, null, null, null);
    }

    public HttpsURL(String str, String str2, String str3, int i11, String str4) throws URIException {
        this(str, str2, str3, i11, str4, null, null);
    }

    public HttpsURL(String str, String str2, String str3, int i11, String str4, String str5) throws URIException {
        this(str, str2, str3, i11, str4, str5, null);
    }

    public HttpsURL(String str, String str2, String str3, String str4) throws URIException {
        this((String) null, str, -1, str2, str3, str4);
    }

    public HttpsURL(String str, String str2, String str3, String str4, String str5) throws URIException {
        this(str, str2, -1, str3, str4, str5);
    }

    public HttpsURL(String str, String str2, int i11, String str3) throws URIException {
        this(str, str2, i11, str3, (String) null, (String) null);
    }

    public HttpsURL(String str, String str2, int i11, String str3, String str4) throws URIException {
        this(str, str2, i11, str3, str4, (String) null);
    }

    public HttpsURL(String str, String str2, int i11, String str3, String str4, String str5) throws URIException {
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null || str2 != null || i11 != -1) {
            this._scheme = DEFAULT_SCHEME;
            stringBuffer.append(_default_scheme);
            stringBuffer.append(HttpConstant.SCHEME_SPLIT);
            if (str != null) {
                stringBuffer.append(str);
                stringBuffer.append('@');
            }
            if (str2 != null) {
                stringBuffer.append(URIUtil.encode(str2, URI.allowed_host));
                if (i11 != -1 || i11 != 443) {
                    stringBuffer.append(':');
                    stringBuffer.append(i11);
                }
            }
        }
        if (str3 != null) {
            if (URI.scheme != null && !str3.startsWith("/")) {
                throw new URIException(1, "abs_path requested");
            }
            stringBuffer.append(URIUtil.encode(str3, URI.allowed_abs_path));
        }
        if (str4 != null) {
            stringBuffer.append('?');
            stringBuffer.append(URIUtil.encode(str4, URI.allowed_query));
        }
        if (str5 != null) {
            stringBuffer.append('#');
            stringBuffer.append(URIUtil.encode(str5, URI.allowed_fragment));
        }
        parseUriReference(stringBuffer.toString(), true);
        checkValid();
    }

    public HttpsURL(String str, String str2, String str3, int i11, String str4, String str5, String str6) throws URIException {
        this(HttpURL.toUserinfo(str, str2), str3, i11, str4, str5, str6);
    }

    public HttpsURL(HttpsURL httpsURL, String str) throws URIException {
        this(httpsURL, new HttpsURL(str));
    }

    public HttpsURL(HttpsURL httpsURL, HttpsURL httpsURL2) throws URIException {
        super(httpsURL, httpsURL2);
        checkValid();
    }
}
