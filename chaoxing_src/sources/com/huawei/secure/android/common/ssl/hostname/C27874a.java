package com.huawei.secure.android.common.ssl.hostname;

import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.ssl.hostname.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27874a {

    /* renamed from: a */
    private final String f105386a;

    /* renamed from: b */
    private final int f105387b;

    /* renamed from: c */
    private int f105388c;

    /* renamed from: d */
    private int f105389d;

    /* renamed from: e */
    private int f105390e;

    /* renamed from: f */
    private int f105391f;

    /* renamed from: g */
    private char[] f105392g;

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.f105389d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.f105390e - r2);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m112746a() {
        int i11;
        int i12;
        char c11;
        int i13 = this.f105388c;
        this.f105389d = i13;
        this.f105390e = i13;
        while (true) {
            int i14 = this.f105388c;
            if (i14 >= this.f105387b) {
                char[] cArr = this.f105392g;
                int i15 = this.f105389d;
                return new String(cArr, i15, this.f105390e - i15);
            }
            char[] cArr2 = this.f105392g;
            char c12 = cArr2[i14];
            if (c12 == ' ') {
                int i16 = this.f105390e;
                this.f105391f = i16;
                this.f105388c = i14 + 1;
                this.f105390e = i16 + 1;
                cArr2[i16] = C34207e.f129636e;
                while (true) {
                    i11 = this.f105388c;
                    i12 = this.f105387b;
                    if (i11 >= i12) {
                        break;
                    }
                    char[] cArr3 = this.f105392g;
                    if (cArr3[i11] != ' ') {
                        break;
                    }
                    int i17 = this.f105390e;
                    this.f105390e = i17 + 1;
                    cArr3[i17] = C34207e.f129636e;
                    this.f105388c = i11 + 1;
                }
                if (i11 == i12 || (c11 = this.f105392g[i11]) == ',' || c11 == '+' || c11 == ';') {
                    break;
                }
            } else {
                if (c12 == ';') {
                    break;
                }
                if (c12 == '\\') {
                    int i18 = this.f105390e;
                    this.f105390e = i18 + 1;
                    cArr2[i18] = m112747b();
                    this.f105388c++;
                } else {
                    if (c12 == '+' || c12 == ',') {
                        break;
                    }
                    int i19 = this.f105390e;
                    this.f105390e = i19 + 1;
                    cArr2[i19] = c12;
                    this.f105388c = i14 + 1;
                }
            }
        }
        char[] cArr4 = this.f105392g;
        int i21 = this.f105389d;
        return new String(cArr4, i21, this.f105391f - i21);
    }

    /* renamed from: b */
    private char m112747b() {
        int i11 = this.f105388c + 1;
        this.f105388c = i11;
        if (i11 == this.f105387b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f105386a);
        }
        char c11 = this.f105392g[i11];
        if (c11 == ' ' || c11 == '%' || c11 == '\\' || c11 == '_' || c11 == '\"' || c11 == '#') {
            return c11;
        }
        switch (c11) {
            case '*':
            case '+':
            case ',':
                return c11;
            default:
                switch (c11) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        return c11;
                    default:
                        return m112748c();
                }
        }
    }

    /* renamed from: c */
    private char m112748c() {
        int i11;
        int i12;
        int iM112745a = m112745a(this.f105388c);
        this.f105388c++;
        if (iM112745a < 128) {
            return (char) iM112745a;
        }
        if (iM112745a < 192 || iM112745a > 247) {
            return '?';
        }
        if (iM112745a <= 223) {
            i11 = iM112745a & 31;
            i12 = 1;
        } else if (iM112745a <= 239) {
            i11 = iM112745a & 15;
            i12 = 2;
        } else {
            i11 = iM112745a & 7;
            i12 = 3;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = this.f105388c;
            int i15 = i14 + 1;
            this.f105388c = i15;
            if (i15 == this.f105387b || this.f105392g[i15] != '\\') {
                return '?';
            }
            int i16 = i14 + 2;
            this.f105388c = i16;
            int iM112745a2 = m112745a(i16);
            this.f105388c++;
            if ((iM112745a2 & 192) != 128) {
                return '?';
            }
            i11 = (i11 << 6) + (iM112745a2 & 63);
        }
        return (char) i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        r6.f105390e = r0;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m112749d() {
        char[] cArr;
        char c11;
        int i11 = this.f105388c;
        if (i11 + 4 >= this.f105387b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f105386a);
        }
        this.f105389d = i11;
        this.f105388c = i11 + 1;
        while (true) {
            int i12 = this.f105388c;
            if (i12 == this.f105387b || (c11 = (cArr = this.f105392g)[i12]) == '+' || c11 == ',' || c11 == ';') {
                break;
            }
            if (c11 == ' ') {
                this.f105390e = i12;
                this.f105388c = i12 + 1;
                while (true) {
                    int i13 = this.f105388c;
                    if (i13 >= this.f105387b || this.f105392g[i13] != ' ') {
                        break;
                    }
                    this.f105388c = i13 + 1;
                }
            } else {
                if (c11 >= 'A' && c11 <= 'F') {
                    cArr[i12] = (char) (c11 + C34207e.f129636e);
                }
                this.f105388c = i12 + 1;
            }
        }
        int i14 = this.f105390e;
        int i15 = this.f105389d;
        int i16 = i14 - i15;
        if (i16 < 5 || (i16 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f105386a);
        }
        int i17 = i16 / 2;
        byte[] bArr = new byte[i17];
        int i18 = i15 + 1;
        for (int i19 = 0; i19 < i17; i19++) {
            bArr[i19] = (byte) m112745a(i18);
            i18 += 2;
        }
        return new String(this.f105392g, this.f105389d, i16);
    }

    /* renamed from: e */
    private String m112750e() {
        int i11;
        int i12;
        int i13;
        int i14;
        char c11;
        char c12;
        char c13;
        int i15;
        int i16;
        char c14;
        char c15;
        while (true) {
            i11 = this.f105388c;
            i12 = this.f105387b;
            if (i11 >= i12 || this.f105392g[i11] != ' ') {
                break;
            }
            this.f105388c = i11 + 1;
        }
        if (i11 == i12) {
            return null;
        }
        this.f105389d = i11;
        this.f105388c = i11 + 1;
        while (true) {
            i13 = this.f105388c;
            i14 = this.f105387b;
            if (i13 >= i14 || (c15 = this.f105392g[i13]) == '=' || c15 == ' ') {
                break;
            }
            this.f105388c = i13 + 1;
        }
        if (i13 >= i14) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f105386a);
        }
        this.f105390e = i13;
        if (this.f105392g[i13] == ' ') {
            while (true) {
                i15 = this.f105388c;
                i16 = this.f105387b;
                if (i15 >= i16 || (c14 = this.f105392g[i15]) == '=' || c14 != ' ') {
                    break;
                }
                this.f105388c = i15 + 1;
            }
            if (this.f105392g[i15] != '=' || i15 == i16) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f105386a);
            }
        }
        this.f105388c++;
        while (true) {
            int i17 = this.f105388c;
            if (i17 >= this.f105387b || this.f105392g[i17] != ' ') {
                break;
            }
            this.f105388c = i17 + 1;
        }
        int i18 = this.f105390e;
        int i19 = this.f105389d;
        if (i18 - i19 > 4) {
            char[] cArr = this.f105392g;
            if (cArr[i19 + 3] == '.' && (((c11 = cArr[i19]) == 'O' || c11 == 'o') && (((c12 = cArr[i19 + 1]) == 'I' || c12 == 'i') && ((c13 = cArr[i19 + 2]) == 'D' || c13 == 'd')))) {
                this.f105389d = i19 + 4;
            }
        }
        char[] cArr2 = this.f105392g;
        int i21 = this.f105389d;
        return new String(cArr2, i21, i18 - i21);
    }

    /* renamed from: f */
    private String m112751f() {
        int i11 = this.f105388c + 1;
        this.f105388c = i11;
        this.f105389d = i11;
        this.f105390e = i11;
        while (true) {
            int i12 = this.f105388c;
            if (i12 == this.f105387b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f105386a);
            }
            char[] cArr = this.f105392g;
            char c11 = cArr[i12];
            if (c11 == '\"') {
                this.f105388c = i12 + 1;
                while (true) {
                    int i13 = this.f105388c;
                    if (i13 >= this.f105387b || this.f105392g[i13] != ' ') {
                        break;
                    }
                    this.f105388c = i13 + 1;
                }
                char[] cArr2 = this.f105392g;
                int i14 = this.f105389d;
                return new String(cArr2, i14, this.f105390e - i14);
            }
            if (c11 == '\\') {
                cArr[this.f105390e] = m112747b();
            } else {
                cArr[this.f105390e] = c11;
            }
            this.f105388c++;
            this.f105390e++;
        }
    }

    public C27874a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f105386a = name;
        this.f105387b = name.length();
    }

    /* renamed from: b */
    public List<String> m112753b(String str) {
        String strM112751f;
        this.f105388c = 0;
        this.f105389d = 0;
        this.f105390e = 0;
        this.f105391f = 0;
        this.f105392g = this.f105386a.toCharArray();
        List<String> arrayList = Collections.EMPTY_LIST;
        String strM112750e = m112750e();
        if (strM112750e == null) {
            return arrayList;
        }
        do {
            int i11 = this.f105388c;
            if (i11 >= this.f105387b) {
                return arrayList;
            }
            char c11 = this.f105392g[i11];
            if (c11 == '\"') {
                strM112751f = m112751f();
            } else if (c11 == '#') {
                strM112751f = m112749d();
            } else if (c11 != '+' && c11 != ',' && c11 != ';') {
                strM112751f = m112746a();
            } else {
                strM112751f = "";
            }
            if (str.equalsIgnoreCase(strM112750e)) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(strM112751f);
            }
            int i12 = this.f105388c;
            if (i12 >= this.f105387b) {
                return arrayList;
            }
            char c12 = this.f105392g[i12];
            if (c12 != ',' && c12 != ';' && c12 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f105386a);
            }
            this.f105388c = i12 + 1;
            strM112750e = m112750e();
        } while (strM112750e != null);
        throw new IllegalStateException("Malformed DN: " + this.f105386a);
    }

    /* renamed from: a */
    private int m112745a(int i11) {
        int i12;
        int i13;
        int i14 = i11 + 1;
        if (i14 < this.f105387b) {
            char[] cArr = this.f105392g;
            char c11 = cArr[i11];
            if (c11 >= '0' && c11 <= '9') {
                i12 = c11 - '0';
            } else if (c11 >= 'a' && c11 <= 'f') {
                i12 = c11 - 'W';
            } else {
                if (c11 < 'A' || c11 > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.f105386a);
                }
                i12 = c11 - '7';
            }
            char c12 = cArr[i14];
            if (c12 >= '0' && c12 <= '9') {
                i13 = c12 - '0';
            } else if (c12 >= 'a' && c12 <= 'f') {
                i13 = c12 - 'W';
            } else {
                if (c12 < 'A' || c12 > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.f105386a);
                }
                i13 = c12 - '7';
            }
            return (i12 << 4) + i13;
        }
        throw new IllegalStateException("Malformed DN: " + this.f105386a);
    }

    /* renamed from: a */
    public String m112752a(String str) {
        String strM112751f;
        this.f105388c = 0;
        this.f105389d = 0;
        this.f105390e = 0;
        this.f105391f = 0;
        this.f105392g = this.f105386a.toCharArray();
        String strM112750e = m112750e();
        if (strM112750e == null) {
            return null;
        }
        do {
            int i11 = this.f105388c;
            if (i11 == this.f105387b) {
                return null;
            }
            char c11 = this.f105392g[i11];
            if (c11 == '\"') {
                strM112751f = m112751f();
            } else if (c11 == '#') {
                strM112751f = m112749d();
            } else if (c11 != '+' && c11 != ',' && c11 != ';') {
                strM112751f = m112746a();
            } else {
                strM112751f = "";
            }
            if (str.equalsIgnoreCase(strM112750e)) {
                return strM112751f;
            }
            int i12 = this.f105388c;
            if (i12 >= this.f105387b) {
                return null;
            }
            char c12 = this.f105392g[i12];
            if (c12 != ',' && c12 != ';' && c12 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f105386a);
            }
            this.f105388c = i12 + 1;
            strM112750e = m112750e();
        } while (strM112750e != null);
        throw new IllegalStateException("Malformed DN: " + this.f105386a);
    }
}
