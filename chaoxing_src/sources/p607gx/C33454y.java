package p607gx;

import com.google.zxing.client.result.ParsedResultType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33454y extends AbstractC33446q {

    /* renamed from: b */
    public final String f128175b;

    /* renamed from: c */
    public final String f128176c;

    /* renamed from: d */
    public final String f128177d;

    public C33454y(String str, String str2, String str3) {
        super(ParsedResultType.TEL);
        this.f128175b = str;
        this.f128176c = str2;
        this.f128177d = str3;
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(20);
        AbstractC33446q.m135523c(this.f128175b, sb2);
        AbstractC33446q.m135523c(this.f128177d, sb2);
        return sb2.toString();
    }

    /* renamed from: e */
    public String m135553e() {
        return this.f128175b;
    }

    /* renamed from: f */
    public String m135554f() {
        return this.f128176c;
    }

    /* renamed from: g */
    public String m135555g() {
        return this.f128177d;
    }
}
