package org.apache.commons.httpclient.util;

import java.io.UnsupportedEncodingException;
import org.apache.commons.codec.net.URLCodec;
import org.apache.commons.httpclient.HttpClientError;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EncodingUtil {
    private static final String DEFAULT_CHARSET = "ISO-8859-1";
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$util$EncodingUtil;

    public static String getAsciiString(byte[] bArr, int i11, int i12) {
        if (bArr == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        try {
            return new String(bArr, i11, i12, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            throw new HttpClientError("HttpClient requires ASCII support");
        }
    }

    public static String getString(byte[] bArr, int i11, int i12, String str) {
        if (bArr == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("charset may not be null or empty");
        }
        try {
            return new String(bArr, i11, i12, str);
        } catch (UnsupportedEncodingException unused) {
            Log log = LOG;
            if (log.isWarnEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Unsupported encoding: ");
                stringBuffer.append(str);
                stringBuffer.append(". System encoding used");
                log.warn(stringBuffer.toString());
            }
            return new String(bArr, i11, i12);
        }
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$util$EncodingUtil;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.util.EncodingUtil");
            class$org$apache$commons$httpclient$util$EncodingUtil = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    private static String doFormUrlEncode(NameValuePair[] nameValuePairArr, String str) throws UnsupportedEncodingException {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < nameValuePairArr.length; i11++) {
            URLCodec uRLCodec = new URLCodec();
            NameValuePair nameValuePair = nameValuePairArr[i11];
            if (nameValuePair.getName() != null) {
                if (i11 > 0) {
                    stringBuffer.append("&");
                }
                stringBuffer.append(uRLCodec.encode(nameValuePair.getName(), str));
                stringBuffer.append("=");
                if (nameValuePair.getValue() != null) {
                    stringBuffer.append(uRLCodec.encode(nameValuePair.getValue(), str));
                }
            }
        }
        return stringBuffer.toString();
    }

    public static byte[] getAsciiBytes(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        try {
            return str.getBytes("US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            throw new HttpClientError("HttpClient requires ASCII support");
        }
    }

    public static byte[] getBytes(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("data may not be null");
        }
        if (str2 == null || str2.length() == 0) {
            throw new IllegalArgumentException("charset may not be null or empty");
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            if (LOG.isWarnEnabled()) {
                Log log = LOG;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Unsupported encoding: ");
                stringBuffer.append(str2);
                stringBuffer.append(". System encoding used.");
                log.warn(stringBuffer.toString());
            }
            return str.getBytes();
        }
    }

    private EncodingUtil() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public static String formUrlEncode(NameValuePair[] nameValuePairArr, String str) {
        try {
            return doFormUrlEncode(nameValuePairArr, str);
        } catch (UnsupportedEncodingException unused) {
            Log log = LOG;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Encoding not supported: ");
            stringBuffer.append(str);
            log.error(stringBuffer.toString());
            try {
                return doFormUrlEncode(nameValuePairArr, "ISO-8859-1");
            } catch (UnsupportedEncodingException unused2) {
                throw new HttpClientError("Encoding not supported: ISO-8859-1");
            }
        }
    }

    public static String getAsciiString(byte[] bArr) {
        return getAsciiString(bArr, 0, bArr.length);
    }

    public static String getString(byte[] bArr, String str) {
        return getString(bArr, 0, bArr.length, str);
    }
}
