package p607gx;

import com.google.zxing.client.result.ParsedResultType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33437i0 extends AbstractC33446q {

    /* renamed from: b */
    public final String f128130b;

    /* renamed from: c */
    public final String f128131c;

    /* renamed from: d */
    public final String f128132d;

    /* renamed from: e */
    public final boolean f128133e;

    /* renamed from: f */
    public final String f128134f;

    /* renamed from: g */
    public final String f128135g;

    /* renamed from: h */
    public final String f128136h;

    /* renamed from: i */
    public final String f128137i;

    public C33437i0(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    public C33437i0(String str, String str2, String str3, boolean z11) {
        this(str, str2, str3, z11, null, null, null, null);
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(80);
        AbstractC33446q.m135523c(this.f128130b, sb2);
        AbstractC33446q.m135523c(this.f128131c, sb2);
        AbstractC33446q.m135523c(this.f128132d, sb2);
        AbstractC33446q.m135523c(Boolean.toString(this.f128133e), sb2);
        return sb2.toString();
    }

    /* renamed from: e */
    public String m135486e() {
        return this.f128135g;
    }

    /* renamed from: f */
    public String m135487f() {
        return this.f128136h;
    }

    /* renamed from: g */
    public String m135488g() {
        return this.f128134f;
    }

    /* renamed from: h */
    public String m135489h() {
        return this.f128131c;
    }

    /* renamed from: i */
    public String m135490i() {
        return this.f128132d;
    }

    /* renamed from: j */
    public String m135491j() {
        return this.f128137i;
    }

    /* renamed from: k */
    public String m135492k() {
        return this.f128130b;
    }

    /* renamed from: l */
    public boolean m135493l() {
        return this.f128133e;
    }

    public C33437i0(String str, String str2, String str3, boolean z11, String str4, String str5, String str6, String str7) {
        super(ParsedResultType.WIFI);
        this.f128130b = str2;
        this.f128131c = str;
        this.f128132d = str3;
        this.f128133e = z11;
        this.f128134f = str4;
        this.f128135g = str5;
        this.f128136h = str6;
        this.f128137i = str7;
    }
}
