package p670j1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C35025o {

    /* renamed from: a */
    public final boolean f132489a;

    /* renamed from: b */
    public final String f132490b;

    /* renamed from: c */
    public final Object[] f132491c;

    /* renamed from: d */
    public final C35025o f132492d;

    /* renamed from: e */
    public String f132493e;

    public C35025o(C35025o c35025o, String str, Object... objArr) {
        this.f132489a = false;
        this.f132490b = str;
        this.f132491c = objArr;
        this.f132492d = c35025o;
        if (objArr.length == 0) {
            this.f132493e = str;
        }
    }

    /* renamed from: a */
    public String m139047a() {
        String str;
        Object[] objArr;
        String str2 = this.f132493e;
        if (str2 == null && (str = this.f132490b) != null && (objArr = this.f132491c) != null && objArr.length > 0) {
            str2 = String.format(str, objArr);
            if (this.f132492d != null) {
                str2 = str2 + "; " + this.f132492d.m139047a();
            }
            this.f132493e = str2;
        }
        return str2;
    }

    /* renamed from: b */
    public boolean m139048b() {
        return this.f132489a;
    }

    public C35025o(boolean z11, String str, Object... objArr) {
        this.f132489a = z11;
        this.f132490b = str;
        this.f132491c = objArr;
        this.f132492d = null;
        if (objArr.length == 0) {
            this.f132493e = str;
        }
    }
}
