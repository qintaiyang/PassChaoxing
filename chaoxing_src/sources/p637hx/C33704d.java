package p637hx;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33704d {

    /* renamed from: a */
    public final byte[] f129016a;

    /* renamed from: b */
    public int f129017b;

    /* renamed from: c */
    public final String f129018c;

    /* renamed from: d */
    public final List<byte[]> f129019d;

    /* renamed from: e */
    public final String f129020e;

    /* renamed from: f */
    public Integer f129021f;

    /* renamed from: g */
    public Integer f129022g;

    /* renamed from: h */
    public Object f129023h;

    /* renamed from: i */
    public final int f129024i;

    /* renamed from: j */
    public final int f129025j;

    /* renamed from: k */
    public final int f129026k;

    public C33704d(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1, 0);
    }

    public C33704d(byte[] bArr, String str, List<byte[]> list, String str2, int i11) {
        this(bArr, str, list, str2, -1, -1, i11);
    }

    /* renamed from: a */
    public List<byte[]> m136488a() {
        return this.f129019d;
    }

    /* renamed from: b */
    public String m136489b() {
        return this.f129020e;
    }

    /* renamed from: c */
    public Integer m136490c() {
        return this.f129022g;
    }

    /* renamed from: d */
    public Integer m136491d() {
        return this.f129021f;
    }

    /* renamed from: e */
    public int m136492e() {
        return this.f129017b;
    }

    /* renamed from: f */
    public Object m136493f() {
        return this.f129023h;
    }

    /* renamed from: g */
    public byte[] m136494g() {
        return this.f129016a;
    }

    /* renamed from: h */
    public int m136495h() {
        return this.f129024i;
    }

    /* renamed from: i */
    public int m136496i() {
        return this.f129025j;
    }

    /* renamed from: j */
    public int m136497j() {
        return this.f129026k;
    }

    /* renamed from: k */
    public String m136498k() {
        return this.f129018c;
    }

    /* renamed from: l */
    public boolean m136499l() {
        return this.f129024i >= 0 && this.f129025j >= 0;
    }

    /* renamed from: m */
    public void m136500m(Integer num) {
        this.f129022g = num;
    }

    /* renamed from: n */
    public void m136501n(Integer num) {
        this.f129021f = num;
    }

    /* renamed from: o */
    public void m136502o(int i11) {
        this.f129017b = i11;
    }

    /* renamed from: p */
    public void m136503p(Object obj) {
        this.f129023h = obj;
    }

    public C33704d(byte[] bArr, String str, List<byte[]> list, String str2, int i11, int i12) {
        this(bArr, str, list, str2, i11, i12, 0);
    }

    public C33704d(byte[] bArr, String str, List<byte[]> list, String str2, int i11, int i12, int i13) {
        this.f129016a = bArr;
        this.f129017b = bArr == null ? 0 : bArr.length * 8;
        this.f129018c = str;
        this.f129019d = list;
        this.f129020e = str2;
        this.f129024i = i12;
        this.f129025j = i11;
        this.f129026k = i13;
    }
}
