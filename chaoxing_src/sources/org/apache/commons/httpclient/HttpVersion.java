package org.apache.commons.httpclient;

import com.alibaba.android.arouter.utils.C3734b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpVersion implements Comparable {
    public static final HttpVersion HTTP_0_9 = new HttpVersion(0, 9);
    public static final HttpVersion HTTP_1_0 = new HttpVersion(1, 0);
    public static final HttpVersion HTTP_1_1 = new HttpVersion(1, 1);
    private int major;
    private int minor;

    public int compareTo(HttpVersion httpVersion) {
        if (httpVersion == null) {
            throw new IllegalArgumentException("Version parameter may not be null");
        }
        int major = getMajor() - httpVersion.getMajor();
        return major == 0 ? getMinor() - httpVersion.getMinor() : major;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HttpVersion) {
            return equals((HttpVersion) obj);
        }
        return false;
    }

    public static HttpVersion parse(String str) throws ProtocolException {
        if (str == null) {
            throw new IllegalArgumentException("String may not be null");
        }
        if (!str.startsWith("HTTP/")) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid HTTP version string: ");
            stringBuffer.append(str);
            throw new ProtocolException(stringBuffer.toString());
        }
        int iIndexOf = str.indexOf(C3734b.f7400h, 5);
        if (iIndexOf == -1) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Invalid HTTP version number: ");
            stringBuffer2.append(str);
            throw new ProtocolException(stringBuffer2.toString());
        }
        try {
            try {
                return new HttpVersion(Integer.parseInt(str.substring(5, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1, str.length())));
            } catch (NumberFormatException unused) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("Invalid HTTP minor version number: ");
                stringBuffer3.append(str);
                throw new ProtocolException(stringBuffer3.toString());
            }
        } catch (NumberFormatException unused2) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("Invalid HTTP major version number: ");
            stringBuffer4.append(str);
            throw new ProtocolException(stringBuffer4.toString());
        }
    }

    public int getMajor() {
        return this.major;
    }

    public int getMinor() {
        return this.minor;
    }

    public int hashCode() {
        return (this.major * 100000) + this.minor;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("HTTP/");
        stringBuffer.append(this.major);
        stringBuffer.append('.');
        stringBuffer.append(this.minor);
        return stringBuffer.toString();
    }

    public HttpVersion(int i11, int i12) {
        this.major = 0;
        this.minor = 0;
        if (i11 >= 0) {
            this.major = i11;
            if (i12 >= 0) {
                this.minor = i12;
                return;
            }
            throw new IllegalArgumentException("HTTP minor version number may not be negative");
        }
        throw new IllegalArgumentException("HTTP major version number may not be negative");
    }

    public boolean equals(HttpVersion httpVersion) {
        return compareTo(httpVersion) == 0;
    }

    public boolean greaterEquals(HttpVersion httpVersion) {
        if (compareTo(httpVersion) >= 0) {
            return true;
        }
        return false;
    }

    public boolean lessEquals(HttpVersion httpVersion) {
        if (compareTo(httpVersion) <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return compareTo((HttpVersion) obj);
    }
}
