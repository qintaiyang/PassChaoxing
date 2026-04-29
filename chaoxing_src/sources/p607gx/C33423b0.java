package p607gx;

import com.google.zxing.client.result.ParsedResultType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33423b0 extends AbstractC33446q {

    /* renamed from: b */
    public final String f128067b;

    /* renamed from: c */
    public final String f128068c;

    public C33423b0(String str, String str2) {
        super(ParsedResultType.URI);
        this.f128067b = m135400i(str);
        this.f128068c = str2;
    }

    /* renamed from: g */
    public static boolean m135399g(String str, int i11) {
        int i12 = i11 + 1;
        int iIndexOf = str.indexOf(47, i12);
        if (iIndexOf < 0) {
            iIndexOf = str.length();
        }
        return AbstractC33449t.m135533e(str, i12, iIndexOf - i12);
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(30);
        AbstractC33446q.m135523c(this.f128068c, sb2);
        AbstractC33446q.m135523c(this.f128067b, sb2);
        return sb2.toString();
    }

    /* renamed from: e */
    public String m135401e() {
        return this.f128068c;
    }

    /* renamed from: f */
    public String m135402f() {
        return this.f128067b;
    }

    @Deprecated
    /* renamed from: h */
    public boolean m135403h() {
        return C33425c0.m135407r(this.f128067b);
    }

    /* renamed from: i */
    public static String m135400i(String str) {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(58);
        if (iIndexOf >= 0 && !m135399g(strTrim, iIndexOf)) {
            return strTrim;
        }
        return "http://" + strTrim;
    }
}
