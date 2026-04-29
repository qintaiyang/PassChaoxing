package com.google.zxing.oned.rss.expanded.decoders;

import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import io.noties.markwon.ext.latex.C34207e;
import kotlin.text.C36700v0;
import p501d1.C32365n;
import p563f2.C32947a;
import p637hx.C33701a;
import p732l3.C37313d;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27028r {

    /* renamed from: a */
    public final C33701a f101775a;

    /* renamed from: b */
    public final CurrentParsingState f101776b = new CurrentParsingState();

    /* renamed from: c */
    public final StringBuilder f101777c = new StringBuilder();

    /* renamed from: g */
    public static int m108727g(C33701a c33701a, int i11, int i12) {
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            if (c33701a.m136446j(i11 + i14)) {
                i13 |= 1 << ((i12 - i14) - 1);
            }
        }
        return i13;
    }

    /* renamed from: a */
    public String m108728a(StringBuilder sb2, int i11) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            C27024n c27024nM108730c = m108730c(i11, str);
            String strM108722a = C27027q.m108722a(c27024nM108730c.m108713b());
            if (strM108722a != null) {
                sb2.append(strM108722a);
            }
            String strValueOf = c27024nM108730c.m108715d() ? String.valueOf(c27024nM108730c.m108714c()) : null;
            if (i11 == c27024nM108730c.m108721a()) {
                return sb2.toString();
            }
            i11 = c27024nM108730c.m108721a();
            str = strValueOf;
        }
    }

    /* renamed from: b */
    public final C27023m m108729b(int i11) {
        char c11;
        int iM108733f = m108733f(i11, 5);
        if (iM108733f == 15) {
            return new C27023m(i11 + 5, '$');
        }
        if (iM108733f >= 5 && iM108733f < 15) {
            return new C27023m(i11 + 5, (char) (iM108733f + 43));
        }
        int iM108733f2 = m108733f(i11, 6);
        if (iM108733f2 >= 32 && iM108733f2 < 58) {
            return new C27023m(i11 + 6, (char) (iM108733f2 + 33));
        }
        switch (iM108733f2) {
            case 58:
                c11 = '*';
                break;
            case 59:
                c11 = ',';
                break;
            case 60:
                c11 = '-';
                break;
            case 61:
                c11 = '.';
                break;
            case 62:
                c11 = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: " + iM108733f2);
        }
        return new C27023m(i11 + 6, c11);
    }

    /* renamed from: d */
    public final C27023m m108731d(int i11) throws FormatException {
        int iM108733f = m108733f(i11, 5);
        if (iM108733f == 15) {
            return new C27023m(i11 + 5, '$');
        }
        char c11 = '+';
        if (iM108733f >= 5 && iM108733f < 15) {
            return new C27023m(i11 + 5, (char) (iM108733f + 43));
        }
        int iM108733f2 = m108733f(i11, 7);
        if (iM108733f2 >= 64 && iM108733f2 < 90) {
            return new C27023m(i11 + 7, (char) (iM108733f2 + 1));
        }
        if (iM108733f2 >= 90 && iM108733f2 < 116) {
            return new C27023m(i11 + 7, (char) (iM108733f2 + 7));
        }
        switch (m108733f(i11, 8)) {
            case 232:
                c11 = '!';
                break;
            case 233:
                c11 = C36700v0.f136558b;
                break;
            case 234:
                c11 = '%';
                break;
            case 235:
                c11 = C36700v0.f136560d;
                break;
            case 236:
                c11 = '\'';
                break;
            case 237:
                c11 = '(';
                break;
            case 238:
                c11 = ')';
                break;
            case 239:
                c11 = '*';
                break;
            case 240:
                break;
            case 241:
                c11 = ',';
                break;
            case OneKeyOperationActivity.f53343q /* 242 */:
                c11 = '-';
                break;
            case 243:
                c11 = '.';
                break;
            case IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE /* 244 */:
                c11 = '/';
                break;
            case 245:
                c11 = ':';
                break;
            case 246:
                c11 = ';';
                break;
            case C32365n.f125065l /* 247 */:
                c11 = C36700v0.f136561e;
                break;
            case C32365n.f125066m /* 248 */:
                c11 = C32947a.f126952h;
                break;
            case C37313d.f137844j /* 249 */:
                c11 = C36700v0.f136562f;
                break;
            case 250:
                c11 = '?';
                break;
            case C32365n.f125067n /* 251 */:
                c11 = '_';
                break;
            case C32365n.f125068o /* 252 */:
                c11 = C34207e.f129636e;
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        return new C27023m(i11 + 8, c11);
    }

    /* renamed from: c */
    public C27024n m108730c(int i11, String str) throws FormatException {
        this.f101777c.setLength(0);
        if (str != null) {
            this.f101777c.append(str);
        }
        this.f101776b.m108697i(i11);
        C27024n c27024nM108741o = m108741o();
        return (c27024nM108741o == null || !c27024nM108741o.m108715d()) ? new C27024n(this.f101776b.m108689a(), this.f101777c.toString()) : new C27024n(this.f101776b.m108689a(), this.f101777c.toString(), c27024nM108741o.m108714c());
    }

    /* renamed from: e */
    public final C27025o m108732e(int i11) throws FormatException {
        int i12 = i11 + 7;
        if (i12 > this.f101775a.m136450n()) {
            int iM108733f = m108733f(i11, 4);
            return iM108733f == 0 ? new C27025o(this.f101775a.m136450n(), 10, 10) : new C27025o(this.f101775a.m136450n(), iM108733f - 1, 10);
        }
        int iM108733f2 = m108733f(i11, 7) - 8;
        return new C27025o(i12, iM108733f2 / 11, iM108733f2 % 11);
    }

    /* renamed from: f */
    public int m108733f(int i11, int i12) {
        return m108727g(this.f101775a, i11, i12);
    }

    /* renamed from: h */
    public final boolean m108734h(int i11) {
        int i12 = i11 + 3;
        if (i12 > this.f101775a.m136450n()) {
            return false;
        }
        while (i11 < i12) {
            if (this.f101775a.m136446j(i11)) {
                return false;
            }
            i11++;
        }
        return true;
    }

    /* renamed from: i */
    public final boolean m108735i(int i11) {
        int i12;
        if (i11 + 1 > this.f101775a.m136450n()) {
            return false;
        }
        for (int i13 = 0; i13 < 5 && (i12 = i13 + i11) < this.f101775a.m136450n(); i13++) {
            if (i13 == 2) {
                if (!this.f101775a.m136446j(i11 + 2)) {
                    return false;
                }
            } else if (this.f101775a.m136446j(i12)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public final boolean m108736j(int i11) {
        int i12;
        if (i11 + 1 > this.f101775a.m136450n()) {
            return false;
        }
        for (int i13 = 0; i13 < 4 && (i12 = i13 + i11) < this.f101775a.m136450n(); i13++) {
            if (this.f101775a.m136446j(i12)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public final boolean m108737k(int i11) {
        int iM108733f;
        if (i11 + 5 > this.f101775a.m136450n()) {
            return false;
        }
        int iM108733f2 = m108733f(i11, 5);
        if (iM108733f2 < 5 || iM108733f2 >= 16) {
            return i11 + 6 <= this.f101775a.m136450n() && (iM108733f = m108733f(i11, 6)) >= 16 && iM108733f < 63;
        }
        return true;
    }

    /* renamed from: l */
    public final boolean m108738l(int i11) {
        int iM108733f;
        if (i11 + 5 > this.f101775a.m136450n()) {
            return false;
        }
        int iM108733f2 = m108733f(i11, 5);
        if (iM108733f2 >= 5 && iM108733f2 < 16) {
            return true;
        }
        if (i11 + 7 > this.f101775a.m136450n()) {
            return false;
        }
        int iM108733f3 = m108733f(i11, 7);
        if (iM108733f3 < 64 || iM108733f3 >= 116) {
            return i11 + 8 <= this.f101775a.m136450n() && (iM108733f = m108733f(i11, 8)) >= 232 && iM108733f < 253;
        }
        return true;
    }

    /* renamed from: m */
    public final boolean m108739m(int i11) {
        if (i11 + 7 > this.f101775a.m136450n()) {
            return i11 + 4 <= this.f101775a.m136450n();
        }
        int i12 = i11;
        while (true) {
            int i13 = i11 + 3;
            if (i12 >= i13) {
                return this.f101775a.m136446j(i13);
            }
            if (this.f101775a.m136446j(i12)) {
                return true;
            }
            i12++;
        }
    }

    /* renamed from: n */
    public final C27022l m108740n() {
        while (m108737k(this.f101776b.m108689a())) {
            C27023m c27023mM108729b = m108729b(this.f101776b.m108689a());
            this.f101776b.m108697i(c27023mM108729b.m108721a());
            if (c27023mM108729b.m108712c()) {
                return new C27022l(new C27024n(this.f101776b.m108689a(), this.f101777c.toString()), true);
            }
            this.f101777c.append(c27023mM108729b.m108711b());
        }
        if (m108734h(this.f101776b.m108689a())) {
            this.f101776b.m108690b(3);
            this.f101776b.m108696h();
        } else if (m108735i(this.f101776b.m108689a())) {
            if (this.f101776b.m108689a() + 5 < this.f101775a.m136450n()) {
                this.f101776b.m108690b(5);
            } else {
                this.f101776b.m108697i(this.f101775a.m136450n());
            }
            this.f101776b.m108695g();
        }
        return new C27022l();
    }

    /* renamed from: o */
    public final C27024n m108741o() throws FormatException {
        C27022l c27022lM108743q;
        boolean zM108710b;
        do {
            int iM108689a = this.f101776b.m108689a();
            if (this.f101776b.m108691c()) {
                c27022lM108743q = m108740n();
                zM108710b = c27022lM108743q.m108710b();
            } else if (this.f101776b.m108692d()) {
                c27022lM108743q = m108742p();
                zM108710b = c27022lM108743q.m108710b();
            } else {
                c27022lM108743q = m108743q();
                zM108710b = c27022lM108743q.m108710b();
            }
            if (iM108689a == this.f101776b.m108689a() && !zM108710b) {
                break;
            }
        } while (!zM108710b);
        return c27022lM108743q.m108709a();
    }

    /* renamed from: p */
    public final C27022l m108742p() throws FormatException {
        while (m108738l(this.f101776b.m108689a())) {
            C27023m c27023mM108731d = m108731d(this.f101776b.m108689a());
            this.f101776b.m108697i(c27023mM108731d.m108721a());
            if (c27023mM108731d.m108712c()) {
                return new C27022l(new C27024n(this.f101776b.m108689a(), this.f101777c.toString()), true);
            }
            this.f101777c.append(c27023mM108731d.m108711b());
        }
        if (m108734h(this.f101776b.m108689a())) {
            this.f101776b.m108690b(3);
            this.f101776b.m108696h();
        } else if (m108735i(this.f101776b.m108689a())) {
            if (this.f101776b.m108689a() + 5 < this.f101775a.m136450n()) {
                this.f101776b.m108690b(5);
            } else {
                this.f101776b.m108697i(this.f101775a.m136450n());
            }
            this.f101776b.m108694f();
        }
        return new C27022l();
    }

    /* renamed from: q */
    public final C27022l m108743q() throws FormatException {
        while (m108739m(this.f101776b.m108689a())) {
            C27025o c27025oM108732e = m108732e(this.f101776b.m108689a());
            this.f101776b.m108697i(c27025oM108732e.m108721a());
            if (c27025oM108732e.m108719e()) {
                return new C27022l(c27025oM108732e.m108720f() ? new C27024n(this.f101776b.m108689a(), this.f101777c.toString()) : new C27024n(this.f101776b.m108689a(), this.f101777c.toString(), c27025oM108732e.m108717c()), true);
            }
            this.f101777c.append(c27025oM108732e.m108716b());
            if (c27025oM108732e.m108720f()) {
                return new C27022l(new C27024n(this.f101776b.m108689a(), this.f101777c.toString()), true);
            }
            this.f101777c.append(c27025oM108732e.m108717c());
        }
        if (m108736j(this.f101776b.m108689a())) {
            this.f101776b.m108694f();
            this.f101776b.m108690b(4);
        }
        return new C27022l();
    }

    public C27028r(C33701a c33701a) {
        this.f101775a = c33701a;
    }
}
