package p636hw;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hw.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33700b {

    /* renamed from: b */
    public static C33700b f129003b;

    /* renamed from: a */
    public InterfaceC33699a f129004a;

    /* renamed from: a */
    public static C33700b m136435a() {
        if (f129003b == null) {
            synchronized (C33700b.class) {
                try {
                    if (f129003b == null) {
                        f129003b = new C33700b();
                    }
                } finally {
                }
            }
        }
        return f129003b;
    }

    /* renamed from: b */
    public InterfaceC33699a m136436b() {
        return this.f129004a;
    }

    /* renamed from: c */
    public void m136437c(InterfaceC33699a mWebCallBack) {
        this.f129004a = mWebCallBack;
    }
}
