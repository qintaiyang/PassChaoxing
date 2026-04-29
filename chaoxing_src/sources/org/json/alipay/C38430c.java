package org.json.alipay;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.json.alipay.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38430c {

    /* renamed from: a */
    public int f141332a;

    /* renamed from: b */
    public Reader f141333b;

    /* renamed from: c */
    public char f141334c;

    /* renamed from: d */
    public boolean f141335d;

    public C38430c(Reader reader) {
        this.f141333b = reader.markSupported() ? reader : new BufferedReader(reader);
        this.f141335d = false;
        this.f141332a = 0;
    }

    /* renamed from: a */
    private String m158133a(int i11) throws JSONException, IOException {
        if (i11 == 0) {
            return "";
        }
        char[] cArr = new char[i11];
        int i12 = 0;
        if (this.f141335d) {
            this.f141335d = false;
            cArr[0] = this.f141334c;
            i12 = 1;
        }
        while (i12 < i11) {
            try {
                int i13 = this.f141333b.read(cArr, i12, i11 - i12);
                if (i13 == -1) {
                    break;
                }
                i12 += i13;
            } catch (IOException e11) {
                throw new JSONException(e11);
            }
        }
        this.f141332a += i12;
        if (i12 < i11) {
            throw m158134a("Substring bounds error");
        }
        this.f141334c = cArr[i11 - 1];
        return new String(cArr);
    }

    public C38430c(String str) {
        this(new StringReader(str));
    }

    /* renamed from: a */
    public final JSONException m158134a(String str) {
        return new JSONException(str + toString());
    }

    /* renamed from: b */
    public final char m158136b() throws JSONException, IOException {
        if (this.f141335d) {
            this.f141335d = false;
            char c11 = this.f141334c;
            if (c11 != 0) {
                this.f141332a++;
            }
            return c11;
        }
        try {
            int i11 = this.f141333b.read();
            if (i11 <= 0) {
                this.f141334c = (char) 0;
                return (char) 0;
            }
            this.f141332a++;
            char c12 = (char) i11;
            this.f141334c = c12;
            return c12;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public final String toString() {
        return " at character " + this.f141332a;
    }

    /* renamed from: a */
    public final void m158135a() {
        int i11;
        if (this.f141335d || (i11 = this.f141332a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f141332a = i11 - 1;
        this.f141335d = true;
    }

    /* renamed from: c */
    public final char m158137c() {
        char cM158136b;
        char cM158136b2;
        char cM158136b3;
        while (true) {
            cM158136b = m158136b();
            if (cM158136b == '/') {
                char cM158136b4 = m158136b();
                if (cM158136b4 == '*') {
                    while (true) {
                        char cM158136b5 = m158136b();
                        if (cM158136b5 != 0) {
                            if (cM158136b5 == '*') {
                                if (m158136b() != '/') {
                                    m158135a();
                                }
                            }
                        } else {
                            throw m158134a("Unclosed comment");
                        }
                    }
                } else {
                    if (cM158136b4 != '/') {
                        m158135a();
                        return '/';
                    }
                    do {
                        cM158136b2 = m158136b();
                        if (cM158136b2 == '\n' || cM158136b2 == '\r') {
                            break;
                        }
                    } while (cM158136b2 != 0);
                }
            } else if (cM158136b == '#') {
                do {
                    cM158136b3 = m158136b();
                    if (cM158136b3 == '\n' || cM158136b3 == '\r') {
                        break;
                    }
                } while (cM158136b3 != 0);
            } else if (cM158136b == 0 || cM158136b > ' ') {
                break;
            }
        }
        return cM158136b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x014b, code lost:
    
        throw m158134a("Unterminated string");
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m158138d() {
        String strM158133a;
        char cM158137c = m158137c();
        if (cM158137c != '\"') {
            if (cM158137c != '[') {
                if (cM158137c != '{') {
                    if (cM158137c != '\'') {
                        if (cM158137c != '(') {
                            StringBuffer stringBuffer = new StringBuffer();
                            char cM158136b = cM158137c;
                            while (cM158136b >= ' ' && ",:]}/\\\"[{;=#".indexOf(cM158136b) < 0) {
                                stringBuffer.append(cM158136b);
                                cM158136b = m158136b();
                            }
                            m158135a();
                            String strTrim = stringBuffer.toString().trim();
                            if (!strTrim.equals("")) {
                                if (strTrim.equalsIgnoreCase(C40111a.f146200j)) {
                                    return Boolean.TRUE;
                                }
                                if (strTrim.equalsIgnoreCase("false")) {
                                    return Boolean.FALSE;
                                }
                                if (strTrim.equalsIgnoreCase("null")) {
                                    return C38429b.f141330a;
                                }
                                if ((cM158137c >= '0' && cM158137c <= '9') || cM158137c == '.' || cM158137c == '-' || cM158137c == '+') {
                                    if (cM158137c == '0') {
                                        try {
                                            if (strTrim.length() > 2 && (strTrim.charAt(1) == 'x' || strTrim.charAt(1) == 'X')) {
                                                return new Integer(Integer.parseInt(strTrim.substring(2), 16));
                                            }
                                            return new Integer(Integer.parseInt(strTrim, 8));
                                        } catch (Exception unused) {
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                return new Integer(strTrim);
                                            } catch (Exception unused2) {
                                                return new Long(strTrim);
                                            }
                                        } catch (Exception unused3) {
                                        }
                                    } catch (Exception unused4) {
                                        return new Double(strTrim);
                                    }
                                }
                                return strTrim;
                            }
                            throw m158134a("Missing value");
                        }
                    }
                } else {
                    m158135a();
                    return new C38429b(this);
                }
            }
            m158135a();
            return new C38428a(this);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (true) {
            char cM158136b2 = m158136b();
            if (cM158136b2 == 0 || cM158136b2 == '\n' || cM158136b2 == '\r') {
                break;
            }
            if (cM158136b2 != '\\') {
                if (cM158136b2 == cM158137c) {
                    return stringBuffer2.toString();
                }
            } else {
                cM158136b2 = m158136b();
                if (cM158136b2 != 'b') {
                    if (cM158136b2 != 'f') {
                        if (cM158136b2 != 'n') {
                            if (cM158136b2 != 'r') {
                                if (cM158136b2 != 'x') {
                                    if (cM158136b2 != 't') {
                                        if (cM158136b2 == 'u') {
                                            strM158133a = m158133a(4);
                                        }
                                    } else {
                                        cM158136b2 = '\t';
                                    }
                                } else {
                                    strM158133a = m158133a(2);
                                }
                                cM158136b2 = (char) Integer.parseInt(strM158133a, 16);
                            } else {
                                stringBuffer2.append('\r');
                            }
                        } else {
                            stringBuffer2.append('\n');
                        }
                    } else {
                        cM158136b2 = '\f';
                    }
                } else {
                    stringBuffer2.append('\b');
                }
            }
            stringBuffer2.append(cM158136b2);
        }
    }
}
