package cn.fly.verify;

/* renamed from: cn.fly.verify.ak */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3051ak {

    /* renamed from: a */
    private static C3051ak f4807a;

    /* renamed from: b */
    private String f4808b;

    /* renamed from: a */
    public static C3051ak m5477a() {
        if (f4807a == null) {
            f4807a = new C3051ak();
        }
        return f4807a;
    }

    /* renamed from: a */
    public void m5478a(int i9) {
        String str;
        if (i9 == 1) {
            str = "CMCC";
        } else if (i9 == 2) {
            str = "CUCC";
        } else if (i9 != 3) {
            return;
        } else {
            str = "CTCC";
        }
        this.f4808b = str;
    }

    private C3051ak() {
    }
}
