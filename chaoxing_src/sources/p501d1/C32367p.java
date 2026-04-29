package p501d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32367p {

    /* renamed from: a */
    public final int f125108a;

    /* renamed from: b */
    public final int f125109b;

    /* renamed from: e */
    public boolean f125112e;

    /* renamed from: d */
    public final StringBuilder f125111d = new StringBuilder();

    /* renamed from: c */
    public int f125110c = 0;

    /* renamed from: a */
    public String m131888a() {
        return this.f125111d.length() != 0 ? this.f125111d.substring(1) : "";
    }

    /* renamed from: b */
    public void m131889b(String str, int i11) {
        int i12 = this.f125109b;
        if (i11 < i12 || i11 >= i12 + this.f125108a) {
            return;
        }
        if (!str.equals("arg" + this.f125110c)) {
            this.f125112e = true;
        }
        this.f125111d.append(',');
        this.f125111d.append(str);
        this.f125110c++;
    }

    public C32367p(int i11, int i12) {
        this.f125109b = i11;
        this.f125108a = i12;
        this.f125112e = i12 == 0;
    }
}
