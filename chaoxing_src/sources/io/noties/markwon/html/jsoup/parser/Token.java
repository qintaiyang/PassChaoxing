package io.noties.markwon.html.jsoup.parser;

import androidx.annotation.NonNull;
import b40.C2868a;
import b40.C2869b;
import c40.C3119b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class Token {

    /* renamed from: a */
    public final TokenType f129726a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.html.jsoup.parser.Token$a */
    public static final class C34218a extends C34219b {
        @Override // io.noties.markwon.html.jsoup.parser.Token.C34219b
        public String toString() {
            return "<![CDATA[" + m137627d() + "]]>";
        }

        public C34218a(String str) {
            m137626c(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.html.jsoup.parser.Token$b */
    public static class C34219b extends Token {

        /* renamed from: b */
        public String f129727b;

        @Override // io.noties.markwon.html.jsoup.parser.Token
        /* renamed from: a */
        public Token mo137625a() {
            this.f129727b = null;
            return this;
        }

        public C34219b() {
            super(TokenType.Character);
        }

        /* renamed from: c */
        public C34219b m137626c(String str) {
            this.f129727b = str;
            return this;
        }

        /* renamed from: d */
        public String m137627d() {
            return this.f129727b;
        }

        public String toString() {
            return m137627d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.html.jsoup.parser.Token$c */
    public static final class C34220c extends Token {

        /* renamed from: b */
        public final StringBuilder f129728b;

        /* renamed from: c */
        public boolean f129729c;

        public C34220c() {
            super(TokenType.Comment);
            this.f129728b = new StringBuilder();
            this.f129729c = false;
        }

        @Override // io.noties.markwon.html.jsoup.parser.Token
        /* renamed from: a */
        public Token mo137625a() {
            Token.m137624b(this.f129728b);
            this.f129729c = false;
            return this;
        }

        /* renamed from: c */
        public String m137628c() {
            return this.f129728b.toString();
        }

        public String toString() {
            return "<!--" + m137628c() + "-->";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.html.jsoup.parser.Token$d */
    public static final class C34221d extends Token {

        /* renamed from: b */
        public final StringBuilder f129730b;

        /* renamed from: c */
        public String f129731c;

        /* renamed from: d */
        public final StringBuilder f129732d;

        /* renamed from: e */
        public final StringBuilder f129733e;

        /* renamed from: f */
        public boolean f129734f;

        public C34221d() {
            super(TokenType.Doctype);
            this.f129730b = new StringBuilder();
            this.f129731c = null;
            this.f129732d = new StringBuilder();
            this.f129733e = new StringBuilder();
            this.f129734f = false;
        }

        @Override // io.noties.markwon.html.jsoup.parser.Token
        /* renamed from: a */
        public Token mo137625a() {
            Token.m137624b(this.f129730b);
            this.f129731c = null;
            Token.m137624b(this.f129732d);
            Token.m137624b(this.f129733e);
            this.f129734f = false;
            return this;
        }

        /* renamed from: c */
        public String m137629c() {
            return this.f129730b.toString();
        }

        /* renamed from: d */
        public String m137630d() {
            return this.f129731c;
        }

        /* renamed from: e */
        public String m137631e() {
            return this.f129732d.toString();
        }

        /* renamed from: f */
        public String m137632f() {
            return this.f129733e.toString();
        }

        /* renamed from: g */
        public boolean m137633g() {
            return this.f129734f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.html.jsoup.parser.Token$e */
    public static final class C34222e extends Token {
        public C34222e() {
            super(TokenType.EOF);
        }

        @Override // io.noties.markwon.html.jsoup.parser.Token
        /* renamed from: a */
        public Token mo137625a() {
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.html.jsoup.parser.Token$f */
    public static final class C34223f extends AbstractC34225h {
        public C34223f() {
            super(TokenType.EndTag);
        }

        public String toString() {
            return "</" + m137649p() + ">";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.html.jsoup.parser.Token$g */
    public static final class C34224g extends AbstractC34225h {
        public C34224g() {
            super(TokenType.StartTag);
            this.f129743j = new C3119b();
        }

        public String toString() {
            C3119b c3119b = this.f129743j;
            if (c3119b == null || c3119b.size() <= 0) {
                return "<" + m137649p() + ">";
            }
            return "<" + m137649p() + " " + this.f129743j.toString() + ">";
        }

        /* renamed from: u */
        public C34224g m137635u(String str, C3119b c3119b) {
            this.f129735b = str;
            this.f129743j = c3119b;
            this.f129736c = C2868a.m3191a(str);
            return this;
        }

        @Override // io.noties.markwon.html.jsoup.parser.Token.AbstractC34225h, io.noties.markwon.html.jsoup.parser.Token
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public AbstractC34225h mo137625a() {
            super.mo137625a();
            this.f129743j = new C3119b();
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.html.jsoup.parser.Token$h */
    public static abstract class AbstractC34225h extends Token {

        /* renamed from: b */
        public String f129735b;

        /* renamed from: c */
        public String f129736c;

        /* renamed from: d */
        public String f129737d;

        /* renamed from: e */
        public StringBuilder f129738e;

        /* renamed from: f */
        public String f129739f;

        /* renamed from: g */
        public boolean f129740g;

        /* renamed from: h */
        public boolean f129741h;

        /* renamed from: i */
        public boolean f129742i;

        /* renamed from: j */
        public C3119b f129743j;

        /* renamed from: k */
        public final void m137644k() {
            this.f129741h = true;
            String str = this.f129739f;
            if (str != null) {
                this.f129738e.append(str);
                this.f129739f = null;
            }
        }

        @Override // io.noties.markwon.html.jsoup.parser.Token
        /* renamed from: s */
        public AbstractC34225h mo137625a() {
            this.f129735b = null;
            this.f129736c = null;
            this.f129737d = null;
            Token.m137624b(this.f129738e);
            this.f129739f = null;
            this.f129740g = false;
            this.f129741h = false;
            this.f129742i = false;
            this.f129743j = null;
            return this;
        }

        /* renamed from: t */
        public final void m137652t() {
            this.f129740g = true;
        }

        /* renamed from: d */
        public final void m137637d(String str) {
            String str2 = this.f129737d;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f129737d = str;
        }

        /* renamed from: j */
        public final void m137643j(String str) {
            String str2 = this.f129735b;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f129735b = str;
            this.f129736c = C2868a.m3191a(str);
        }

        /* renamed from: l */
        public final void m137645l() {
            if (this.f129737d != null) {
                m137650q();
            }
        }

        /* renamed from: m */
        public final C3119b m137646m() {
            return this.f129743j;
        }

        /* renamed from: n */
        public final boolean m137647n() {
            return this.f129742i;
        }

        /* renamed from: o */
        public final AbstractC34225h m137648o(String str) {
            this.f129735b = str;
            this.f129736c = C2868a.m3191a(str);
            return this;
        }

        /* renamed from: p */
        public final String m137649p() {
            String str = this.f129735b;
            C2869b.m3194b(str == null || str.length() == 0);
            return this.f129735b;
        }

        /* renamed from: q */
        public final void m137650q() {
            if (this.f129743j == null) {
                this.f129743j = new C3119b();
            }
            String str = this.f129737d;
            if (str != null) {
                String strTrim = str.trim();
                this.f129737d = strTrim;
                if (strTrim.length() > 0) {
                    this.f129743j.m5140y(this.f129737d, this.f129741h ? this.f129738e.length() > 0 ? this.f129738e.toString() : this.f129739f : this.f129740g ? "" : null);
                }
            }
            this.f129737d = null;
            this.f129740g = false;
            this.f129741h = false;
            Token.m137624b(this.f129738e);
            this.f129739f = null;
        }

        /* renamed from: r */
        public final String m137651r() {
            return this.f129736c;
        }

        public AbstractC34225h(@NonNull TokenType tokenType) {
            super(tokenType);
            this.f129738e = new StringBuilder();
            this.f129740g = false;
            this.f129741h = false;
            this.f129742i = false;
        }

        /* renamed from: c */
        public final void m137636c(char c11) {
            m137637d(String.valueOf(c11));
        }

        /* renamed from: e */
        public final void m137638e(char c11) {
            m137644k();
            this.f129738e.append(c11);
        }

        /* renamed from: f */
        public final void m137639f(String str) {
            m137644k();
            if (this.f129738e.length() == 0) {
                this.f129739f = str;
            } else {
                this.f129738e.append(str);
            }
        }

        /* renamed from: g */
        public final void m137640g(char[] cArr) {
            m137644k();
            this.f129738e.append(cArr);
        }

        /* renamed from: h */
        public final void m137641h(int[] iArr) {
            m137644k();
            for (int i11 : iArr) {
                this.f129738e.appendCodePoint(i11);
            }
        }

        /* renamed from: i */
        public final void m137642i(char c11) {
            m137643j(String.valueOf(c11));
        }
    }

    /* renamed from: a */
    public abstract Token mo137625a();

    /* renamed from: b */
    public static void m137624b(StringBuilder sb2) {
        if (sb2 != null) {
            sb2.delete(0, sb2.length());
        }
    }

    public Token(@NonNull TokenType tokenType) {
        this.f129726a = tokenType;
    }
}
