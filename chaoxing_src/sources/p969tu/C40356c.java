package p969tu;

import ae.C0133a;
import android.content.Context;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.monitor.api.C23423a;
import com.chaoxing.monitor.utils.C23439f;
import com.chaoxing.xingyun.apm.bean.ApmCheckResponse;
import com.chaoxing.xingyun.apm.bean.ApmNetData;
import com.chaoxing.xingyun.apm.recorder.C25191a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import mu.C37817a;
import p695ju.C35204b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tu.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40356c {

    /* renamed from: c */
    public static final long f147110c = 60000;

    /* renamed from: d */
    public static volatile C40356c f147111d;

    /* renamed from: a */
    public ScheduledThreadPoolExecutor f147112a;

    /* renamed from: b */
    public final Runnable f147113b = new Runnable() { // from class: tu.b
        @Override // java.lang.Runnable
        public final void run() {
            C40356c.m163954a(this.f147109a);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tu.c$a */
    public class a implements InterfaceC39534f<ApmCheckResponse> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ApmCheckResponse> call, C39533e0<ApmCheckResponse> response) {
            if (response != null && response.m160417g() && response.m160413a() != null && "success".equals(response.m160413a().getType()) && response.m160413a().getData() == 1) {
                C40356c.this.m163963j();
                C25191a.m102880e(C35204b.m140027d());
                C40356c.this.f147112a = new ScheduledThreadPoolExecutor(1);
                C40356c.this.f147112a.scheduleAtFixedRate(C40356c.this.f147113b, 10000L, 60000L, TimeUnit.MILLISECONDS);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ApmCheckResponse> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tu.c$b */
    public class b implements InterfaceC39534f<DataModel<String>> {

        /* renamed from: a */
        public final /* synthetic */ C40354a f147115a;

        /* renamed from: b */
        public final /* synthetic */ Context f147116b;

        public b(final C40354a val$apmNetSupplier, final Context val$appContext) {
            this.f147115a = val$apmNetSupplier;
            this.f147116b = val$appContext;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<DataModel<String>> call, Throwable t11) {
            this.f147115a.mo163946a(this.f147116b);
            C37817a.m155575a("report failed:" + t11.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<DataModel<String>> call, C39533e0<DataModel<String>> response) {
            if (response.m160417g() && response.m160413a() != null && response.m160413a().getResult() == 1) {
                this.f147115a.mo163948c(this.f147116b);
            } else {
                this.f147115a.mo163946a(this.f147116b);
            }
        }
    }

    /* renamed from: e */
    public final void m163960e() {
        C23423a.m94034d(m163958f(null), C23439f.f86717c).mo160392i(new a());
    }

    /* renamed from: f */
    public static Map<String, String> m163958f(List<Object> data) {
        HashMap map = new HashMap();
        map.put("secretId", C23439f.f86715a);
        map.put("timestamp", System.currentTimeMillis() + "");
        map.put("version", C23439f.f86717c);
        if (data != null) {
            map.put("params", C0133a.m642g(data));
        }
        String strM94073a = C23439f.m94073a(C23439f.f86716b, map);
        map.remove("version");
        map.put("signature", strM94073a);
        return map;
    }

    /* renamed from: g */
    public static C40356c m163959g() {
        if (f147111d == null) {
            synchronized (C40356c.class) {
                try {
                    if (f147111d == null) {
                        f147111d = new C40356c();
                    }
                } finally {
                }
            }
        }
        return f147111d;
    }

    /* renamed from: j */
    public void m163963j() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f147112a;
        if (scheduledThreadPoolExecutor != null && !scheduledThreadPoolExecutor.isShutdown()) {
            this.f147112a.shutdownNow();
        }
        this.f147112a = null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m163954a(C40356c c40356c) {
        c40356c.getClass();
        try {
            c40356c.m163961h();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: h */
    public final void m163961h() {
        Context contextM140027d = C35204b.m140027d();
        ArrayList arrayList = new ArrayList();
        C40354a c40354a = new C40354a();
        ApmNetData apmNetDataM163953h = c40354a.mo163947b(contextM140027d);
        if (apmNetDataM163953h != null) {
            arrayList.add(apmNetDataM163953h);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        c40354a.mo163949d(contextM140027d);
        C23423a.m94031a(m163958f(arrayList), C23439f.f86717c).mo160392i(new b(c40354a, contextM140027d));
    }

    /* renamed from: i */
    public void m163962i() {
        m163960e();
    }
}
