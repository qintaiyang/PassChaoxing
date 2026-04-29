package p243j1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6065o {

    /* renamed from: a */
    public final boolean f18799a;

    /* renamed from: b */
    public final String f18800b;

    /* renamed from: c */
    public final Object[] f18801c;

    /* renamed from: d */
    public final C6065o f18802d;

    /* renamed from: e */
    public String f18803e;

    public C6065o(C6065o c6065o, String str, Object... objArr) {
        this.f18799a = false;
        this.f18800b = str;
        this.f18801c = objArr;
        this.f18802d = c6065o;
        if (objArr.length == 0) {
            this.f18803e = str;
        }
    }

    /* renamed from: a */
    public String m20396a() {
        String str;
        Object[] objArr;
        String str2 = this.f18803e;
        if (str2 == null && (str = this.f18800b) != null && (objArr = this.f18801c) != null && objArr.length > 0) {
            str2 = String.format(str, objArr);
            if (this.f18802d != null) {
                str2 = str2 + "; " + this.f18802d.m20396a();
            }
            this.f18803e = str2;
        }
        return str2;
    }

    /* renamed from: b */
    public boolean m20397b() {
        return this.f18799a;
    }

    public C6065o(boolean z9, String str, Object... objArr) {
        this.f18799a = z9;
        this.f18800b = str;
        this.f18801c = objArr;
        this.f18802d = null;
        if (objArr.length == 0) {
            this.f18803e = str;
        }
    }
}
