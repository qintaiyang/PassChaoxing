package tt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40352c {

    /* renamed from: f */
    public static final int f147093f = 0;

    /* renamed from: g */
    public static final int f147094g = 1;

    /* renamed from: a */
    public int f147095a = 0;

    /* renamed from: b */
    public int f147096b;

    /* renamed from: c */
    public int f147097c;

    /* renamed from: d */
    public String f147098d;

    /* renamed from: e */
    public String f147099e;

    public C40352c(int category, String name, int value) {
        this.f147096b = category;
        this.f147098d = name;
        this.f147097c = value;
    }

    /* renamed from: a */
    public int m163920a() {
        return this.f147096b;
    }

    /* renamed from: b */
    public String m163921b() {
        return this.f147098d;
    }

    /* renamed from: c */
    public int m163922c() {
        return this.f147097c;
    }

    /* renamed from: d */
    public String m163923d() {
        return this.f147099e;
    }

    /* renamed from: e */
    public int m163924e() {
        return this.f147095a;
    }

    /* renamed from: f */
    public void m163925f(int category) {
        this.f147096b = category;
    }

    /* renamed from: g */
    public void m163926g(String name) {
        this.f147098d = name;
    }

    /* renamed from: h */
    public void m163927h(int valueInt) {
        this.f147097c = valueInt;
        this.f147095a = 0;
    }

    /* renamed from: i */
    public void m163928i(String valueString) {
        this.f147099e = valueString;
        this.f147095a = 1;
    }

    /* renamed from: j */
    public void m163929j(int valueType) {
        this.f147095a = valueType;
    }

    public C40352c(int category, String name, String value) {
        this.f147096b = category;
        this.f147098d = name;
        this.f147099e = value;
    }
}
