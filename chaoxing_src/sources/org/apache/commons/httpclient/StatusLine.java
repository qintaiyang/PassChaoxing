package org.apache.commons.httpclient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class StatusLine {
    private final String httpVersion;
    private final String reasonPhrase;
    private final int statusCode;
    private final String statusLine;

    public static boolean startsWithHTTP(String str) {
        int i11 = 0;
        while (Character.isWhitespace(str.charAt(i11))) {
            try {
                i11++;
            } catch (StringIndexOutOfBoundsException unused) {
                return false;
            }
        }
        return org.apache.http.HttpVersion.HTTP.equals(str.substring(i11, i11 + 4));
    }

    public StatusLine(String str) throws HttpException {
        int length = str.length();
        int i11 = 0;
        int i12 = 0;
        while (Character.isWhitespace(str.charAt(i11))) {
            try {
                i11++;
                i12++;
            } catch (StringIndexOutOfBoundsException unused) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Status-Line '");
                stringBuffer.append(str);
                stringBuffer.append("' is not valid");
                throw new HttpException(stringBuffer.toString());
            }
        }
        int i13 = i11 + 4;
        if (!org.apache.http.HttpVersion.HTTP.equals(str.substring(i11, i13))) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Status-Line '");
            stringBuffer2.append(str);
            stringBuffer2.append("' does not start with HTTP");
            throw new HttpException(stringBuffer2.toString());
        }
        int iIndexOf = str.indexOf(" ", i13);
        if (iIndexOf <= 0) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Unable to parse HTTP-Version from the status line: '");
            stringBuffer3.append(str);
            stringBuffer3.append("'");
            throw new ProtocolException(stringBuffer3.toString());
        }
        this.httpVersion = str.substring(i12, iIndexOf).toUpperCase();
        while (str.charAt(iIndexOf) == ' ') {
            iIndexOf++;
        }
        int iIndexOf2 = str.indexOf(" ", iIndexOf);
        iIndexOf2 = iIndexOf2 < 0 ? length : iIndexOf2;
        try {
            this.statusCode = Integer.parseInt(str.substring(iIndexOf, iIndexOf2));
            int i14 = iIndexOf2 + 1;
            if (i14 < length) {
                this.reasonPhrase = str.substring(i14).trim();
            } else {
                this.reasonPhrase = "";
            }
            this.statusLine = str;
        } catch (NumberFormatException unused2) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("Unable to parse status code from status line: '");
            stringBuffer4.append(str);
            stringBuffer4.append("'");
            throw new ProtocolException(stringBuffer4.toString());
        }
    }

    public final String getHttpVersion() {
        return this.httpVersion;
    }

    public final String getReasonPhrase() {
        return this.reasonPhrase;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String toString() {
        return this.statusLine;
    }
}
