package p607gx;

import com.google.zxing.client.result.ParsedResultType;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33451v extends AbstractC33446q {

    /* renamed from: b */
    public final String[] f128171b;

    /* renamed from: c */
    public final String[] f128172c;

    /* renamed from: d */
    public final String f128173d;

    /* renamed from: e */
    public final String f128174e;

    public C33451v(String str, String str2, String str3, String str4) {
        super(ParsedResultType.SMS);
        this.f128171b = new String[]{str};
        this.f128172c = new String[]{str2};
        this.f128173d = str3;
        this.f128174e = str4;
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(100);
        AbstractC33446q.m135524d(this.f128171b, sb2);
        AbstractC33446q.m135523c(this.f128173d, sb2);
        AbstractC33446q.m135523c(this.f128174e, sb2);
        return sb2.toString();
    }

    /* renamed from: e */
    public String m135546e() {
        return this.f128174e;
    }

    /* renamed from: f */
    public String[] m135547f() {
        return this.f128171b;
    }

    /* renamed from: g */
    public String m135548g() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sms:");
        boolean z11 = true;
        for (int i11 = 0; i11 < this.f128171b.length; i11++) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(',');
            }
            sb2.append(this.f128171b[i11]);
            String[] strArr = this.f128172c;
            if (strArr != null && strArr[i11] != null) {
                sb2.append(";via=");
                sb2.append(this.f128172c[i11]);
            }
        }
        boolean z12 = this.f128174e != null;
        boolean z13 = this.f128173d != null;
        if (z12 || z13) {
            sb2.append('?');
            if (z12) {
                sb2.append("body=");
                sb2.append(this.f128174e);
            }
            if (z13) {
                if (z12) {
                    sb2.append(C36700v0.f136560d);
                }
                sb2.append("subject=");
                sb2.append(this.f128173d);
            }
        }
        return sb2.toString();
    }

    /* renamed from: h */
    public String m135549h() {
        return this.f128173d;
    }

    /* renamed from: i */
    public String[] m135550i() {
        return this.f128172c;
    }

    public C33451v(String[] strArr, String[] strArr2, String str, String str2) {
        super(ParsedResultType.SMS);
        this.f128171b = strArr;
        this.f128172c = strArr2;
        this.f128173d = str;
        this.f128174e = str2;
    }
}
