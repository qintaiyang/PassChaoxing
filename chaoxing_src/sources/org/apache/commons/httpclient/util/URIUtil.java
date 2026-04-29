package org.apache.commons.httpclient.util;

import java.util.BitSet;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.net.URLCodec;
import org.apache.commons.httpclient.URI;
import org.apache.commons.httpclient.URIException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class URIUtil {
    protected static final BitSet empty = new BitSet(1);

    public static String decode(String str) throws URIException {
        try {
            return EncodingUtil.getString(URLCodec.decodeUrl(EncodingUtil.getAsciiBytes(str)), URI.getDefaultProtocolCharset());
        } catch (DecoderException e11) {
            throw new URIException(e11.getMessage());
        }
    }

    public static String encode(String str, BitSet bitSet) throws URIException {
        return encode(str, bitSet, URI.getDefaultProtocolCharset());
    }

    public static String encodeAll(String str) throws URIException {
        return encodeAll(str, URI.getDefaultProtocolCharset());
    }

    public static String encodePath(String str) throws URIException {
        return encodePath(str, URI.getDefaultProtocolCharset());
    }

    public static String encodePathQuery(String str) throws URIException {
        return encodePathQuery(str, URI.getDefaultProtocolCharset());
    }

    public static String encodeQuery(String str) throws URIException {
        return encodeQuery(str, URI.getDefaultProtocolCharset());
    }

    public static String encodeWithinAuthority(String str) throws URIException {
        return encodeWithinAuthority(str, URI.getDefaultProtocolCharset());
    }

    public static String encodeWithinPath(String str) throws URIException {
        return encodeWithinPath(str, URI.getDefaultProtocolCharset());
    }

    public static String encodeWithinQuery(String str) throws URIException {
        return encodeWithinQuery(str, URI.getDefaultProtocolCharset());
    }

    public static String getQuery(String str) {
        if (str != null && str.length() != 0) {
            int iIndexOf = str.indexOf("//");
            int i11 = 0;
            if (iIndexOf >= 0 && str.lastIndexOf("/", iIndexOf - 1) < 0) {
                i11 = iIndexOf + 2;
            }
            int iIndexOf2 = str.indexOf("/", i11);
            int length = str.length();
            int iIndexOf3 = str.indexOf("?", iIndexOf2);
            if (iIndexOf3 >= 0) {
                int i12 = iIndexOf3 + 1;
                if (str.lastIndexOf("#") > i12) {
                    length = str.lastIndexOf("#");
                }
                if (i12 >= 0 && i12 != length) {
                    return str.substring(i12, length);
                }
            }
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Coder extends URI {
        public static String replace(String str, char[] cArr, char[] cArr2) {
            for (int length = cArr.length; length > 0; length--) {
                str = replace(str, cArr[length], cArr2[length]);
            }
            return str;
        }

        public static boolean verifyEscaped(char[] cArr) {
            int i11 = 0;
            while (i11 < cArr.length) {
                char c11 = cArr[i11];
                if (c11 > 128) {
                    return false;
                }
                if (c11 == '%') {
                    if (Character.digit(cArr[i11 + 1], 16) != -1) {
                        i11 += 2;
                        if (Character.digit(cArr[i11], 16) == -1) {
                        }
                    }
                    return false;
                }
                i11++;
            }
            return true;
        }

        public static String decode(char[] cArr, String str) throws URIException {
            return URI.decode(cArr, str);
        }

        public static char[] encode(String str, BitSet bitSet, String str2) throws URIException {
            return URI.encode(str, bitSet, str2);
        }

        public static String replace(String str, char c11, char c12) {
            StringBuffer stringBuffer = new StringBuffer(str.length());
            int i11 = 0;
            while (true) {
                int iIndexOf = str.indexOf(c11);
                if (iIndexOf >= 0) {
                    stringBuffer.append(str.substring(0, iIndexOf));
                    stringBuffer.append(c12);
                } else {
                    stringBuffer.append(str.substring(i11));
                }
                if (iIndexOf < 0) {
                    return stringBuffer.toString();
                }
                i11 = iIndexOf;
            }
        }
    }

    public static String encode(String str, BitSet bitSet, String str2) throws URIException {
        return EncodingUtil.getAsciiString(URLCodec.encodeUrl(bitSet, EncodingUtil.getBytes(str, str2)));
    }

    public static String encodeAll(String str, String str2) throws URIException {
        return encode(str, empty, str2);
    }

    public static String encodePath(String str, String str2) throws URIException {
        return encode(str, URI.allowed_abs_path, str2);
    }

    public static String encodePathQuery(String str, String str2) throws URIException {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0) {
            return encode(str, URI.allowed_abs_path, str2);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(encode(str.substring(0, iIndexOf), URI.allowed_abs_path, str2));
        stringBuffer.append('?');
        stringBuffer.append(encode(str.substring(iIndexOf + 1), URI.allowed_query, str2));
        return stringBuffer.toString();
    }

    public static String encodeQuery(String str, String str2) throws URIException {
        return encode(str, URI.allowed_query, str2);
    }

    public static String encodeWithinAuthority(String str, String str2) throws URIException {
        return encode(str, URI.allowed_within_authority, str2);
    }

    public static String encodeWithinPath(String str, String str2) throws URIException {
        return encode(str, URI.allowed_within_path, str2);
    }

    public static String encodeWithinQuery(String str, String str2) throws URIException {
        return encode(str, URI.allowed_within_query, str2);
    }

    public static String getFromPath(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf("//");
        int i11 = 0;
        if (iIndexOf >= 0 && str.lastIndexOf("/", iIndexOf - 1) < 0) {
            i11 = iIndexOf + 2;
        }
        int iIndexOf2 = str.indexOf("/", i11);
        return iIndexOf2 < 0 ? iIndexOf >= 0 ? "/" : str : str.substring(iIndexOf2);
    }

    public static String getName(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        String path = getPath(str);
        int iLastIndexOf = path.lastIndexOf("/");
        return iLastIndexOf >= 0 ? path.substring(iLastIndexOf + 1, path.length()) : path;
    }

    public static String getPath(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf("//");
        int i11 = 0;
        if (iIndexOf >= 0 && str.lastIndexOf("/", iIndexOf - 1) < 0) {
            i11 = iIndexOf + 2;
        }
        int iIndexOf2 = str.indexOf("/", i11);
        int length = str.length();
        if (str.indexOf(63, iIndexOf2) != -1) {
            length = str.indexOf(63, iIndexOf2);
        }
        if (str.lastIndexOf("#") > iIndexOf2 && str.lastIndexOf("#") < length) {
            length = str.lastIndexOf("#");
        }
        return iIndexOf2 < 0 ? iIndexOf >= 0 ? "/" : str : str.substring(iIndexOf2, length);
    }

    public static String getPathQuery(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf("//");
        int i11 = 0;
        if (iIndexOf >= 0 && str.lastIndexOf("/", iIndexOf - 1) < 0) {
            i11 = iIndexOf + 2;
        }
        int iIndexOf2 = str.indexOf("/", i11);
        int length = str.length();
        if (str.lastIndexOf("#") > iIndexOf2) {
            length = str.lastIndexOf("#");
        }
        return iIndexOf2 < 0 ? iIndexOf >= 0 ? "/" : str : str.substring(iIndexOf2, length);
    }

    public static String decode(String str, String str2) throws URIException {
        return Coder.decode(str.toCharArray(), str2);
    }
}
