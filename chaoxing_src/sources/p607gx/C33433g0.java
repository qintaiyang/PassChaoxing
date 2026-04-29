package p607gx;

import com.google.zxing.client.result.ParsedResultType;
import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33433g0 extends AbstractC33446q {

    /* renamed from: b */
    public final String f128113b;

    /* renamed from: c */
    public final String f128114c;

    /* renamed from: d */
    public final String f128115d;

    /* renamed from: e */
    public final String f128116e;

    /* renamed from: f */
    public final String f128117f;

    /* renamed from: g */
    public final String f128118g;

    /* renamed from: h */
    public final int f128119h;

    /* renamed from: i */
    public final char f128120i;

    /* renamed from: j */
    public final String f128121j;

    public C33433g0(String str, String str2, String str3, String str4, String str5, String str6, int i11, char c11, String str7) {
        super(ParsedResultType.VIN);
        this.f128113b = str;
        this.f128114c = str2;
        this.f128115d = str3;
        this.f128116e = str4;
        this.f128117f = str5;
        this.f128118g = str6;
        this.f128119h = i11;
        this.f128120i = c11;
        this.f128121j = str7;
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(this.f128114c);
        sb2.append(C34207e.f129636e);
        sb2.append(this.f128115d);
        sb2.append(C34207e.f129636e);
        sb2.append(this.f128116e);
        sb2.append('\n');
        String str = this.f128117f;
        if (str != null) {
            sb2.append(str);
            sb2.append(C34207e.f129636e);
        }
        sb2.append(this.f128119h);
        sb2.append(C34207e.f129636e);
        sb2.append(this.f128120i);
        sb2.append(C34207e.f129636e);
        sb2.append(this.f128121j);
        sb2.append('\n');
        return sb2.toString();
    }

    /* renamed from: e */
    public String m135462e() {
        return this.f128117f;
    }

    /* renamed from: f */
    public int m135463f() {
        return this.f128119h;
    }

    /* renamed from: g */
    public char m135464g() {
        return this.f128120i;
    }

    /* renamed from: h */
    public String m135465h() {
        return this.f128121j;
    }

    /* renamed from: i */
    public String m135466i() {
        return this.f128113b;
    }

    /* renamed from: j */
    public String m135467j() {
        return this.f128118g;
    }

    /* renamed from: k */
    public String m135468k() {
        return this.f128115d;
    }

    /* renamed from: l */
    public String m135469l() {
        return this.f128116e;
    }

    /* renamed from: m */
    public String m135470m() {
        return this.f128114c;
    }
}
