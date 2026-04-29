package p607gx;

import androidx.core.net.MailTo;
import com.google.zxing.client.result.ParsedResultType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33434h extends AbstractC33446q {

    /* renamed from: b */
    public final String[] f128122b;

    /* renamed from: c */
    public final String[] f128123c;

    /* renamed from: d */
    public final String[] f128124d;

    /* renamed from: e */
    public final String f128125e;

    /* renamed from: f */
    public final String f128126f;

    public C33434h(String str) {
        this(new String[]{str}, null, null, null, null);
    }

    public C33434h(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(ParsedResultType.EMAIL_ADDRESS);
        this.f128122b = strArr;
        this.f128123c = strArr2;
        this.f128124d = strArr3;
        this.f128125e = str;
        this.f128126f = str2;
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(30);
        AbstractC33446q.m135524d(this.f128122b, sb2);
        AbstractC33446q.m135524d(this.f128123c, sb2);
        AbstractC33446q.m135524d(this.f128124d, sb2);
        AbstractC33446q.m135523c(this.f128125e, sb2);
        AbstractC33446q.m135523c(this.f128126f, sb2);
        return sb2.toString();
    }

    /* renamed from: e */
    public String[] m135471e() {
        return this.f128124d;
    }

    /* renamed from: f */
    public String m135472f() {
        return this.f128126f;
    }

    /* renamed from: g */
    public String[] m135473g() {
        return this.f128123c;
    }

    @Deprecated
    /* renamed from: h */
    public String m135474h() {
        String[] strArr = this.f128122b;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    @Deprecated
    /* renamed from: i */
    public String m135475i() {
        return MailTo.MAILTO_SCHEME;
    }

    /* renamed from: j */
    public String m135476j() {
        return this.f128125e;
    }

    /* renamed from: k */
    public String[] m135477k() {
        return this.f128122b;
    }
}
