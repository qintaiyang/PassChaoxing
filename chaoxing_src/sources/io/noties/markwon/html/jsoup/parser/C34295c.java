package io.noties.markwon.html.jsoup.parser;

import b40.C2869b;
import c40.AbstractC3120c;
import com.umeng.analytics.pro.C30847q;
import io.agora.rtc2.Constants;
import io.noties.markwon.ext.latex.C34207e;
import io.noties.markwon.html.jsoup.parser.Token;
import java.util.Arrays;
import kotlin.text.C36700v0;
import p501d1.InterfaceC32369r;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.html.jsoup.parser.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C34295c {

    /* renamed from: r */
    public static final char f129758r = 65533;

    /* renamed from: s */
    public static final char[] f129759s;

    /* renamed from: t */
    public static final int f129760t = 128;

    /* renamed from: u */
    public static final int[] f129761u;

    /* renamed from: a */
    public final C34293a f129762a;

    /* renamed from: b */
    public final ParseErrorList f129763b;

    /* renamed from: d */
    public Token f129765d;

    /* renamed from: i */
    public Token.AbstractC34225h f129770i;

    /* renamed from: o */
    public String f129776o;

    /* renamed from: c */
    public TokeniserState f129764c = TokeniserState.Data;

    /* renamed from: e */
    public boolean f129766e = false;

    /* renamed from: f */
    public String f129767f = null;

    /* renamed from: g */
    public StringBuilder f129768g = new StringBuilder(1024);

    /* renamed from: h */
    public StringBuilder f129769h = new StringBuilder(1024);

    /* renamed from: j */
    public Token.C34224g f129771j = new Token.C34224g();

    /* renamed from: k */
    public Token.C34223f f129772k = new Token.C34223f();

    /* renamed from: l */
    public Token.C34219b f129773l = new Token.C34219b();

    /* renamed from: m */
    public Token.C34221d f129774m = new Token.C34221d();

    /* renamed from: n */
    public Token.C34220c f129775n = new Token.C34220c();

    /* renamed from: p */
    public final int[] f129777p = new int[1];

    /* renamed from: q */
    public final int[] f129778q = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', C34207e.f129636e, C36700v0.f136561e, C36700v0.f136560d};
        f129759s = cArr;
        f129761u = new int[]{8364, InterfaceC32369r.f125233q0, 8218, 402, 8222, 8230, 8224, 8225, Constants.AUDIO_MIXING_STATE_PLAYING, 8240, 352, 8249, 338, 141, 381, InterfaceC32369r.f125252x0, 144, 8216, 8217, 8220, 8221, 8226, C30847q.a.f118620C, C30847q.a.f118621D, 732, 8482, 353, 8250, 339, 157, 382, 376};
        Arrays.sort(cArr);
    }

    /* renamed from: i */
    public boolean m137699i() {
        return true;
    }

    /* renamed from: a */
    public void m137691a(TokeniserState tokeniserState) {
        this.f129762a.m137664a();
        this.f129764c = tokeniserState;
    }

    /* renamed from: b */
    public String m137692b() {
        return this.f129776o;
    }

    /* renamed from: c */
    public final void m137693c(String str) {
        if (this.f129763b.canAddError()) {
            this.f129763b.add(new C34294b(this.f129762a.m137660F(), "Invalid character reference: %s", str));
        }
    }

    /* renamed from: d */
    public int[] m137694d(Character ch2, boolean z11) {
        int iIntValue;
        if (this.f129762a.m137680r()) {
            return null;
        }
        if ((ch2 != null && ch2.charValue() == this.f129762a.m137679q()) || this.f129762a.m137688z(f129759s)) {
            return null;
        }
        int[] iArr = this.f129777p;
        this.f129762a.m137682t();
        if (this.f129762a.m137683u("#")) {
            boolean zM137684v = this.f129762a.m137684v("X");
            C34293a c34293a = this.f129762a;
            String strM137669g = zM137684v ? c34293a.m137669g() : c34293a.m137668f();
            if (strM137669g.length() == 0) {
                m137693c("numeric reference with no numerals");
                this.f129762a.m137662I();
                return null;
            }
            if (!this.f129762a.m137683u(";")) {
                m137693c("missing semicolon");
            }
            try {
                iIntValue = Integer.valueOf(strM137669g, zM137684v ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                iIntValue = -1;
            }
            if (iIntValue == -1 || ((iIntValue >= 55296 && iIntValue <= 57343) || iIntValue > 1114111)) {
                m137693c("character outside of valid range");
                iArr[0] = 65533;
                return iArr;
            }
            if (iIntValue >= 128) {
                int[] iArr2 = f129761u;
                if (iIntValue < iArr2.length + 128) {
                    m137693c("character is not a valid unicode code point");
                    iIntValue = iArr2[iIntValue - 128];
                }
            }
            iArr[0] = iIntValue;
            return iArr;
        }
        String strM137671i = this.f129762a.m137671i();
        boolean zM137685w = this.f129762a.m137685w(';');
        if (!AbstractC3120c.m5144b(strM137671i) || !zM137685w) {
            this.f129762a.m137662I();
            if (zM137685w) {
                m137693c(String.format("invalid named referenece '%s'", strM137671i));
            }
            return null;
        }
        if (z11 && (this.f129762a.m137657C() || this.f129762a.m137655A() || this.f129762a.m137687y(C32947a.f126952h, '-', '_'))) {
            this.f129762a.m137662I();
            return null;
        }
        if (!this.f129762a.m137683u(";")) {
            m137693c("missing semicolon");
        }
        int iM5143a = AbstractC3120c.m5143a(strM137671i, this.f129778q);
        if (iM5143a == 1) {
            iArr[0] = this.f129778q[0];
            return iArr;
        }
        if (iM5143a == 2) {
            return this.f129778q;
        }
        C2869b.m3193a("Unexpected characters returned for " + strM137671i);
        return this.f129778q;
    }

    /* renamed from: e */
    public void m137695e() {
        this.f129775n.mo137625a();
    }

    /* renamed from: f */
    public void m137696f() {
        this.f129774m.mo137625a();
    }

    /* renamed from: g */
    public Token.AbstractC34225h m137697g(boolean z11) {
        Token.AbstractC34225h abstractC34225hMo137625a = z11 ? this.f129771j.mo137625a() : this.f129772k.mo137625a();
        this.f129770i = abstractC34225hMo137625a;
        return abstractC34225hMo137625a;
    }

    /* renamed from: h */
    public void m137698h() {
        Token.m137624b(this.f129769h);
    }

    /* renamed from: k */
    public void m137701k(Token token) {
        C2869b.m3195c(this.f129766e, "There is an unread token pending!");
        this.f129765d = token;
        this.f129766e = true;
        Token.TokenType tokenType = token.f129726a;
        if (tokenType == Token.TokenType.StartTag) {
            this.f129776o = ((Token.C34224g) token).f129735b;
        } else {
            if (tokenType != Token.TokenType.EndTag || ((Token.C34223f) token).f129743j == null) {
                return;
            }
            m137710t("Attributes incorrectly present on end tag");
        }
    }

    /* renamed from: l */
    public void m137702l(String str) {
        if (this.f129767f == null) {
            this.f129767f = str;
            return;
        }
        if (this.f129768g.length() == 0) {
            this.f129768g.append(this.f129767f);
        }
        this.f129768g.append(str);
    }

    /* renamed from: n */
    public void m137704n(int[] iArr) {
        m137702l(new String(iArr, 0, iArr.length));
    }

    /* renamed from: o */
    public void m137705o() {
        m137701k(this.f129775n);
    }

    /* renamed from: p */
    public void m137706p() {
        m137701k(this.f129774m);
    }

    /* renamed from: q */
    public void m137707q() {
        this.f129770i.m137645l();
        m137701k(this.f129770i);
    }

    /* renamed from: r */
    public void m137708r(TokeniserState tokeniserState) {
        if (this.f129763b.canAddError()) {
            this.f129763b.add(new C34294b(this.f129762a.m137660F(), "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    /* renamed from: s */
    public void m137709s(TokeniserState tokeniserState) {
        if (this.f129763b.canAddError()) {
            this.f129763b.add(new C34294b(this.f129762a.m137660F(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.f129762a.m137679q()), tokeniserState));
        }
    }

    /* renamed from: t */
    public void m137710t(String str) {
        if (this.f129763b.canAddError()) {
            this.f129763b.add(new C34294b(this.f129762a.m137660F(), str));
        }
    }

    /* renamed from: u */
    public TokeniserState m137711u() {
        return this.f129764c;
    }

    /* renamed from: v */
    public boolean m137712v() {
        return this.f129776o != null && this.f129770i.m137649p().equalsIgnoreCase(this.f129776o);
    }

    /* renamed from: w */
    public Token m137713w() {
        while (!this.f129766e) {
            this.f129764c.read(this, this.f129762a);
        }
        if (this.f129768g.length() > 0) {
            String string = this.f129768g.toString();
            StringBuilder sb2 = this.f129768g;
            sb2.delete(0, sb2.length());
            this.f129767f = null;
            return this.f129773l.m137626c(string);
        }
        String str = this.f129767f;
        if (str == null) {
            this.f129766e = false;
            return this.f129765d;
        }
        Token.C34219b c34219bM137626c = this.f129773l.m137626c(str);
        this.f129767f = null;
        return c34219bM137626c;
    }

    /* renamed from: x */
    public void m137714x(TokeniserState tokeniserState) {
        this.f129764c = tokeniserState;
    }

    public C34295c(C34293a c34293a, ParseErrorList parseErrorList) {
        this.f129762a = c34293a;
        this.f129763b = parseErrorList;
    }

    /* renamed from: j */
    public void m137700j(char c11) {
        m137702l(String.valueOf(c11));
    }

    /* renamed from: m */
    public void m137703m(char[] cArr) {
        m137702l(String.valueOf(cArr));
    }
}
