package p607gx;

import com.google.zxing.client.result.ParsedResultType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33426d extends AbstractC33446q {

    /* renamed from: b */
    public final String[] f128073b;

    /* renamed from: c */
    public final String[] f128074c;

    /* renamed from: d */
    public final String f128075d;

    /* renamed from: e */
    public final String[] f128076e;

    /* renamed from: f */
    public final String[] f128077f;

    /* renamed from: g */
    public final String[] f128078g;

    /* renamed from: h */
    public final String[] f128079h;

    /* renamed from: i */
    public final String f128080i;

    /* renamed from: j */
    public final String f128081j;

    /* renamed from: k */
    public final String[] f128082k;

    /* renamed from: l */
    public final String[] f128083l;

    /* renamed from: m */
    public final String f128084m;

    /* renamed from: n */
    public final String f128085n;

    /* renamed from: o */
    public final String f128086o;

    /* renamed from: p */
    public final String[] f128087p;

    /* renamed from: q */
    public final String[] f128088q;

    public C33426d(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7) {
        this(strArr, null, null, strArr2, strArr3, strArr4, strArr5, null, null, strArr6, strArr7, null, null, null, null, null);
    }

    public C33426d(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(ParsedResultType.ADDRESSBOOK);
        if (strArr3 != null && strArr4 != null && strArr3.length != strArr4.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        }
        if (strArr5 != null && strArr6 != null && strArr5.length != strArr6.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        }
        if (strArr7 != null && strArr8 != null && strArr7.length != strArr8.length) {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
        this.f128073b = strArr;
        this.f128074c = strArr2;
        this.f128075d = str;
        this.f128076e = strArr3;
        this.f128077f = strArr4;
        this.f128078g = strArr5;
        this.f128079h = strArr6;
        this.f128080i = str2;
        this.f128081j = str3;
        this.f128082k = strArr7;
        this.f128083l = strArr8;
        this.f128084m = str4;
        this.f128085n = str5;
        this.f128086o = str6;
        this.f128087p = strArr9;
        this.f128088q = strArr10;
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(100);
        AbstractC33446q.m135524d(this.f128073b, sb2);
        AbstractC33446q.m135524d(this.f128074c, sb2);
        AbstractC33446q.m135523c(this.f128075d, sb2);
        AbstractC33446q.m135523c(this.f128086o, sb2);
        AbstractC33446q.m135523c(this.f128084m, sb2);
        AbstractC33446q.m135524d(this.f128082k, sb2);
        AbstractC33446q.m135524d(this.f128076e, sb2);
        AbstractC33446q.m135524d(this.f128078g, sb2);
        AbstractC33446q.m135523c(this.f128080i, sb2);
        AbstractC33446q.m135524d(this.f128087p, sb2);
        AbstractC33446q.m135523c(this.f128085n, sb2);
        AbstractC33446q.m135524d(this.f128088q, sb2);
        AbstractC33446q.m135523c(this.f128081j, sb2);
        return sb2.toString();
    }

    /* renamed from: e */
    public String[] m135409e() {
        return this.f128083l;
    }

    /* renamed from: f */
    public String[] m135410f() {
        return this.f128082k;
    }

    /* renamed from: g */
    public String m135411g() {
        return this.f128085n;
    }

    /* renamed from: h */
    public String[] m135412h() {
        return this.f128079h;
    }

    /* renamed from: i */
    public String[] m135413i() {
        return this.f128078g;
    }

    /* renamed from: j */
    public String[] m135414j() {
        return this.f128088q;
    }

    /* renamed from: k */
    public String m135415k() {
        return this.f128080i;
    }

    /* renamed from: l */
    public String[] m135416l() {
        return this.f128073b;
    }

    /* renamed from: m */
    public String[] m135417m() {
        return this.f128074c;
    }

    /* renamed from: n */
    public String m135418n() {
        return this.f128081j;
    }

    /* renamed from: o */
    public String m135419o() {
        return this.f128084m;
    }

    /* renamed from: p */
    public String[] m135420p() {
        return this.f128076e;
    }

    /* renamed from: q */
    public String[] m135421q() {
        return this.f128077f;
    }

    /* renamed from: r */
    public String m135422r() {
        return this.f128075d;
    }

    /* renamed from: s */
    public String m135423s() {
        return this.f128086o;
    }

    /* renamed from: t */
    public String[] m135424t() {
        return this.f128087p;
    }
}
