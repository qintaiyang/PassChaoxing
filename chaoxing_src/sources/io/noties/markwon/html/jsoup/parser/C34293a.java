package io.noties.markwon.html.jsoup.parser;

import b40.C2869b;
import io.noties.markwon.html.jsoup.UncheckedIOException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.html.jsoup.parser.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C34293a {

    /* renamed from: i */
    public static final char f129744i = 65535;

    /* renamed from: j */
    public static final int f129745j = 12;

    /* renamed from: k */
    public static final int f129746k = 4096;

    /* renamed from: l */
    public static final int f129747l = 3072;

    /* renamed from: a */
    public final char[] f129748a;

    /* renamed from: b */
    public final Reader f129749b;

    /* renamed from: c */
    public int f129750c;

    /* renamed from: d */
    public int f129751d;

    /* renamed from: e */
    public int f129752e;

    /* renamed from: f */
    public int f129753f;

    /* renamed from: g */
    public int f129754g;

    /* renamed from: h */
    public final String[] f129755h;

    public C34293a(Reader reader, int i11) throws IOException {
        this.f129755h = new String[128];
        C2869b.m3202j(reader);
        C2869b.m3196d(reader.markSupported());
        this.f129749b = reader;
        this.f129748a = new char[4096];
        m137665b();
    }

    /* renamed from: c */
    public static String m137654c(char[] cArr, String[] strArr, int i11, int i12) {
        if (i12 > 12) {
            return new String(cArr, i11, i12);
        }
        if (i12 < 1) {
            return "";
        }
        int i13 = 0;
        int i14 = i11;
        int i15 = 0;
        while (i13 < i12) {
            i15 = (i15 * 31) + cArr[i14];
            i13++;
            i14++;
        }
        int length = i15 & (strArr.length - 1);
        String str = strArr[length];
        if (str == null) {
            String str2 = new String(cArr, i11, i12);
            strArr[length] = str2;
            return str2;
        }
        if (m137653H(cArr, i11, i12, str)) {
            return str;
        }
        String str3 = new String(cArr, i11, i12);
        strArr[length] = str3;
        return str3;
    }

    /* renamed from: F */
    public int m137660F() {
        return this.f129753f + this.f129752e;
    }

    /* renamed from: G */
    public boolean m137661G(int i11, int i12, String str) {
        return m137653H(this.f129748a, i11, i12, str);
    }

    /* renamed from: I */
    public void m137662I() {
        this.f129752e = this.f129754g;
    }

    /* renamed from: J */
    public void m137663J() {
        this.f129752e--;
    }

    /* renamed from: a */
    public void m137664a() {
        this.f129752e++;
    }

    /* renamed from: b */
    public final void m137665b() throws IOException {
        int i11 = this.f129752e;
        if (i11 < this.f129751d) {
            return;
        }
        try {
            this.f129749b.skip(i11);
            this.f129749b.mark(4096);
            int i12 = this.f129749b.read(this.f129748a);
            this.f129749b.reset();
            if (i12 != -1) {
                this.f129750c = i12;
                this.f129753f += this.f129752e;
                this.f129752e = 0;
                this.f129754g = 0;
                if (i12 > 3072) {
                    i12 = f129747l;
                }
                this.f129751d = i12;
            }
        } catch (IOException e11) {
            throw new UncheckedIOException(e11);
        }
    }

    /* renamed from: p */
    public boolean m137678p(String str) {
        Locale locale = Locale.ENGLISH;
        return m137659E(str.toLowerCase(locale)) > -1 || m137659E(str.toUpperCase(locale)) > -1;
    }

    /* renamed from: s */
    public final boolean m137681s() {
        return this.f129752e >= this.f129750c;
    }

    /* renamed from: t */
    public void m137682t() {
        this.f129754g = this.f129752e;
    }

    public String toString() {
        char[] cArr = this.f129748a;
        int i11 = this.f129752e;
        return new String(cArr, i11, this.f129750c - i11);
    }

    /* renamed from: H */
    public static boolean m137653H(char[] cArr, int i11, int i12, String str) {
        if (i12 != str.length()) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = i12 - 1;
            if (i12 != 0) {
                int i15 = i11 + 1;
                int i16 = i13 + 1;
                if (cArr[i11] != str.charAt(i13)) {
                    return false;
                }
                i11 = i15;
                i12 = i14;
                i13 = i16;
            } else {
                return true;
            }
        }
    }

    /* renamed from: A */
    public boolean m137655A() {
        char c11;
        if (m137680r() || (c11 = this.f129748a[this.f129752e]) < '0' || c11 > '9') {
            return false;
        }
        return true;
    }

    /* renamed from: B */
    public boolean m137656B(String str) throws IOException {
        m137665b();
        int length = str.length();
        if (length > this.f129750c - this.f129752e) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (Character.toUpperCase(str.charAt(i11)) != Character.toUpperCase(this.f129748a[this.f129752e + i11])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: C */
    public boolean m137657C() {
        if (m137680r()) {
            return false;
        }
        char c11 = this.f129748a[this.f129752e];
        if (c11 < 'A' || c11 > 'Z') {
            if ((c11 < 'a' || c11 > 'z') && !Character.isLetter(c11)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* renamed from: D */
    public int m137658D(char c11) throws IOException {
        m137665b();
        for (int i11 = this.f129752e; i11 < this.f129750c; i11++) {
            if (c11 == this.f129748a[i11]) {
                return i11 - this.f129752e;
            }
        }
        return -1;
    }

    /* renamed from: E */
    public int m137659E(CharSequence charSequence) throws IOException {
        m137665b();
        char cCharAt = charSequence.charAt(0);
        int i11 = this.f129752e;
        while (i11 < this.f129750c) {
            if (cCharAt != this.f129748a[i11]) {
                do {
                    i11++;
                    if (i11 >= this.f129750c) {
                        break;
                    }
                } while (cCharAt != this.f129748a[i11]);
            }
            int i12 = i11 + 1;
            int length = (charSequence.length() + i12) - 1;
            int i13 = this.f129750c;
            if (i11 < i13 && length <= i13) {
                int i14 = i12;
                for (int i15 = 1; i14 < length && charSequence.charAt(i15) == this.f129748a[i14]; i15++) {
                    i14++;
                }
                if (i14 == length) {
                    return i11 - this.f129752e;
                }
            }
            i11 = i12;
        }
        return -1;
    }

    /* renamed from: d */
    public char m137666d() throws IOException {
        char c11;
        m137665b();
        if (m137681s()) {
            c11 = 65535;
        } else {
            c11 = this.f129748a[this.f129752e];
        }
        this.f129752e++;
        return c11;
    }

    /* renamed from: e */
    public String m137667e() throws IOException {
        int i11;
        char c11;
        m137665b();
        int i12 = this.f129752e;
        int i13 = this.f129750c;
        char[] cArr = this.f129748a;
        while (true) {
            i11 = this.f129752e;
            if (i11 >= i13 || (c11 = cArr[i11]) == '&' || c11 == '<' || c11 == 0) {
                break;
            }
            this.f129752e = i11 + 1;
        }
        if (i11 > i12) {
            return m137654c(this.f129748a, this.f129755h, i12, i11 - i12);
        }
        return "";
    }

    /* renamed from: f */
    public String m137668f() throws IOException {
        int i11;
        char c11;
        m137665b();
        int i12 = this.f129752e;
        while (true) {
            i11 = this.f129752e;
            if (i11 >= this.f129750c || (c11 = this.f129748a[i11]) < '0' || c11 > '9') {
                break;
            }
            this.f129752e = i11 + 1;
        }
        return m137654c(this.f129748a, this.f129755h, i12, i11 - i12);
    }

    /* renamed from: g */
    public String m137669g() throws IOException {
        int i11;
        char c11;
        m137665b();
        int i12 = this.f129752e;
        while (true) {
            i11 = this.f129752e;
            if (i11 >= this.f129750c || (((c11 = this.f129748a[i11]) < '0' || c11 > '9') && ((c11 < 'A' || c11 > 'F') && (c11 < 'a' || c11 > 'f')))) {
                break;
            }
            this.f129752e = i11 + 1;
        }
        return m137654c(this.f129748a, this.f129755h, i12, i11 - i12);
    }

    /* renamed from: h */
    public String m137670h() throws IOException {
        char c11;
        m137665b();
        int i11 = this.f129752e;
        while (true) {
            int i12 = this.f129752e;
            if (i12 >= this.f129750c || (((c11 = this.f129748a[i12]) < 'A' || c11 > 'Z') && ((c11 < 'a' || c11 > 'z') && !Character.isLetter(c11)))) {
                break;
            }
            this.f129752e++;
        }
        return m137654c(this.f129748a, this.f129755h, i11, this.f129752e - i11);
    }

    /* renamed from: i */
    public String m137671i() throws IOException {
        char c11;
        m137665b();
        int i11 = this.f129752e;
        while (true) {
            int i12 = this.f129752e;
            if (i12 >= this.f129750c || (((c11 = this.f129748a[i12]) < 'A' || c11 > 'Z') && ((c11 < 'a' || c11 > 'z') && !Character.isLetter(c11)))) {
                break;
            }
            this.f129752e++;
        }
        while (!m137681s()) {
            char[] cArr = this.f129748a;
            int i13 = this.f129752e;
            char c12 = cArr[i13];
            if (c12 < '0' || c12 > '9') {
                break;
            }
            this.f129752e = i13 + 1;
        }
        return m137654c(this.f129748a, this.f129755h, i11, this.f129752e - i11);
    }

    /* renamed from: j */
    public String m137672j() throws IOException {
        int i11;
        char c11;
        m137665b();
        int i12 = this.f129752e;
        int i13 = this.f129750c;
        char[] cArr = this.f129748a;
        while (true) {
            i11 = this.f129752e;
            if (i11 >= i13 || (c11 = cArr[i11]) == '\t' || c11 == '\n' || c11 == '\r' || c11 == '\f' || c11 == ' ' || c11 == '/' || c11 == '>' || c11 == 0) {
                break;
            }
            this.f129752e = i11 + 1;
        }
        if (i11 > i12) {
            return m137654c(this.f129748a, this.f129755h, i12, i11 - i12);
        }
        return "";
    }

    /* renamed from: k */
    public String m137673k(char c11) throws IOException {
        int iM137658D = m137658D(c11);
        if (iM137658D != -1) {
            String strM137654c = m137654c(this.f129748a, this.f129755h, this.f129752e, iM137658D);
            this.f129752e += iM137658D;
            return strM137654c;
        }
        return m137677o();
    }

    /* renamed from: l */
    public String m137674l(String str) throws IOException {
        int iM137659E = m137659E(str);
        if (iM137659E != -1) {
            String strM137654c = m137654c(this.f129748a, this.f129755h, this.f129752e, iM137659E);
            this.f129752e += iM137659E;
            return strM137654c;
        }
        return m137677o();
    }

    /* renamed from: m */
    public String m137675m(char... cArr) throws IOException {
        m137665b();
        int i11 = this.f129752e;
        int i12 = this.f129750c;
        char[] cArr2 = this.f129748a;
        loop0: while (this.f129752e < i12) {
            for (char c11 : cArr) {
                if (cArr2[this.f129752e] == c11) {
                    break loop0;
                }
            }
            this.f129752e++;
        }
        int i13 = this.f129752e;
        if (i13 > i11) {
            return m137654c(this.f129748a, this.f129755h, i11, i13 - i11);
        }
        return "";
    }

    /* renamed from: n */
    public String m137676n(char... cArr) throws IOException {
        m137665b();
        int i11 = this.f129752e;
        int i12 = this.f129750c;
        char[] cArr2 = this.f129748a;
        while (true) {
            int i13 = this.f129752e;
            if (i13 >= i12 || Arrays.binarySearch(cArr, cArr2[i13]) >= 0) {
                break;
            }
            this.f129752e++;
        }
        int i14 = this.f129752e;
        if (i14 > i11) {
            return m137654c(this.f129748a, this.f129755h, i11, i14 - i11);
        }
        return "";
    }

    /* renamed from: o */
    public String m137677o() throws IOException {
        m137665b();
        char[] cArr = this.f129748a;
        String[] strArr = this.f129755h;
        int i11 = this.f129752e;
        String strM137654c = m137654c(cArr, strArr, i11, this.f129750c - i11);
        this.f129752e = this.f129750c;
        return strM137654c;
    }

    /* renamed from: q */
    public char m137679q() throws IOException {
        m137665b();
        if (m137681s()) {
            return (char) 65535;
        }
        return this.f129748a[this.f129752e];
    }

    /* renamed from: r */
    public boolean m137680r() throws IOException {
        m137665b();
        if (this.f129752e >= this.f129750c) {
            return true;
        }
        return false;
    }

    /* renamed from: u */
    public boolean m137683u(String str) throws IOException {
        m137665b();
        if (m137686x(str)) {
            this.f129752e += str.length();
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public boolean m137684v(String str) {
        if (m137656B(str)) {
            this.f129752e += str.length();
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public boolean m137685w(char c11) {
        if (!m137680r() && this.f129748a[this.f129752e] == c11) {
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public boolean m137686x(String str) throws IOException {
        m137665b();
        int length = str.length();
        if (length > this.f129750c - this.f129752e) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != this.f129748a[this.f129752e + i11]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: y */
    public boolean m137687y(char... cArr) throws IOException {
        if (m137680r()) {
            return false;
        }
        m137665b();
        char c11 = this.f129748a[this.f129752e];
        for (char c12 : cArr) {
            if (c12 == c11) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    public boolean m137688z(char[] cArr) throws IOException {
        m137665b();
        if (!m137680r() && Arrays.binarySearch(cArr, this.f129748a[this.f129752e]) >= 0) {
            return true;
        }
        return false;
    }

    public C34293a(Reader reader) {
        this(reader, 4096);
    }

    public C34293a(String str) {
        this(new StringReader(str), str.length());
    }
}
