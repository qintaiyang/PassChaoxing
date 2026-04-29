package p179d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5685p {

    /* renamed from: a */
    public final int f17451a;

    /* renamed from: b */
    public final int f17452b;

    /* renamed from: e */
    public boolean f17455e;

    /* renamed from: d */
    public final StringBuilder f17454d = new StringBuilder();

    /* renamed from: c */
    public int f17453c = 0;

    /* renamed from: a */
    public String m19133a() {
        return this.f17454d.length() != 0 ? this.f17454d.substring(1) : "";
    }

    /* renamed from: b */
    public void m19134b(String str, int i9) {
        int i10 = this.f17452b;
        if (i9 < i10 || i9 >= i10 + this.f17451a) {
            return;
        }
        if (!str.equals("arg" + this.f17453c)) {
            this.f17455e = true;
        }
        this.f17454d.append(',');
        this.f17454d.append(str);
        this.f17453c++;
    }

    public C5685p(int i9, int i10) {
        this.f17452b = i9;
        this.f17451a = i10;
        this.f17455e = i10 == 0;
    }
}
