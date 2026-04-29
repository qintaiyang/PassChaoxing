package cn.fly.verify;

/* renamed from: cn.fly.verify.ak */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3567ak {

    /* renamed from: a */
    private static C3567ak f6514a;

    /* renamed from: b */
    private String f6515b;

    /* renamed from: a */
    public static C3567ak m8768a() {
        if (f6514a == null) {
            f6514a = new C3567ak();
        }
        return f6514a;
    }

    /* renamed from: a */
    public void m8769a(int i11) {
        String str;
        if (i11 == 1) {
            str = "CMCC";
        } else if (i11 == 2) {
            str = "CUCC";
        } else if (i11 != 3) {
            return;
        } else {
            str = "CTCC";
        }
        this.f6515b = str;
    }

    private C3567ak() {
    }
}
