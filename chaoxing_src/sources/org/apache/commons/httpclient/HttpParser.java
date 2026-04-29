package org.apache.commons.httpclient;

import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.ext.latex.C34207e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import org.apache.commons.httpclient.util.EncodingUtil;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpParser {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$HttpParser;

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
    
        if (r1 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        r0.add(new org.apache.commons.httpclient.Header(r1, r2.toString()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a3, code lost:
    
        return (org.apache.commons.httpclient.Header[]) r0.toArray(new org.apache.commons.httpclient.Header[r0.size()]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Header[] parseHeaders(InputStream inputStream, String str) throws IOException {
        LOG.trace("enter HeaderParser.parseHeaders(InputStream, String)");
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        StringBuffer stringBuffer = null;
        while (true) {
            String line = readLine(inputStream, str);
            if (line == null || line.trim().length() < 1) {
                break;
            }
            if (line.charAt(0) != ' ' && line.charAt(0) != '\t') {
                if (str2 != null) {
                    arrayList.add(new Header(str2, stringBuffer.toString()));
                }
                int iIndexOf = line.indexOf(Constants.COLON_SEPARATOR);
                if (iIndexOf < 0) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Unable to parse header: ");
                    stringBuffer2.append(line);
                    throw new ProtocolException(stringBuffer2.toString());
                }
                String strTrim = line.substring(0, iIndexOf).trim();
                StringBuffer stringBuffer3 = new StringBuffer(line.substring(iIndexOf + 1).trim());
                str2 = strTrim;
                stringBuffer = stringBuffer3;
            } else if (stringBuffer != null) {
                stringBuffer.append(C34207e.f129636e);
                stringBuffer.append(line.trim());
            }
        }
    }

    public static String readLine(InputStream inputStream, String str) throws IOException {
        String string;
        LOG.trace("enter HttpParser.readLine(InputStream, String)");
        byte[] rawLine = readRawLine(inputStream);
        if (rawLine == null) {
            return null;
        }
        int length = rawLine.length;
        int i11 = (length <= 0 || rawLine[length + (-1)] != 10) ? 0 : (length <= 1 || rawLine[length + (-2)] != 13) ? 1 : 2;
        String string2 = EncodingUtil.getString(rawLine, 0, length - i11, str);
        if (Wire.HEADER_WIRE.enabled()) {
            if (i11 == 2) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(string2);
                stringBuffer.append("\r\n");
                string = stringBuffer.toString();
            } else if (i11 == 1) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(string2);
                stringBuffer2.append("\n");
                string = stringBuffer2.toString();
            } else {
                string = string2;
            }
            Wire.HEADER_WIRE.input(string);
        }
        return string2;
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$HttpParser;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.HttpParser");
            class$org$apache$commons$httpclient$HttpParser = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public static byte[] readRawLine(InputStream inputStream) throws IOException {
        int i11;
        LOG.trace("enter HttpParser.readRawLine()");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        do {
            i11 = inputStream.read();
            if (i11 < 0) {
                break;
            }
            byteArrayOutputStream.write(i11);
        } while (i11 != 10);
        if (byteArrayOutputStream.size() == 0) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private HttpParser() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public static String readLine(InputStream inputStream) throws IOException {
        LOG.trace("enter HttpParser.readLine(InputStream)");
        return readLine(inputStream, "US-ASCII");
    }

    public static Header[] parseHeaders(InputStream inputStream) throws IOException {
        LOG.trace("enter HeaderParser.parseHeaders(InputStream, String)");
        return parseHeaders(inputStream, "US-ASCII");
    }
}
