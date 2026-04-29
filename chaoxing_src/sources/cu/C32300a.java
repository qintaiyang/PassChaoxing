package cu;

import android.app.Application;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32300a {

    /* renamed from: c */
    public static C32300a f124752c;

    /* renamed from: a */
    public Application f124753a;

    /* renamed from: b */
    public InterfaceC32301b f124754b;

    /* renamed from: a */
    public static C32300a m131644a() {
        return f124752c;
    }

    /* renamed from: c */
    public static C32300a m131645c(Application application, InterfaceC32301b interfaceC32301b) {
        if (f124752c == null) {
            synchronized (C32300a.class) {
                try {
                    if (f124752c == null) {
                        f124752c = new C32300a(application, interfaceC32301b);
                    }
                } finally {
                }
            }
        }
        return f124752c;
    }

    /* renamed from: b */
    public InterfaceC32301b m131646b() {
        return this.f124754b;
    }

    public C32300a(Application application, InterfaceC32301b interfaceC32301b) {
        this.f124753a = application;
        this.f124754b = interfaceC32301b;
    }
}
