package dm;

import com.bangcle.everisk.core.CallBack;
import com.bangcle.everisk.core.RiskStubAPI;
import com.bangcle.everisk.core.Type;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C13476g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32631a {

    /* renamed from: c */
    public static final String f126020c = "BangcleHelper";

    /* renamed from: d */
    public static volatile C32631a f126021d;

    /* renamed from: a */
    public boolean f126022a;

    /* renamed from: b */
    public Map<String, InterfaceC32632b> f126023b = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dm.a$a */
    public class a implements CallBack {
        public a() {
        }

        @Override // com.bangcle.everisk.core.CallBack
        public void onResult(Type type, Object o11) {
            Iterator it = C32631a.this.f126023b.values().iterator();
            while (it.hasNext()) {
                ((InterfaceC32632b) it.next()).onResult(type, o11);
                C6335d.m22919d().m23008u().mo22905d(C32631a.f126020c, "everisk onResult: " + type.name() + " " + C40262a.m163454g(o11));
            }
        }
    }

    /* renamed from: c */
    public static C32631a m132623c() {
        if (f126021d == null) {
            synchronized (C32631a.class) {
                try {
                    if (f126021d == null) {
                        f126021d = new C32631a();
                    }
                } finally {
                }
            }
        }
        return f126021d;
    }

    /* renamed from: b */
    public void m132624b(String id2, InterfaceC32632b emulatorCallback) {
        if (this.f126023b.containsKey(id2)) {
            return;
        }
        this.f126023b.put(id2, emulatorCallback);
    }

    /* renamed from: e */
    public final void m132626e(Type type) {
        RiskStubAPI.registerService(new a(), type);
    }

    /* renamed from: f */
    public void m132627f(String id2) {
        this.f126023b.remove(id2);
    }

    /* renamed from: d */
    public void m132625d() {
        C6335d.m22919d().m23008u().mo22905d(f126020c, "everisk initBangcle: " + this.f126022a);
        if (!this.f126022a) {
            for (Type type : Type.values()) {
                m132626e(type);
            }
            this.f126022a = RiskStubAPI.initBangcleEverisk(C8104e.m30969l().m30979m(), C13476g.f46366h);
            C6335d.m22919d().m23008u().mo22905d(f126020c, "everisk initBangcle: " + this.f126022a);
        }
    }
}
