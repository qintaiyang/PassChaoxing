package p497cs;

import bs.InterfaceC3015a;
import com.chaoxing.android.log.C6335d;
import p678j9.C35095f;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import s80.C40033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cs.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32298a {

    /* renamed from: a */
    public static volatile C32298a f124748a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cs.a$a */
    public class a implements InterfaceC39534f<String> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
            if (c39533e0 != null) {
                if (c39533e0.m160417g()) {
                    C6335d.m22919d().mo22952m("CStatistics success");
                } else {
                    C6335d.m22919d().mo22952m("CStatistics fail");
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
            C6335d.m22919d().mo22905d("CStatistics error:", th2.toString());
        }
    }

    /* renamed from: a */
    public static C32298a m131641a() {
        if (f124748a == null) {
            synchronized (C32298a.class) {
                try {
                    if (f124748a == null) {
                        f124748a = new C32298a();
                    }
                } finally {
                }
            }
        }
        return f124748a;
    }

    /* renamed from: b */
    public void m131642b(String str) {
        ((InterfaceC3015a) C35095f.m139223e(InterfaceC3015a.f3267a).m140454g(C40033c.m162728f()).m140462o(InterfaceC3015a.class)).m4585a(str).mo160392i(new a());
    }
}
