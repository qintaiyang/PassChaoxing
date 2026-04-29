package org.apache.commons.httpclient;

import anet.channel.util.HttpConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.util.BitSet;
import kotlin.text.C36700v0;
import org.apache.commons.httpclient.util.URIUtil;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpURL extends URI {
    public static final int DEFAULT_PORT = 80;
    public static final char[] DEFAULT_SCHEME;
    public static final int _default_port = 80;
    public static final char[] _default_scheme;
    static final long serialVersionUID = -7158031098595039459L;

    static {
        char[] cArr = {'h', 't', 't', 'p'};
        DEFAULT_SCHEME = cArr;
        _default_scheme = cArr;
    }

    public HttpURL() {
    }

    public void setQuery(String str, String str2) throws URIException, NullPointerException {
        StringBuffer stringBuffer = new StringBuffer();
        String protocolCharset = getProtocolCharset();
        BitSet bitSet = URI.allowed_within_query;
        stringBuffer.append(URI.encode(str, bitSet, protocolCharset));
        stringBuffer.append(C32947a.f126952h);
        stringBuffer.append(URI.encode(str2, bitSet, protocolCharset));
        this._query = stringBuffer.toString().toCharArray();
        setURI();
    }

    public HttpURL(char[] cArr, String str) throws URIException, NullPointerException {
        this.protocolCharset = str;
        parseUriReference(new String(cArr), true);
        checkValid();
    }

    public static String toUserinfo(String str, String str2) throws URIException {
        if (str == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(20);
        BitSet bitSet = URI.allowed_within_userinfo;
        stringBuffer.append(URIUtil.encode(str, bitSet));
        if (str2 == null) {
            return stringBuffer.toString();
        }
        stringBuffer.append(':');
        stringBuffer.append(URIUtil.encode(str2, bitSet));
        return stringBuffer.toString();
    }

    public void checkValid() throws URIException {
        if (!equals(this._scheme, DEFAULT_SCHEME) && this._scheme != null) {
            throw new URIException(1, "wrong class use");
        }
    }

    @Override // org.apache.commons.httpclient.URI
    public int getPort() {
        int i11 = this._port;
        if (i11 == -1) {
            return 80;
        }
        return i11;
    }

    @Override // org.apache.commons.httpclient.URI
    public char[] getRawCurrentHierPath() throws URIException {
        char[] cArr = this._path;
        return (cArr == null || cArr.length == 0) ? URI.rootPath : super.getRawCurrentHierPath(cArr);
    }

    public char[] getRawPassword() {
        int iIndexFirstOf = indexFirstOf(this._userinfo, ':');
        if (iIndexFirstOf == -1) {
            return null;
        }
        char[] cArr = this._userinfo;
        int length = (cArr.length - iIndexFirstOf) - 1;
        char[] cArr2 = new char[length];
        System.arraycopy(cArr, iIndexFirstOf + 1, cArr2, 0, length);
        return cArr2;
    }

    @Override // org.apache.commons.httpclient.URI
    public char[] getRawScheme() {
        if (this._scheme == null) {
            return null;
        }
        return DEFAULT_SCHEME;
    }

    public char[] getRawUser() {
        char[] cArr = this._userinfo;
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        int iIndexFirstOf = indexFirstOf(cArr, ':');
        if (iIndexFirstOf == -1) {
            return this._userinfo;
        }
        char[] cArr2 = new char[iIndexFirstOf];
        System.arraycopy(this._userinfo, 0, cArr2, 0, iIndexFirstOf);
        return cArr2;
    }

    @Override // org.apache.commons.httpclient.URI
    public String getScheme() {
        if (this._scheme == null) {
            return null;
        }
        return new String(DEFAULT_SCHEME);
    }

    public void setEscapedPassword(String str) throws URIException {
        setRawPassword(str == null ? null : str.toCharArray());
    }

    public void setPassword(String str) throws URIException {
        setRawPassword(str == null ? null : URI.encode(str, URI.allowed_within_userinfo, getProtocolCharset()));
    }

    public void setRawPassword(char[] cArr) throws URIException {
        String string;
        if (cArr != null && !validate(cArr, URI.within_userinfo)) {
            throw new URIException(3, "escaped password not valid");
        }
        if (getRawUser() == null || getRawUser().length == 0) {
            throw new URIException(1, "username required");
        }
        String str = new String(getRawUser());
        String str2 = cArr == null ? null : new String(cArr);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (str2 == null) {
            string = "";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(Constants.COLON_SEPARATOR);
            stringBuffer2.append(str2);
            string = stringBuffer2.toString();
        }
        stringBuffer.append(string);
        String string2 = stringBuffer.toString();
        String str3 = new String(getRawHost());
        if (this._port != -1) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(str3);
            stringBuffer3.append(Constants.COLON_SEPARATOR);
            stringBuffer3.append(this._port);
            str3 = stringBuffer3.toString();
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(string2);
        stringBuffer4.append("@");
        stringBuffer4.append(str3);
        String string3 = stringBuffer4.toString();
        this._userinfo = string2.toCharArray();
        this._authority = string3.toCharArray();
        setURI();
    }

    public void setRawUser(char[] cArr) throws URIException {
        String string;
        if (cArr == null || cArr.length == 0) {
            throw new URIException(1, "user required");
        }
        if (!validate(cArr, URI.within_userinfo)) {
            throw new URIException(3, "escaped user not valid");
        }
        String str = new String(cArr);
        char[] rawPassword = getRawPassword();
        String str2 = rawPassword == null ? null : new String(rawPassword);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (str2 == null) {
            string = "";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(Constants.COLON_SEPARATOR);
            stringBuffer2.append(str2);
            string = stringBuffer2.toString();
        }
        stringBuffer.append(string);
        String string2 = stringBuffer.toString();
        String str3 = new String(getRawHost());
        if (this._port != -1) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(str3);
            stringBuffer3.append(Constants.COLON_SEPARATOR);
            stringBuffer3.append(this._port);
            str3 = stringBuffer3.toString();
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(string2);
        stringBuffer4.append("@");
        stringBuffer4.append(str3);
        String string3 = stringBuffer4.toString();
        this._userinfo = string2.toCharArray();
        this._authority = string3.toCharArray();
        setURI();
    }

    public void setRawUserinfo(char[] cArr, char[] cArr2) throws URIException {
        String string;
        if (cArr == null || cArr.length == 0) {
            throw new URIException(1, "user required");
        }
        BitSet bitSet = URI.within_userinfo;
        if (!validate(cArr, bitSet) || (cArr2 != null && !validate(cArr2, bitSet))) {
            throw new URIException(3, "escaped userinfo not valid");
        }
        String str = new String(cArr);
        String str2 = cArr2 == null ? null : new String(cArr2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (str2 == null) {
            string = "";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(Constants.COLON_SEPARATOR);
            stringBuffer2.append(str2);
            string = stringBuffer2.toString();
        }
        stringBuffer.append(string);
        String string2 = stringBuffer.toString();
        String str3 = new String(getRawHost());
        if (this._port != -1) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(str3);
            stringBuffer3.append(Constants.COLON_SEPARATOR);
            stringBuffer3.append(this._port);
            str3 = stringBuffer3.toString();
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(string2);
        stringBuffer4.append("@");
        stringBuffer4.append(str3);
        String string3 = stringBuffer4.toString();
        this._userinfo = string2.toCharArray();
        this._authority = string3.toCharArray();
        setURI();
    }

    @Override // org.apache.commons.httpclient.URI
    public void setURI() {
        StringBuffer stringBuffer = new StringBuffer();
        char[] cArr = this._scheme;
        if (cArr != null) {
            stringBuffer.append(cArr);
            stringBuffer.append(':');
        }
        if (this._is_net_path) {
            stringBuffer.append("//");
            char[] cArr2 = this._authority;
            if (cArr2 != null) {
                if (this._userinfo != null) {
                    char[] cArr3 = this._host;
                    if (cArr3 != null) {
                        stringBuffer.append(cArr3);
                        if (this._port != -1) {
                            stringBuffer.append(':');
                            stringBuffer.append(this._port);
                        }
                    }
                } else {
                    stringBuffer.append(cArr2);
                }
            }
        }
        char[] cArr4 = this._opaque;
        if (cArr4 == null || !this._is_opaque_part) {
            char[] cArr5 = this._path;
            if (cArr5 != null && cArr5.length != 0) {
                stringBuffer.append(cArr5);
            }
        } else {
            stringBuffer.append(cArr4);
        }
        if (this._query != null) {
            stringBuffer.append('?');
            stringBuffer.append(this._query);
        }
        this._uri = stringBuffer.toString().toCharArray();
        this.hash = 0;
    }

    public void setUser(String str) throws URIException, NullPointerException {
        setRawUser(URI.encode(str, URI.allowed_within_userinfo, getProtocolCharset()));
    }

    public String getEscapedPassword() {
        char[] rawPassword = getRawPassword();
        if (rawPassword == null) {
            return null;
        }
        return new String(rawPassword);
    }

    public String getEscapedUser() {
        char[] rawUser = getRawUser();
        if (rawUser == null) {
            return null;
        }
        return new String(rawUser);
    }

    public String getPassword() throws URIException {
        char[] rawPassword = getRawPassword();
        if (rawPassword == null) {
            return null;
        }
        return URI.decode(rawPassword, getProtocolCharset());
    }

    @Override // org.apache.commons.httpclient.URI
    public char[] getRawAboveHierPath() throws URIException {
        char[] rawCurrentHierPath = getRawCurrentHierPath();
        if (rawCurrentHierPath != null && rawCurrentHierPath.length != 0) {
            return getRawCurrentHierPath(rawCurrentHierPath);
        }
        return URI.rootPath;
    }

    @Override // org.apache.commons.httpclient.URI
    public char[] getRawPath() {
        char[] rawPath = super.getRawPath();
        if (rawPath != null && rawPath.length != 0) {
            return rawPath;
        }
        return URI.rootPath;
    }

    public String getUser() throws URIException {
        char[] rawUser = getRawUser();
        if (rawUser == null) {
            return null;
        }
        return URI.decode(rawUser, getProtocolCharset());
    }

    public void setEscapedUser(String str) throws URIException, NullPointerException {
        setRawUser(str.toCharArray());
    }

    public void setEscapedUserinfo(String str, String str2) throws URIException, NullPointerException {
        char[] charArray;
        char[] charArray2 = str.toCharArray();
        if (str2 == null) {
            charArray = null;
        } else {
            charArray = str2.toCharArray();
        }
        setRawUserinfo(charArray2, charArray);
    }

    public void setUserinfo(String str, String str2) throws URIException, NullPointerException {
        char[] cArrEncode;
        String protocolCharset = getProtocolCharset();
        BitSet bitSet = URI.within_userinfo;
        char[] cArrEncode2 = URI.encode(str, bitSet, protocolCharset);
        if (str2 == null) {
            cArrEncode = null;
        } else {
            cArrEncode = URI.encode(str2, bitSet, protocolCharset);
        }
        setRawUserinfo(cArrEncode2, cArrEncode);
    }

    public HttpURL(char[] cArr) throws URIException, NullPointerException {
        parseUriReference(new String(cArr), true);
        checkValid();
    }

    public void setQuery(String[] strArr, String[] strArr2) throws URIException, NullPointerException {
        int length = strArr.length;
        if (length == strArr2.length) {
            StringBuffer stringBuffer = new StringBuffer();
            String protocolCharset = getProtocolCharset();
            int i11 = 0;
            while (i11 < length) {
                String str = strArr[i11];
                BitSet bitSet = URI.allowed_within_query;
                stringBuffer.append(URI.encode(str, bitSet, protocolCharset));
                stringBuffer.append(C32947a.f126952h);
                stringBuffer.append(URI.encode(strArr2[i11], bitSet, protocolCharset));
                i11++;
                if (i11 < length) {
                    stringBuffer.append(C36700v0.f136560d);
                }
            }
            this._query = stringBuffer.toString().toCharArray();
            setURI();
            return;
        }
        throw new URIException("wrong array size of query");
    }

    public HttpURL(String str, String str2) throws URIException {
        this.protocolCharset = str2;
        parseUriReference(str, false);
        checkValid();
    }

    public HttpURL(String str) throws URIException {
        parseUriReference(str, false);
        checkValid();
    }

    public HttpURL(String str, int i11, String str2) throws URIException {
        this(null, null, str, i11, str2, null, null);
    }

    public HttpURL(String str, int i11, String str2, String str3) throws URIException {
        this(null, null, str, i11, str2, str3, null);
    }

    public HttpURL(String str, String str2, String str3) throws URIException {
        this(str, str2, str3, -1, null, null, null);
    }

    public HttpURL(String str, String str2, String str3, int i11) throws URIException {
        this(str, str2, str3, i11, null, null, null);
    }

    public HttpURL(String str, String str2, String str3, int i11, String str4) throws URIException {
        this(str, str2, str3, i11, str4, null, null);
    }

    public HttpURL(String str, String str2, String str3, int i11, String str4, String str5) throws URIException {
        this(str, str2, str3, i11, str4, str5, null);
    }

    public HttpURL(String str, String str2, String str3, String str4) throws URIException {
        this(null, null, str, -1, str2, str3, str4);
    }

    public HttpURL(String str, String str2, String str3, String str4, String str5) throws URIException {
        this(str, str2, -1, str3, str4, str5);
    }

    public HttpURL(String str, String str2, int i11, String str3) throws URIException {
        this(str, str2, i11, str3, (String) null, (String) null);
    }

    public HttpURL(String str, String str2, int i11, String str3, String str4) throws URIException {
        this(str, str2, i11, str3, str4, (String) null);
    }

    public HttpURL(String str, String str2, int i11, String str3, String str4, String str5) throws URIException {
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
                if (i11 != -1 || i11 != 80) {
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

    public HttpURL(String str, String str2, String str3, int i11, String str4, String str5, String str6) throws URIException {
        this(toUserinfo(str, str2), str3, i11, str4, str5, str6);
    }

    public HttpURL(HttpURL httpURL, String str) throws URIException {
        this(httpURL, new HttpURL(str));
    }

    public HttpURL(HttpURL httpURL, HttpURL httpURL2) throws URIException {
        super(httpURL, httpURL2);
        checkValid();
    }
}
