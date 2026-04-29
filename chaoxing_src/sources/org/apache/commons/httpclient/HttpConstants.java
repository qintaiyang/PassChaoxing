package org.apache.commons.httpclient;

import java.io.UnsupportedEncodingException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpConstants {
    public static final String DEFAULT_CONTENT_CHARSET = "ISO-8859-1";
    public static final String HTTP_ELEMENT_CHARSET = "US-ASCII";
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$HttpConstants;

    public static String getAsciiString(byte[] bArr, int i11, int i12) {
        if (bArr == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        try {
            return new String(bArr, i11, i12, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("HttpClient requires ASCII support");
        }
    }

    public static byte[] getContentBytes(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        if (str2 == null || str2.equals("")) {
            str2 = "ISO-8859-1";
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            if (LOG.isWarnEnabled()) {
                Log log = LOG;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Unsupported encoding: ");
                stringBuffer.append(str2);
                stringBuffer.append(". HTTP default encoding used");
                log.warn(stringBuffer.toString());
            }
            try {
                return str.getBytes("ISO-8859-1");
            } catch (UnsupportedEncodingException unused2) {
                Log log2 = LOG;
                if (log2.isWarnEnabled()) {
                    log2.warn("Unsupported encoding: ISO-8859-1. System encoding used");
                }
                return str.getBytes();
            }
        }
    }

    public static String getContentString(byte[] bArr, int i11, int i12, String str) {
        if (bArr == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        if (str == null || str.equals("")) {
            str = "ISO-8859-1";
        }
        try {
            return new String(bArr, i11, i12, str);
        } catch (UnsupportedEncodingException unused) {
            Log log = LOG;
            if (log.isWarnEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Unsupported encoding: ");
                stringBuffer.append(str);
                stringBuffer.append(". Default HTTP encoding used");
                log.warn(stringBuffer.toString());
            }
            try {
                return new String(bArr, i11, i12, "ISO-8859-1");
            } catch (UnsupportedEncodingException unused2) {
                Log log2 = LOG;
                if (log2.isWarnEnabled()) {
                    log2.warn("Unsupported encoding: ISO-8859-1. System encoding used");
                }
                return new String(bArr, i11, i12);
            }
        }
    }

    public static String getString(byte[] bArr, int i11, int i12) {
        if (bArr == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        try {
            return new String(bArr, i11, i12, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            Log log = LOG;
            if (log.isWarnEnabled()) {
                log.warn("Unsupported encoding: US-ASCII. System default encoding used");
            }
            return new String(bArr, i11, i12);
        }
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$HttpConstants;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.HttpConstants");
            class$org$apache$commons$httpclient$HttpConstants = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public static byte[] getAsciiBytes(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        try {
            return str.getBytes("US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("HttpClient requires ASCII support");
        }
    }

    public static byte[] getBytes(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        }
        try {
            return str.getBytes("US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            Log log = LOG;
            if (log.isWarnEnabled()) {
                log.warn("Unsupported encoding: US-ASCII. System default encoding used");
            }
            return str.getBytes();
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public static String getAsciiString(byte[] bArr) {
        return getAsciiString(bArr, 0, bArr.length);
    }

    public static String getString(byte[] bArr) {
        return getString(bArr, 0, bArr.length);
    }

    public static byte[] getContentBytes(String str) {
        return getContentBytes(str, null);
    }

    public static String getContentString(byte[] bArr, String str) {
        return getContentString(bArr, 0, bArr.length, str);
    }

    public static String getContentString(byte[] bArr, int i11, int i12) {
        return getContentString(bArr, i11, i12, null);
    }

    public static String getContentString(byte[] bArr) {
        return getContentString(bArr, null);
    }
}
