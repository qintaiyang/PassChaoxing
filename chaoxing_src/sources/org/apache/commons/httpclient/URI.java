package org.apache.commons.httpclient;

import com.fanzhou.document.SpeechInfo;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Hashtable;
import java.util.Locale;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.net.URLCodec;
import org.apache.commons.httpclient.util.EncodingUtil;
import p501d1.InterfaceC32369r;
import p637hx.C33715o;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class URI implements Cloneable, Comparable, Serializable {
    protected static final BitSet IPv4address;
    protected static final BitSet IPv6address;
    protected static final BitSet IPv6reference;
    protected static final BitSet URI_reference;
    protected static final BitSet abs_path;
    protected static final BitSet absoluteURI;
    public static final BitSet allowed_IPv6reference;
    public static final BitSet allowed_abs_path;
    public static final BitSet allowed_authority;
    public static final BitSet allowed_fragment;
    public static final BitSet allowed_host;
    public static final BitSet allowed_opaque_part;
    public static final BitSet allowed_query;
    public static final BitSet allowed_reg_name;
    public static final BitSet allowed_rel_path;
    public static final BitSet allowed_userinfo;
    public static final BitSet allowed_within_authority;
    public static final BitSet allowed_within_path;
    public static final BitSet allowed_within_query;
    public static final BitSet allowed_within_userinfo;
    protected static final BitSet alpha;
    protected static final BitSet alphanum;
    protected static final BitSet authority;
    public static final BitSet control;
    protected static String defaultDocumentCharset = null;
    protected static String defaultDocumentCharsetByLocale = null;
    protected static String defaultDocumentCharsetByPlatform = null;
    protected static String defaultProtocolCharset = "UTF-8";
    public static final BitSet delims;
    protected static final BitSet digit;
    public static final BitSet disallowed_opaque_part;
    public static final BitSet disallowed_rel_path;
    protected static final BitSet domainlabel;
    protected static final BitSet escaped;
    protected static final BitSet fragment;
    protected static final BitSet hex;
    protected static final BitSet hier_part;
    protected static final BitSet host;
    protected static final BitSet hostname;
    protected static final BitSet hostport;
    protected static final BitSet mark;
    protected static final BitSet net_path;
    protected static final BitSet opaque_part;
    protected static final BitSet param;
    protected static final BitSet path;
    protected static final BitSet path_segments;
    protected static final BitSet pchar;
    protected static final BitSet percent;
    protected static final BitSet port;
    protected static final BitSet query;
    protected static final BitSet reg_name;
    protected static final BitSet rel_path;
    protected static final BitSet rel_segment;
    protected static final BitSet relativeURI;
    protected static final BitSet reserved;
    protected static final char[] rootPath;
    protected static final BitSet scheme;
    protected static final BitSet segment;
    static final long serialVersionUID = 604752400577948726L;
    protected static final BitSet server;
    public static final BitSet space;
    protected static final BitSet toplabel;
    protected static final BitSet unreserved;
    public static final BitSet unwise;
    protected static final BitSet uric;
    protected static final BitSet uric_no_slash;
    protected static final BitSet userinfo;
    public static final BitSet within_userinfo;
    protected char[] _authority;
    protected char[] _fragment;
    protected char[] _host;
    protected boolean _is_IPv4address;
    protected boolean _is_IPv6reference;
    protected boolean _is_abs_path;
    protected boolean _is_hier_part;
    protected boolean _is_hostname;
    protected boolean _is_net_path;
    protected boolean _is_opaque_part;
    protected boolean _is_reg_name;
    protected boolean _is_rel_path;
    protected boolean _is_server;
    protected char[] _opaque;
    protected char[] _path;
    protected int _port;
    protected char[] _query;
    protected char[] _scheme;
    protected char[] _uri;
    protected char[] _userinfo;
    protected int hash;
    protected String protocolCharset;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DefaultCharsetChanged extends RuntimeException {
        public static final int DOCUMENT_CHARSET = 2;
        public static final int PROTOCOL_CHARSET = 1;
        public static final int UNKNOWN = 0;
        private String reason;
        private int reasonCode;

        public String getReason() {
            return this.reason;
        }

        public int getReasonCode() {
            return this.reasonCode;
        }

        public DefaultCharsetChanged(int i11, String str) {
            super(str);
            this.reason = str;
            this.reasonCode = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LocaleToCharsetMap {
        private static final Hashtable LOCALE_TO_CHARSET_MAP;

        static {
            Hashtable hashtable = new Hashtable();
            LOCALE_TO_CHARSET_MAP = hashtable;
            hashtable.put("ar", "ISO-8859-6");
            hashtable.put("be", "ISO-8859-5");
            hashtable.put(SpeechInfo.BEGIN, "ISO-8859-5");
            hashtable.put("ca", "ISO-8859-1");
            hashtable.put("cs", "ISO-8859-2");
            hashtable.put("da", "ISO-8859-1");
            hashtable.put(SocializeProtocolConstants.PROTOCOL_KEY_DE, "ISO-8859-1");
            hashtable.put("el", "ISO-8859-7");
            hashtable.put(SocializeProtocolConstants.PROTOCOL_KEY_EN, "ISO-8859-1");
            hashtable.put("es", "ISO-8859-1");
            hashtable.put("et", "ISO-8859-1");
            hashtable.put("fi", "ISO-8859-1");
            hashtable.put(SocializeProtocolConstants.PROTOCOL_KEY_FR, "ISO-8859-1");
            hashtable.put("hr", "ISO-8859-2");
            hashtable.put("hu", "ISO-8859-2");
            hashtable.put("is", "ISO-8859-1");
            hashtable.put(AdvanceSetting.NETWORK_TYPE, "ISO-8859-1");
            hashtable.put("iw", "ISO-8859-8");
            hashtable.put("ja", "Shift_JIS");
            hashtable.put("ko", "EUC-KR");
            hashtable.put("lt", "ISO-8859-2");
            hashtable.put("lv", "ISO-8859-2");
            hashtable.put("mk", "ISO-8859-5");
            hashtable.put("nl", "ISO-8859-1");
            hashtable.put("no", "ISO-8859-1");
            hashtable.put(C30777bt.f117956aF, "ISO-8859-2");
            hashtable.put(AdvertisementOption.PRIORITY_VALID_TIME, "ISO-8859-1");
            hashtable.put("ro", "ISO-8859-2");
            hashtable.put("ru", "ISO-8859-5");
            hashtable.put("sh", "ISO-8859-5");
            hashtable.put("sk", "ISO-8859-2");
            hashtable.put("sl", "ISO-8859-2");
            hashtable.put("sq", "ISO-8859-2");
            hashtable.put("sr", "ISO-8859-5");
            hashtable.put(C37307a.f137772q, "ISO-8859-1");
            hashtable.put("tr", "ISO-8859-9");
            hashtable.put("uk", "ISO-8859-5");
            hashtable.put("zh", C33715o.f129071g);
            hashtable.put("zh_TW", "Big5");
        }

        public static String getCharset(Locale locale) {
            Hashtable hashtable = LOCALE_TO_CHARSET_MAP;
            String str = (String) hashtable.get(locale.toString());
            return str != null ? str : (String) hashtable.get(locale.getLanguage());
        }
    }

    public URI() {
        this.hash = 0;
        this._uri = null;
        this.protocolCharset = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
    }

    public static String decode(char[] cArr, String str) throws URIException {
        if (cArr != null) {
            return decode(new String(cArr), str);
        }
        throw new IllegalArgumentException("Component array of chars may not be null");
    }

    public synchronized Object clone() throws CloneNotSupportedException {
        URI uri;
        uri = (URI) super.clone();
        uri._uri = this._uri;
        uri._scheme = this._scheme;
        uri._opaque = this._opaque;
        uri._authority = this._authority;
        uri._userinfo = this._userinfo;
        uri._host = this._host;
        uri._port = this._port;
        uri._path = this._path;
        uri._query = this._query;
        uri._fragment = this._fragment;
        uri.protocolCharset = this.protocolCharset;
        uri._is_hier_part = this._is_hier_part;
        uri._is_opaque_part = this._is_opaque_part;
        uri._is_net_path = this._is_net_path;
        uri._is_abs_path = this._is_abs_path;
        uri._is_rel_path = this._is_rel_path;
        uri._is_reg_name = this._is_reg_name;
        uri._is_server = this._is_server;
        uri._is_hostname = this._is_hostname;
        uri._is_IPv4address = this._is_IPv4address;
        uri._is_IPv6reference = this._is_IPv6reference;
        return uri;
    }

    public boolean equals(char[] cArr, char[] cArr2) {
        if (cArr == null && cArr2 == null) {
            return true;
        }
        if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < cArr.length; i11++) {
            if (cArr[i11] != cArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public char[] getRawCurrentHierPath(char[] cArr) throws URIException {
        if (this._is_opaque_part) {
            throw new URIException(1, "no hierarchy level");
        }
        if (cArr == null) {
            throw new URIException(1, "empty path");
        }
        String str = new String(cArr);
        int iIndexOf = str.indexOf(47);
        int iLastIndexOf = str.lastIndexOf(47);
        return iLastIndexOf == 0 ? rootPath : (iIndexOf == iLastIndexOf || iLastIndexOf == -1) ? cArr : str.substring(0, iLastIndexOf).toCharArray();
    }

    public int indexFirstOf(String str, String str2) {
        return indexFirstOf(str, str2, -1);
    }

    public char[] normalize(char[] cArr) throws URIException {
        int iLastIndexOf;
        if (cArr == null) {
            return null;
        }
        String str = new String(cArr);
        if (str.startsWith("./")) {
            str = str.substring(1);
        } else if (str.startsWith("../") || str.startsWith("..")) {
            str = str.substring(2);
        }
        while (true) {
            int iIndexOf = str.indexOf("/./");
            if (iIndexOf == -1) {
                break;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str.substring(0, iIndexOf));
            stringBuffer.append(str.substring(iIndexOf + 2));
            str = stringBuffer.toString();
        }
        if (str.endsWith("/.")) {
            str = str.substring(0, str.length() - 1);
        }
        int i11 = 0;
        while (true) {
            int iIndexOf2 = str.indexOf("/../", i11);
            if (iIndexOf2 == -1) {
                break;
            }
            int iLastIndexOf2 = str.lastIndexOf(47, iIndexOf2 - 1);
            if (iLastIndexOf2 >= 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(str.substring(0, iLastIndexOf2));
                stringBuffer2.append(str.substring(iIndexOf2 + 3));
                str = stringBuffer2.toString();
            } else {
                i11 = iIndexOf2 + 3;
            }
        }
        if (str.endsWith("/..") && (iLastIndexOf = str.lastIndexOf(47, str.length() - 4)) >= 0) {
            str = str.substring(0, iLastIndexOf + 1);
        }
        while (true) {
            int iIndexOf3 = str.indexOf("/../");
            if (iIndexOf3 == -1 || str.lastIndexOf(47, iIndexOf3 - 1) >= 0) {
                break;
            }
            str = str.substring(iIndexOf3 + 3);
        }
        if (str.endsWith("/..") && str.lastIndexOf(47, str.length() - 4) < 0) {
            str = "/";
        }
        return str.toCharArray();
    }

    public void parseAuthority(String str, boolean z11) throws URIException {
        int i11;
        int iIndexOf;
        boolean z12;
        this._is_IPv6reference = false;
        this._is_IPv4address = false;
        this._is_hostname = false;
        this._is_server = false;
        this._is_reg_name = false;
        String protocolCharset = getProtocolCharset();
        int iIndexOf2 = str.indexOf(64);
        if (iIndexOf2 != -1) {
            String strSubstring = str.substring(0, iIndexOf2);
            this._userinfo = z11 ? strSubstring.toCharArray() : encode(strSubstring, allowed_userinfo, protocolCharset);
            i11 = iIndexOf2 + 1;
        } else {
            i11 = 0;
        }
        if (str.indexOf(91, i11) >= i11) {
            int iIndexOf3 = str.indexOf(93, i11);
            if (iIndexOf3 == -1) {
                throw new URIException(1, "IPv6reference");
            }
            iIndexOf = iIndexOf3 + 1;
            String strSubstring2 = str.substring(i11, iIndexOf);
            this._host = z11 ? strSubstring2.toCharArray() : encode(strSubstring2, allowed_IPv6reference, protocolCharset);
            this._is_IPv6reference = true;
            z12 = true;
        } else {
            iIndexOf = str.indexOf(58, i11);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
                z12 = false;
            } else {
                z12 = true;
            }
            char[] charArray = str.substring(i11, iIndexOf).toCharArray();
            this._host = charArray;
            if (validate(charArray, IPv4address)) {
                this._is_IPv4address = true;
            } else if (validate(this._host, hostname)) {
                this._is_hostname = true;
            } else {
                this._is_reg_name = true;
            }
        }
        if (this._is_reg_name) {
            this._is_IPv6reference = false;
            this._is_IPv4address = false;
            this._is_hostname = false;
            this._is_server = false;
            if (!z11) {
                this._authority = encode(str, allowed_reg_name, protocolCharset);
                return;
            }
            char[] charArray2 = str.toCharArray();
            this._authority = charArray2;
            if (!validate(charArray2, reg_name)) {
                throw new URIException("Invalid authority");
            }
            return;
        }
        if (str.length() - 1 > iIndexOf && z12 && str.charAt(iIndexOf) == ':') {
            try {
                this._port = Integer.parseInt(str.substring(iIndexOf + 1));
            } catch (NumberFormatException unused) {
                throw new URIException(1, "invalid port number");
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        char[] cArr = this._userinfo;
        if (cArr != null) {
            stringBuffer.append(cArr);
            stringBuffer.append('@');
        }
        char[] cArr2 = this._host;
        if (cArr2 != null) {
            stringBuffer.append(cArr2);
            if (this._port != -1) {
                stringBuffer.append(':');
                stringBuffer.append(this._port);
            }
        }
        this._authority = stringBuffer.toString().toCharArray();
        this._is_server = true;
    }

    public boolean prevalidate(String str, BitSet bitSet) {
        if (str == null) {
            return false;
        }
        for (char c11 : str.toCharArray()) {
            if (bitSet.get(c11)) {
                return false;
            }
        }
        return true;
    }

    public void setEscapedAuthority(String str) throws URIException {
        parseAuthority(str, true);
        setURI();
    }

    public void setFragment(String str) throws URIException {
        if (str == null || str.length() == 0) {
            this._fragment = str == null ? null : str.toCharArray();
            this.hash = 0;
        } else {
            this._fragment = encode(str, allowed_fragment, getProtocolCharset());
            this.hash = 0;
        }
    }

    public void setRawFragment(char[] cArr) throws URIException {
        if (cArr == null || cArr.length == 0) {
            this._fragment = cArr;
            this.hash = 0;
        } else {
            if (!validate(cArr, fragment)) {
                throw new URIException(3, "escaped fragment not valid");
            }
            this._fragment = cArr;
            this.hash = 0;
        }
    }

    public boolean validate(char[] cArr, BitSet bitSet) {
        return validate(cArr, 0, -1, bitSet);
    }

    public static char[] encode(String str, BitSet bitSet, String str2) throws URIException {
        if (str == null) {
            throw new IllegalArgumentException("Original string may not be null");
        }
        if (bitSet != null) {
            return EncodingUtil.getAsciiString(URLCodec.encodeUrl(bitSet, EncodingUtil.getBytes(str, str2))).toCharArray();
        }
        throw new IllegalArgumentException("Allowed bitset may not be null");
    }

    public static String getDefaultDocumentCharset() {
        return defaultDocumentCharset;
    }

    public static String getDefaultDocumentCharsetByLocale() {
        return defaultDocumentCharsetByLocale;
    }

    public static String getDefaultDocumentCharsetByPlatform() {
        return defaultDocumentCharsetByPlatform;
    }

    public static String getDefaultProtocolCharset() {
        return defaultProtocolCharset;
    }

    public static void setDefaultDocumentCharset(String str) throws DefaultCharsetChanged {
        defaultDocumentCharset = str;
        throw new DefaultCharsetChanged(2, "the default document charset changed");
    }

    public static void setDefaultProtocolCharset(String str) throws DefaultCharsetChanged {
        defaultProtocolCharset = str;
        throw new DefaultCharsetChanged(1, "the default protocol charset changed");
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) throws ClassCastException {
        URI uri = (URI) obj;
        if (equals(this._authority, uri.getRawAuthority())) {
            return toString().compareTo(uri.toString());
        }
        return -1;
    }

    public String getAuthority() throws URIException {
        char[] cArr = this._authority;
        if (cArr == null) {
            return null;
        }
        return decode(cArr, getProtocolCharset());
    }

    public String getEscapedAuthority() {
        char[] cArr = this._authority;
        if (cArr == null) {
            return null;
        }
        return new String(cArr);
    }

    public String getEscapedFragment() {
        char[] cArr = this._fragment;
        if (cArr == null) {
            return null;
        }
        return new String(cArr);
    }

    public String getEscapedQuery() {
        char[] cArr = this._query;
        if (cArr == null) {
            return null;
        }
        return new String(cArr);
    }

    public String getEscapedURI() {
        char[] cArr = this._uri;
        if (cArr == null) {
            return null;
        }
        return new String(cArr);
    }

    public String getEscapedUserinfo() {
        char[] cArr = this._userinfo;
        if (cArr == null) {
            return null;
        }
        return new String(cArr);
    }

    public String getFragment() throws URIException {
        char[] cArr = this._fragment;
        if (cArr == null) {
            return null;
        }
        return decode(cArr, getProtocolCharset());
    }

    public String getHost() throws URIException {
        char[] cArr = this._host;
        if (cArr != null) {
            return decode(cArr, getProtocolCharset());
        }
        return null;
    }

    public int getPort() {
        return this._port;
    }

    public String getProtocolCharset() {
        String str = this.protocolCharset;
        return str != null ? str : defaultProtocolCharset;
    }

    public String getQuery() throws URIException {
        char[] cArr = this._query;
        if (cArr == null) {
            return null;
        }
        return decode(cArr, getProtocolCharset());
    }

    public char[] getRawAuthority() {
        return this._authority;
    }

    public char[] getRawFragment() {
        return this._fragment;
    }

    public char[] getRawHost() {
        return this._host;
    }

    public char[] getRawName() {
        int i11;
        char[] cArr = this._path;
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        while (true) {
            length--;
            if (length < 0) {
                i11 = 0;
                break;
            }
            if (this._path[length] == '/') {
                i11 = length + 1;
                break;
            }
        }
        char[] cArr2 = this._path;
        int length2 = cArr2.length - i11;
        char[] cArr3 = new char[length2];
        System.arraycopy(cArr2, i11, cArr3, 0, length2);
        return cArr3;
    }

    public char[] getRawPath() {
        return this._is_opaque_part ? this._opaque : this._path;
    }

    public char[] getRawPathQuery() {
        if (this._path == null && this._query == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char[] cArr = this._path;
        if (cArr != null) {
            stringBuffer.append(cArr);
        }
        if (this._query != null) {
            stringBuffer.append('?');
            stringBuffer.append(this._query);
        }
        return stringBuffer.toString().toCharArray();
    }

    public char[] getRawQuery() {
        return this._query;
    }

    public char[] getRawScheme() {
        return this._scheme;
    }

    public char[] getRawURI() {
        return this._uri;
    }

    public char[] getRawURIReference() {
        char[] cArr = this._fragment;
        if (cArr == null) {
            return this._uri;
        }
        if (this._uri == null) {
            return cArr;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new String(this._uri));
        stringBuffer.append("#");
        stringBuffer.append(new String(this._fragment));
        return stringBuffer.toString().toCharArray();
    }

    public char[] getRawUserinfo() {
        return this._userinfo;
    }

    public String getScheme() {
        char[] cArr = this._scheme;
        if (cArr == null) {
            return null;
        }
        return new String(cArr);
    }

    public String getURI() throws URIException {
        char[] cArr = this._uri;
        if (cArr == null) {
            return null;
        }
        return decode(cArr, getProtocolCharset());
    }

    public String getUserinfo() throws URIException {
        char[] cArr = this._userinfo;
        if (cArr == null) {
            return null;
        }
        return decode(cArr, getProtocolCharset());
    }

    public boolean hasAuthority() {
        return this._authority != null || this._is_net_path;
    }

    public boolean hasFragment() {
        return this._fragment != null;
    }

    public boolean hasQuery() {
        return this._query != null;
    }

    public boolean hasUserinfo() {
        return this._userinfo != null;
    }

    public int hashCode() {
        if (this.hash == 0) {
            char[] cArr = this._uri;
            if (cArr != null) {
                for (char c11 : cArr) {
                    this.hash = (this.hash * 31) + c11;
                }
            }
            char[] cArr2 = this._fragment;
            if (cArr2 != null) {
                for (char c12 : cArr2) {
                    this.hash = (this.hash * 31) + c12;
                }
            }
        }
        return this.hash;
    }

    public int indexFirstOf(String str, String str2, int i11) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return -1;
        }
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 > str.length()) {
            return -1;
        }
        int length = str.length();
        for (char c11 : str2.toCharArray()) {
            int iIndexOf = str.indexOf(c11, i11);
            if (iIndexOf >= 0 && iIndexOf < length) {
                length = iIndexOf;
            }
        }
        if (length == str.length()) {
            return -1;
        }
        return length;
    }

    public boolean isAbsPath() {
        return this._is_abs_path;
    }

    public boolean isAbsoluteURI() {
        return this._scheme != null;
    }

    public boolean isHierPart() {
        return this._is_hier_part;
    }

    public boolean isHostname() {
        return this._is_hostname;
    }

    public boolean isIPv4address() {
        return this._is_IPv4address;
    }

    public boolean isIPv6reference() {
        return this._is_IPv6reference;
    }

    public boolean isNetPath() {
        return this._is_net_path || this._authority != null;
    }

    public boolean isOpaquePart() {
        return this._is_opaque_part;
    }

    public boolean isRegName() {
        return this._is_reg_name;
    }

    public boolean isRelPath() {
        return this._is_rel_path;
    }

    public boolean isRelativeURI() {
        return this._scheme == null;
    }

    public boolean isServer() {
        return this._is_server;
    }

    public void parseUriReference(String str, boolean z11) throws URIException {
        int i11;
        int i12;
        int i13;
        if (str == null) {
            throw new URIException("URI-Reference required");
        }
        String strTrim = str.trim();
        int length = strTrim.length();
        if (length > 0) {
            char[] cArr = {strTrim.charAt(0)};
            BitSet bitSet = delims;
            if (validate(cArr, bitSet) && length >= 2) {
                int i14 = length - 1;
                if (validate(new char[]{strTrim.charAt(i14)}, bitSet)) {
                    strTrim = strTrim.substring(1, i14);
                    length -= 2;
                }
            }
        }
        int iIndexOf = strTrim.indexOf(58);
        int iIndexOf2 = strTrim.indexOf(47);
        boolean z12 = (iIndexOf <= 0 && !strTrim.startsWith("//")) || (iIndexOf2 >= 0 && iIndexOf2 < iIndexOf);
        int iIndexFirstOf = indexFirstOf(strTrim, z12 ? "/?#" : ":/?#", 0);
        if (iIndexFirstOf == -1) {
            iIndexFirstOf = 0;
        }
        if (iIndexFirstOf <= 0 || iIndexFirstOf >= length || strTrim.charAt(iIndexFirstOf) != ':') {
            i11 = 0;
        } else {
            char[] charArray = strTrim.substring(0, iIndexFirstOf).toLowerCase().toCharArray();
            if (!validate(charArray, scheme)) {
                throw new URIException("incorrect scheme");
            }
            this._scheme = charArray;
            iIndexFirstOf++;
            i11 = iIndexFirstOf;
        }
        this._is_hier_part = false;
        this._is_rel_path = false;
        this._is_abs_path = false;
        this._is_net_path = false;
        if (iIndexFirstOf >= 0 && iIndexFirstOf < length && strTrim.charAt(iIndexFirstOf) == '/') {
            this._is_hier_part = true;
            int i15 = iIndexFirstOf + 2;
            if (i15 < length && strTrim.charAt(iIndexFirstOf + 1) == '/' && !z12) {
                int iIndexFirstOf2 = indexFirstOf(strTrim, "/?#", i15);
                if (iIndexFirstOf2 == -1) {
                    iIndexFirstOf2 = strTrim.substring(i15).length() == 0 ? i15 : strTrim.length();
                }
                iIndexFirstOf = iIndexFirstOf2;
                parseAuthority(strTrim.substring(i15, iIndexFirstOf), z11);
                this._is_net_path = true;
                i11 = iIndexFirstOf;
            }
            if (i11 == iIndexFirstOf) {
                this._is_abs_path = true;
            }
        }
        if (i11 < length) {
            int iIndexFirstOf3 = indexFirstOf(strTrim, "?#", i11);
            if (iIndexFirstOf3 == -1) {
                iIndexFirstOf3 = strTrim.length();
            }
            iIndexFirstOf = iIndexFirstOf3;
            if (!this._is_abs_path) {
                if ((!z11 && prevalidate(strTrim.substring(i11, iIndexFirstOf), disallowed_rel_path)) || (z11 && validate(strTrim.substring(i11, iIndexFirstOf).toCharArray(), rel_path))) {
                    this._is_rel_path = true;
                } else if ((z11 || !prevalidate(strTrim.substring(i11, iIndexFirstOf), disallowed_opaque_part)) && !(z11 && validate(strTrim.substring(i11, iIndexFirstOf).toCharArray(), opaque_part))) {
                    this._path = null;
                } else {
                    this._is_opaque_part = true;
                }
            }
            String strSubstring = strTrim.substring(i11, iIndexFirstOf);
            if (z11) {
                setRawPath(strSubstring.toCharArray());
            } else {
                setPath(strSubstring);
            }
        }
        String protocolCharset = getProtocolCharset();
        if (iIndexFirstOf >= 0 && (i13 = iIndexFirstOf + 1) < length && strTrim.charAt(iIndexFirstOf) == '?') {
            int iIndexOf3 = strTrim.indexOf(35, i13);
            if (iIndexOf3 == -1) {
                iIndexOf3 = strTrim.length();
            }
            iIndexFirstOf = iIndexOf3;
            if (z11) {
                char[] charArray2 = strTrim.substring(i13, iIndexFirstOf).toCharArray();
                this._query = charArray2;
                if (!validate(charArray2, uric)) {
                    throw new URIException("Invalid query");
                }
            } else {
                this._query = encode(strTrim.substring(i13, iIndexFirstOf), allowed_query, protocolCharset);
            }
        }
        if (iIndexFirstOf >= 0 && (i12 = iIndexFirstOf + 1) <= length && strTrim.charAt(iIndexFirstOf) == '#') {
            if (i12 == length) {
                this._fragment = "".toCharArray();
            } else {
                String strSubstring2 = strTrim.substring(i12);
                this._fragment = z11 ? strSubstring2.toCharArray() : encode(strSubstring2, allowed_fragment, protocolCharset);
            }
        }
        setURI();
    }

    public char[] removeFragmentIdentifier(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        int iIndexOf = new String(cArr).indexOf(35);
        return iIndexOf != -1 ? new String(cArr).substring(0, iIndexOf).toCharArray() : cArr;
    }

    public char[] resolvePath(char[] cArr, char[] cArr2) throws URIException {
        String str = cArr == null ? "" : new String(cArr);
        if (cArr2 == null || cArr2.length == 0) {
            return normalize(cArr);
        }
        if (cArr2[0] == '/') {
            return normalize(cArr2);
        }
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf != -1) {
            str.substring(0, iLastIndexOf + 1).toCharArray();
        }
        StringBuffer stringBuffer = new StringBuffer(str.length() + cArr2.length);
        stringBuffer.append(iLastIndexOf != -1 ? str.substring(0, iLastIndexOf + 1) : "/");
        stringBuffer.append(cArr2);
        return normalize(stringBuffer.toString().toCharArray());
    }

    public void setEscapedFragment(String str) throws URIException {
        if (str != null) {
            setRawFragment(str.toCharArray());
        } else {
            this._fragment = null;
            this.hash = 0;
        }
    }

    public void setEscapedPath(String str) throws URIException {
        if (str != null) {
            setRawPath(str.toCharArray());
            return;
        }
        this._opaque = null;
        this._path = null;
        setURI();
    }

    public void setEscapedQuery(String str) throws URIException {
        if (str != null) {
            setRawQuery(str.toCharArray());
        } else {
            this._query = null;
            setURI();
        }
    }

    public void setPath(String str) throws URIException {
        if (str == null || str.length() == 0) {
            char[] charArray = str == null ? null : str.toCharArray();
            this._opaque = charArray;
            this._path = charArray;
            setURI();
            return;
        }
        String protocolCharset = getProtocolCharset();
        if (this._is_net_path || this._is_abs_path) {
            this._path = encode(str, allowed_abs_path, protocolCharset);
        } else if (this._is_rel_path) {
            StringBuffer stringBuffer = new StringBuffer(str.length());
            int iIndexOf = str.indexOf(47);
            if (iIndexOf == 0) {
                throw new URIException(1, "incorrect relative path");
            }
            if (iIndexOf > 0) {
                stringBuffer.append(encode(str.substring(0, iIndexOf), allowed_rel_path, protocolCharset));
                stringBuffer.append(encode(str.substring(iIndexOf), allowed_abs_path, protocolCharset));
            } else {
                stringBuffer.append(encode(str, allowed_rel_path, protocolCharset));
            }
            this._path = stringBuffer.toString().toCharArray();
        } else {
            if (!this._is_opaque_part) {
                throw new URIException(1, "incorrect path");
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.insert(0, encode(str.substring(0, 1), uric_no_slash, protocolCharset));
            stringBuffer2.insert(1, encode(str.substring(1), uric, protocolCharset));
            this._opaque = stringBuffer2.toString().toCharArray();
        }
        setURI();
    }

    public void setQuery(String str) throws URIException {
        if (str != null && str.length() != 0) {
            setRawQuery(encode(str, allowed_query, getProtocolCharset()));
        } else {
            this._query = str == null ? null : str.toCharArray();
            setURI();
        }
    }

    public void setRawAuthority(char[] cArr) throws URIException, NullPointerException {
        parseAuthority(new String(cArr), true);
        setURI();
    }

    public void setRawPath(char[] cArr) throws URIException {
        if (cArr == null || cArr.length == 0) {
            this._opaque = cArr;
            this._path = cArr;
            setURI();
            return;
        }
        char[] cArrRemoveFragmentIdentifier = removeFragmentIdentifier(cArr);
        if (this._is_net_path || this._is_abs_path) {
            if (cArrRemoveFragmentIdentifier[0] != '/') {
                throw new URIException(1, "not absolute path");
            }
            if (!validate(cArrRemoveFragmentIdentifier, abs_path)) {
                throw new URIException(3, "escaped absolute path not valid");
            }
            this._path = cArrRemoveFragmentIdentifier;
        } else if (this._is_rel_path) {
            int iIndexFirstOf = indexFirstOf(cArrRemoveFragmentIdentifier, '/');
            if (iIndexFirstOf == 0) {
                throw new URIException(1, "incorrect path");
            }
            if ((iIndexFirstOf > 0 && !validate(cArrRemoveFragmentIdentifier, 0, iIndexFirstOf - 1, rel_segment) && !validate(cArrRemoveFragmentIdentifier, iIndexFirstOf, -1, abs_path)) || (iIndexFirstOf < 0 && !validate(cArrRemoveFragmentIdentifier, 0, -1, rel_segment))) {
                throw new URIException(3, "escaped relative path not valid");
            }
            this._path = cArrRemoveFragmentIdentifier;
        } else {
            if (!this._is_opaque_part) {
                throw new URIException(1, "incorrect path");
            }
            if (!uric_no_slash.get(cArrRemoveFragmentIdentifier[0]) && !validate(cArrRemoveFragmentIdentifier, 1, -1, uric)) {
                throw new URIException(3, "escaped opaque part not valid");
            }
            this._opaque = cArrRemoveFragmentIdentifier;
        }
        setURI();
    }

    public void setRawQuery(char[] cArr) throws URIException {
        if (cArr == null || cArr.length == 0) {
            this._query = cArr;
            setURI();
            return;
        }
        char[] cArrRemoveFragmentIdentifier = removeFragmentIdentifier(cArr);
        if (!validate(cArrRemoveFragmentIdentifier, query)) {
            throw new URIException(3, "escaped query not valid");
        }
        this._query = cArrRemoveFragmentIdentifier;
        setURI();
    }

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
                stringBuffer.append(cArr2);
            }
        }
        char[] cArr3 = this._opaque;
        if (cArr3 == null || !this._is_opaque_part) {
            char[] cArr4 = this._path;
            if (cArr4 != null && cArr4.length != 0) {
                stringBuffer.append(cArr4);
            }
        } else {
            stringBuffer.append(cArr3);
        }
        if (this._query != null) {
            stringBuffer.append('?');
            stringBuffer.append(this._query);
        }
        this._uri = stringBuffer.toString().toCharArray();
        this.hash = 0;
    }

    public boolean validate(char[] cArr, int i11, int i12, BitSet bitSet) {
        if (i12 == -1) {
            i12 = cArr.length - 1;
        }
        while (i11 <= i12) {
            if (!bitSet.get(cArr[i11])) {
                return false;
            }
            i11++;
        }
        return true;
    }

    static {
        Locale locale = Locale.getDefault();
        if (locale != null) {
            String charset = LocaleToCharsetMap.getCharset(locale);
            defaultDocumentCharsetByLocale = charset;
            defaultDocumentCharset = charset;
        }
        try {
            defaultDocumentCharsetByPlatform = System.getProperty("file.encoding");
        } catch (SecurityException unused) {
        }
        if (defaultDocumentCharset == null) {
            defaultDocumentCharset = defaultDocumentCharsetByPlatform;
        }
        rootPath = new char[]{'/'};
        BitSet bitSet = new BitSet(256);
        percent = bitSet;
        bitSet.set(37);
        digit = new BitSet(256);
        for (int i11 = 48; i11 <= 57; i11++) {
            digit.set(i11);
        }
        alpha = new BitSet(256);
        for (int i12 = 97; i12 <= 122; i12++) {
            alpha.set(i12);
        }
        for (int i13 = 65; i13 <= 90; i13++) {
            alpha.set(i13);
        }
        BitSet bitSet2 = new BitSet(256);
        alphanum = bitSet2;
        bitSet2.or(alpha);
        BitSet bitSet3 = digit;
        bitSet2.or(bitSet3);
        BitSet bitSet4 = new BitSet(256);
        hex = bitSet4;
        bitSet4.or(bitSet3);
        for (int i14 = 97; i14 <= 102; i14++) {
            hex.set(i14);
        }
        for (int i15 = 65; i15 <= 70; i15++) {
            hex.set(i15);
        }
        BitSet bitSet5 = new BitSet(256);
        escaped = bitSet5;
        bitSet5.or(percent);
        BitSet bitSet6 = hex;
        bitSet5.or(bitSet6);
        BitSet bitSet7 = new BitSet(256);
        mark = bitSet7;
        bitSet7.set(45);
        bitSet7.set(95);
        bitSet7.set(46);
        bitSet7.set(33);
        bitSet7.set(126);
        bitSet7.set(42);
        bitSet7.set(39);
        bitSet7.set(40);
        bitSet7.set(41);
        BitSet bitSet8 = new BitSet(256);
        unreserved = bitSet8;
        BitSet bitSet9 = alphanum;
        bitSet8.or(bitSet9);
        bitSet8.or(bitSet7);
        BitSet bitSet10 = new BitSet(256);
        reserved = bitSet10;
        bitSet10.set(59);
        bitSet10.set(47);
        bitSet10.set(63);
        bitSet10.set(58);
        bitSet10.set(64);
        bitSet10.set(38);
        bitSet10.set(61);
        bitSet10.set(43);
        bitSet10.set(36);
        bitSet10.set(44);
        BitSet bitSet11 = new BitSet(256);
        uric = bitSet11;
        bitSet11.or(bitSet10);
        bitSet11.or(bitSet8);
        bitSet11.or(bitSet5);
        fragment = bitSet11;
        query = bitSet11;
        BitSet bitSet12 = new BitSet(256);
        pchar = bitSet12;
        bitSet12.or(bitSet8);
        bitSet12.or(bitSet5);
        bitSet12.set(58);
        bitSet12.set(64);
        bitSet12.set(38);
        bitSet12.set(61);
        bitSet12.set(43);
        bitSet12.set(36);
        bitSet12.set(44);
        param = bitSet12;
        BitSet bitSet13 = new BitSet(256);
        segment = bitSet13;
        bitSet13.or(bitSet12);
        bitSet13.set(59);
        bitSet13.or(bitSet12);
        BitSet bitSet14 = new BitSet(256);
        path_segments = bitSet14;
        bitSet14.set(47);
        bitSet14.or(bitSet13);
        BitSet bitSet15 = new BitSet(256);
        abs_path = bitSet15;
        bitSet15.set(47);
        bitSet15.or(bitSet14);
        BitSet bitSet16 = new BitSet(256);
        uric_no_slash = bitSet16;
        bitSet16.or(bitSet8);
        bitSet16.or(bitSet5);
        bitSet16.set(59);
        bitSet16.set(63);
        bitSet16.set(59);
        bitSet16.set(64);
        bitSet16.set(38);
        bitSet16.set(61);
        bitSet16.set(43);
        bitSet16.set(36);
        bitSet16.set(44);
        BitSet bitSet17 = new BitSet(256);
        opaque_part = bitSet17;
        bitSet17.or(bitSet16);
        bitSet17.or(bitSet11);
        BitSet bitSet18 = new BitSet(256);
        path = bitSet18;
        bitSet18.or(bitSet15);
        bitSet18.or(bitSet17);
        BitSet bitSet19 = digit;
        port = bitSet19;
        BitSet bitSet20 = new BitSet(256);
        IPv4address = bitSet20;
        bitSet20.or(bitSet19);
        bitSet20.set(46);
        BitSet bitSet21 = new BitSet(256);
        IPv6address = bitSet21;
        bitSet21.or(bitSet6);
        bitSet21.set(58);
        bitSet21.or(bitSet20);
        BitSet bitSet22 = new BitSet(256);
        IPv6reference = bitSet22;
        bitSet22.set(91);
        bitSet22.or(bitSet21);
        bitSet22.set(93);
        BitSet bitSet23 = new BitSet(256);
        toplabel = bitSet23;
        bitSet23.or(bitSet9);
        bitSet23.set(45);
        domainlabel = bitSet23;
        BitSet bitSet24 = new BitSet(256);
        hostname = bitSet24;
        bitSet24.or(bitSet23);
        bitSet24.set(46);
        BitSet bitSet25 = new BitSet(256);
        host = bitSet25;
        bitSet25.or(bitSet24);
        bitSet25.or(bitSet22);
        BitSet bitSet26 = new BitSet(256);
        hostport = bitSet26;
        bitSet26.or(bitSet25);
        bitSet26.set(58);
        bitSet26.or(bitSet19);
        BitSet bitSet27 = new BitSet(256);
        userinfo = bitSet27;
        bitSet27.or(bitSet8);
        bitSet27.or(bitSet5);
        bitSet27.set(59);
        bitSet27.set(58);
        bitSet27.set(38);
        bitSet27.set(61);
        bitSet27.set(43);
        bitSet27.set(36);
        bitSet27.set(44);
        BitSet bitSet28 = new BitSet(256);
        within_userinfo = bitSet28;
        bitSet28.or(bitSet27);
        bitSet28.clear(59);
        bitSet28.clear(58);
        bitSet28.clear(64);
        bitSet28.clear(63);
        bitSet28.clear(47);
        BitSet bitSet29 = new BitSet(256);
        server = bitSet29;
        bitSet29.or(bitSet27);
        bitSet29.set(64);
        bitSet29.or(bitSet26);
        BitSet bitSet30 = new BitSet(256);
        reg_name = bitSet30;
        bitSet30.or(bitSet8);
        bitSet30.or(bitSet5);
        bitSet30.set(36);
        bitSet30.set(44);
        bitSet30.set(59);
        bitSet30.set(58);
        bitSet30.set(64);
        bitSet30.set(38);
        bitSet30.set(61);
        bitSet30.set(43);
        BitSet bitSet31 = new BitSet(256);
        authority = bitSet31;
        bitSet31.or(bitSet29);
        bitSet31.or(bitSet30);
        BitSet bitSet32 = new BitSet(256);
        scheme = bitSet32;
        bitSet32.or(alpha);
        bitSet32.or(bitSet19);
        bitSet32.set(43);
        bitSet32.set(45);
        bitSet32.set(46);
        BitSet bitSet33 = new BitSet(256);
        rel_segment = bitSet33;
        bitSet33.or(bitSet8);
        bitSet33.or(bitSet5);
        bitSet33.set(59);
        bitSet33.set(64);
        bitSet33.set(38);
        bitSet33.set(61);
        bitSet33.set(43);
        bitSet33.set(36);
        bitSet33.set(44);
        BitSet bitSet34 = new BitSet(256);
        rel_path = bitSet34;
        bitSet34.or(bitSet33);
        bitSet34.or(bitSet15);
        BitSet bitSet35 = new BitSet(256);
        net_path = bitSet35;
        bitSet35.set(47);
        bitSet35.or(bitSet31);
        bitSet35.or(bitSet15);
        BitSet bitSet36 = new BitSet(256);
        hier_part = bitSet36;
        bitSet36.or(bitSet35);
        bitSet36.or(bitSet15);
        bitSet36.or(bitSet11);
        BitSet bitSet37 = new BitSet(256);
        relativeURI = bitSet37;
        bitSet37.or(bitSet35);
        bitSet37.or(bitSet15);
        bitSet37.or(bitSet34);
        bitSet37.or(bitSet11);
        BitSet bitSet38 = new BitSet(256);
        absoluteURI = bitSet38;
        bitSet38.or(bitSet32);
        bitSet38.set(58);
        bitSet38.or(bitSet36);
        bitSet38.or(bitSet17);
        BitSet bitSet39 = new BitSet(256);
        URI_reference = bitSet39;
        bitSet39.or(bitSet38);
        bitSet39.or(bitSet37);
        bitSet39.set(35);
        bitSet39.or(bitSet11);
        control = new BitSet(256);
        for (int i16 = 0; i16 <= 31; i16++) {
            control.set(i16);
        }
        control.set(127);
        BitSet bitSet40 = new BitSet(256);
        space = bitSet40;
        bitSet40.set(32);
        BitSet bitSet41 = new BitSet(256);
        delims = bitSet41;
        bitSet41.set(60);
        bitSet41.set(62);
        bitSet41.set(35);
        bitSet41.set(37);
        bitSet41.set(34);
        BitSet bitSet42 = new BitSet(256);
        unwise = bitSet42;
        bitSet42.set(123);
        bitSet42.set(125);
        bitSet42.set(InterfaceC32369r.f125218l0);
        bitSet42.set(92);
        bitSet42.set(94);
        bitSet42.set(91);
        bitSet42.set(93);
        bitSet42.set(96);
        BitSet bitSet43 = new BitSet(256);
        disallowed_rel_path = bitSet43;
        BitSet bitSet44 = uric;
        bitSet43.or(bitSet44);
        BitSet bitSet45 = rel_path;
        bitSet43.andNot(bitSet45);
        BitSet bitSet46 = new BitSet(256);
        disallowed_opaque_part = bitSet46;
        bitSet46.or(bitSet44);
        BitSet bitSet47 = opaque_part;
        bitSet46.andNot(bitSet47);
        BitSet bitSet48 = new BitSet(256);
        allowed_authority = bitSet48;
        bitSet48.or(authority);
        bitSet48.clear(37);
        BitSet bitSet49 = new BitSet(256);
        allowed_opaque_part = bitSet49;
        bitSet49.or(bitSet47);
        bitSet49.clear(37);
        BitSet bitSet50 = new BitSet(256);
        allowed_reg_name = bitSet50;
        BitSet bitSet51 = reg_name;
        bitSet50.or(bitSet51);
        bitSet50.clear(37);
        BitSet bitSet52 = new BitSet(256);
        allowed_userinfo = bitSet52;
        bitSet52.or(userinfo);
        bitSet52.clear(37);
        BitSet bitSet53 = new BitSet(256);
        allowed_within_userinfo = bitSet53;
        bitSet53.or(within_userinfo);
        bitSet53.clear(37);
        BitSet bitSet54 = new BitSet(256);
        allowed_IPv6reference = bitSet54;
        bitSet54.or(IPv6reference);
        bitSet54.clear(91);
        bitSet54.clear(93);
        BitSet bitSet55 = new BitSet(256);
        allowed_host = bitSet55;
        bitSet55.or(hostname);
        bitSet55.or(bitSet54);
        BitSet bitSet56 = new BitSet(256);
        allowed_within_authority = bitSet56;
        bitSet56.or(server);
        bitSet56.or(bitSet51);
        bitSet56.clear(59);
        bitSet56.clear(58);
        bitSet56.clear(64);
        bitSet56.clear(63);
        bitSet56.clear(47);
        BitSet bitSet57 = new BitSet(256);
        allowed_abs_path = bitSet57;
        BitSet bitSet58 = abs_path;
        bitSet57.or(bitSet58);
        bitSet57.andNot(percent);
        bitSet57.clear(43);
        BitSet bitSet59 = new BitSet(256);
        allowed_rel_path = bitSet59;
        bitSet59.or(bitSet45);
        bitSet59.clear(37);
        bitSet59.clear(43);
        BitSet bitSet60 = new BitSet(256);
        allowed_within_path = bitSet60;
        bitSet60.or(bitSet58);
        bitSet60.clear(47);
        bitSet60.clear(59);
        bitSet60.clear(61);
        bitSet60.clear(63);
        BitSet bitSet61 = new BitSet(256);
        allowed_query = bitSet61;
        bitSet61.or(bitSet44);
        bitSet61.clear(37);
        BitSet bitSet62 = new BitSet(256);
        allowed_within_query = bitSet62;
        bitSet62.or(bitSet61);
        bitSet62.andNot(reserved);
        BitSet bitSet63 = new BitSet(256);
        allowed_fragment = bitSet63;
        bitSet63.or(bitSet44);
        bitSet63.clear(37);
    }

    public static String decode(String str, String str2) throws URIException {
        if (str != null) {
            try {
                return EncodingUtil.getString(URLCodec.decodeUrl(EncodingUtil.getAsciiBytes(str)), str2);
            } catch (DecoderException e11) {
                throw new URIException(e11.getMessage());
            }
        }
        throw new IllegalArgumentException("Component array of chars may not be null");
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public String getAboveHierPath() throws URIException {
        char[] rawAboveHierPath = getRawAboveHierPath();
        if (rawAboveHierPath == null) {
            return null;
        }
        return decode(rawAboveHierPath, getProtocolCharset());
    }

    public String getCurrentHierPath() throws URIException {
        char[] rawCurrentHierPath = getRawCurrentHierPath();
        if (rawCurrentHierPath == null) {
            return null;
        }
        return decode(rawCurrentHierPath, getProtocolCharset());
    }

    public String getEscapedAboveHierPath() throws URIException {
        char[] rawAboveHierPath = getRawAboveHierPath();
        if (rawAboveHierPath == null) {
            return null;
        }
        return new String(rawAboveHierPath);
    }

    public String getEscapedCurrentHierPath() throws URIException {
        char[] rawCurrentHierPath = getRawCurrentHierPath();
        if (rawCurrentHierPath == null) {
            return null;
        }
        return new String(rawCurrentHierPath);
    }

    public String getEscapedName() {
        char[] rawName = getRawName();
        if (rawName == null) {
            return null;
        }
        return new String(rawName);
    }

    public String getEscapedPath() {
        char[] rawPath = getRawPath();
        if (rawPath == null) {
            return null;
        }
        return new String(rawPath);
    }

    public String getEscapedPathQuery() {
        char[] rawPathQuery = getRawPathQuery();
        if (rawPathQuery == null) {
            return null;
        }
        return new String(rawPathQuery);
    }

    public String getEscapedURIReference() {
        char[] rawURIReference = getRawURIReference();
        if (rawURIReference == null) {
            return null;
        }
        return new String(rawURIReference);
    }

    public String getName() throws URIException {
        if (getRawName() == null) {
            return null;
        }
        return decode(getRawName(), getProtocolCharset());
    }

    public String getPath() throws URIException {
        char[] rawPath = getRawPath();
        if (rawPath == null) {
            return null;
        }
        return decode(rawPath, getProtocolCharset());
    }

    public String getPathQuery() throws URIException {
        char[] rawPathQuery = getRawPathQuery();
        if (rawPathQuery == null) {
            return null;
        }
        return decode(rawPathQuery, getProtocolCharset());
    }

    public char[] getRawAboveHierPath() throws URIException {
        char[] rawCurrentHierPath = getRawCurrentHierPath();
        if (rawCurrentHierPath == null) {
            return null;
        }
        return getRawCurrentHierPath(rawCurrentHierPath);
    }

    public String getURIReference() throws URIException {
        char[] rawURIReference = getRawURIReference();
        if (rawURIReference == null) {
            return null;
        }
        return decode(rawURIReference, getProtocolCharset());
    }

    public String toString() {
        return getEscapedURI();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof URI)) {
            return false;
        }
        URI uri = (URI) obj;
        return equals(this._scheme, uri._scheme) && equals(this._opaque, uri._opaque) && equals(this._authority, uri._authority) && equals(this._path, uri._path) && equals(this._query, uri._query) && equals(this._fragment, uri._fragment);
    }

    public char[] getRawCurrentHierPath() throws URIException {
        char[] cArr = this._path;
        if (cArr == null) {
            return null;
        }
        return getRawCurrentHierPath(cArr);
    }

    public int indexFirstOf(char[] cArr, char c11) {
        return indexFirstOf(cArr, c11, 0);
    }

    public int indexFirstOf(char[] cArr, char c11, int i11) {
        if (cArr != null && cArr.length != 0) {
            if (i11 < 0) {
                i11 = 0;
            } else if (i11 > cArr.length) {
                return -1;
            }
            while (i11 < cArr.length) {
                if (cArr[i11] == c11) {
                    return i11;
                }
                i11++;
            }
        }
        return -1;
    }

    public URI(String str, boolean z11, String str2) throws URIException, NullPointerException {
        this.hash = 0;
        this._uri = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        this.protocolCharset = str2;
        parseUriReference(str, z11);
    }

    public void normalize() throws URIException {
        if (isAbsPath()) {
            this._path = normalize(this._path);
            setURI();
        }
    }

    public URI(String str, boolean z11) throws URIException, NullPointerException {
        this.hash = 0;
        this._uri = null;
        this.protocolCharset = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        parseUriReference(str, z11);
    }

    public URI(char[] cArr, String str) throws URIException, NullPointerException {
        this.hash = 0;
        this._uri = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        this.protocolCharset = str;
        parseUriReference(new String(cArr), true);
    }

    public URI(char[] cArr) throws URIException, NullPointerException {
        this.hash = 0;
        this._uri = null;
        this.protocolCharset = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        parseUriReference(new String(cArr), true);
    }

    public URI(String str, String str2) throws URIException {
        this.hash = 0;
        this._uri = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        this.protocolCharset = str2;
        parseUriReference(str, false);
    }

    public URI(String str) throws URIException {
        this.hash = 0;
        this._uri = null;
        this.protocolCharset = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        parseUriReference(str, false);
    }

    public URI(String str, String str2, String str3) throws URIException {
        this.hash = 0;
        this._uri = null;
        this.protocolCharset = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        if (str != null) {
            char[] charArray = str.toLowerCase().toCharArray();
            if (validate(charArray, scheme)) {
                this._scheme = charArray;
                this._opaque = encode(str2, allowed_opaque_part, getProtocolCharset());
                this._is_opaque_part = true;
                this._fragment = str3 != null ? str3.toCharArray() : null;
                setURI();
                return;
            }
            throw new URIException(1, "incorrect scheme");
        }
        throw new URIException(1, "scheme required");
    }

    public URI(String str, String str2, String str3, String str4, String str5) throws URIException {
        this.hash = 0;
        this._uri = null;
        this.protocolCharset = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null) {
            stringBuffer.append(str);
            stringBuffer.append(':');
        }
        if (str2 != null) {
            stringBuffer.append("//");
            stringBuffer.append(str2);
        }
        if (str3 != null) {
            if ((str == null && str2 == null) || str3.startsWith("/")) {
                stringBuffer.append(str3);
            } else {
                throw new URIException(1, "abs_path requested");
            }
        }
        if (str4 != null) {
            stringBuffer.append('?');
            stringBuffer.append(str4);
        }
        if (str5 != null) {
            stringBuffer.append('#');
            stringBuffer.append(str5);
        }
        parseUriReference(stringBuffer.toString(), false);
    }

    public URI(String str, String str2, String str3, int i11) throws URIException {
        this(str, str2, str3, i11, null, null, null);
    }

    public URI(String str, String str2, String str3, int i11, String str4) throws URIException {
        this(str, str2, str3, i11, str4, null, null);
    }

    public URI(String str, String str2, String str3, int i11, String str4, String str5) throws URIException {
        this(str, str2, str3, i11, str4, str5, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public URI(String str, String str2, String str3, int i11, String str4, String str5, String str6) throws URIException {
        String string;
        String string2;
        if (str3 == null) {
            string2 = null;
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            String string3 = "";
            if (str2 != null) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(str2);
                stringBuffer2.append('@');
                string = stringBuffer2.toString();
            } else {
                string = "";
            }
            stringBuffer.append(string);
            stringBuffer.append(str3);
            if (i11 != -1) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(Constants.COLON_SEPARATOR);
                stringBuffer3.append(i11);
                string3 = stringBuffer3.toString();
            }
            stringBuffer.append(string3);
            string2 = stringBuffer.toString();
        }
        this(str, string2, str4, str5, str6);
    }

    public URI(String str, String str2, String str3, String str4) throws URIException {
        this(str, str2, str3, (String) null, str4);
    }

    public URI(URI uri, String str) throws URIException {
        this(uri, new URI(str));
    }

    public URI(URI uri, String str, boolean z11) throws URIException {
        this(uri, new URI(str, z11));
    }

    public URI(URI uri, URI uri2) throws URIException {
        this.hash = 0;
        this._uri = null;
        this.protocolCharset = null;
        this._scheme = null;
        this._opaque = null;
        this._authority = null;
        this._userinfo = null;
        this._host = null;
        this._port = -1;
        this._path = null;
        this._query = null;
        this._fragment = null;
        char[] cArr = uri._scheme;
        if (cArr != null) {
            if (cArr != null) {
                this._scheme = cArr;
                this._authority = uri._authority;
                this._is_net_path = uri._is_net_path;
            }
            boolean z11 = uri._is_opaque_part;
            if (!z11 && !uri2._is_opaque_part) {
                boolean zEquals = Arrays.equals(uri._scheme, uri2._scheme);
                char[] cArr2 = uri2._scheme;
                if (cArr2 != null && (!zEquals || uri2._authority != null)) {
                    this._scheme = cArr2;
                    this._is_net_path = uri2._is_net_path;
                    this._authority = uri2._authority;
                    boolean z12 = uri2._is_server;
                    if (z12) {
                        this._is_server = z12;
                        this._userinfo = uri2._userinfo;
                        this._host = uri2._host;
                        this._port = uri2._port;
                    } else {
                        boolean z13 = uri2._is_reg_name;
                        if (z13) {
                            this._is_reg_name = z13;
                        }
                    }
                    this._is_abs_path = uri2._is_abs_path;
                    this._is_rel_path = uri2._is_rel_path;
                    this._path = uri2._path;
                } else {
                    char[] cArr3 = uri._authority;
                    if (cArr3 != null && cArr2 == null) {
                        this._is_net_path = uri._is_net_path;
                        this._authority = cArr3;
                        boolean z14 = uri._is_server;
                        if (z14) {
                            this._is_server = z14;
                            this._userinfo = uri._userinfo;
                            this._host = uri._host;
                            this._port = uri._port;
                        } else {
                            boolean z15 = uri._is_reg_name;
                            if (z15) {
                                this._is_reg_name = z15;
                            }
                        }
                    }
                }
                char[] cArr4 = uri2._authority;
                if (cArr4 != null) {
                    this._is_net_path = uri2._is_net_path;
                    this._authority = cArr4;
                    boolean z16 = uri2._is_server;
                    if (z16) {
                        this._is_server = z16;
                        this._userinfo = uri2._userinfo;
                        this._host = uri2._host;
                        this._port = uri2._port;
                    } else {
                        boolean z17 = uri2._is_reg_name;
                        if (z17) {
                            this._is_reg_name = z17;
                        }
                    }
                    this._is_abs_path = uri2._is_abs_path;
                    this._is_rel_path = uri2._is_rel_path;
                    this._path = uri2._path;
                }
                if (uri2._authority == null && (uri2._scheme == null || zEquals)) {
                    char[] cArr5 = uri2._path;
                    if ((cArr5 == null || cArr5.length == 0) && uri2._query == null) {
                        this._path = uri._path;
                        this._query = uri._query;
                    } else {
                        this._path = resolvePath(uri._path, cArr5);
                    }
                }
                char[] cArr6 = uri2._query;
                if (cArr6 != null) {
                    this._query = cArr6;
                }
                char[] cArr7 = uri2._fragment;
                if (cArr7 != null) {
                    this._fragment = cArr7;
                }
                setURI();
                parseUriReference(new String(this._uri), true);
                return;
            }
            this._scheme = uri._scheme;
            this._is_opaque_part = z11 || uri2._is_opaque_part;
            this._opaque = uri2._opaque;
            this._fragment = uri2._fragment;
            setURI();
            return;
        }
        throw new URIException(1, "base URI required");
    }
}
