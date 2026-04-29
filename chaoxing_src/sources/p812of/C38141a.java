package p812of;

import ae.C0133a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.clouddisk.bean.IllegalParams;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import java.util.List;
import p047bk.C2986a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: of.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38141a {

    /* renamed from: a */
    public static volatile C38141a f140852a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: of.a$a */
    public class a implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f140853a;

        /* renamed from: b */
        public final /* synthetic */ String f140854b;

        /* renamed from: c */
        public final /* synthetic */ String f140855c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: of.a$a$a, reason: collision with other inner class name */
        public class C42276a implements InterfaceC39534f<String> {
            public C42276a() {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
                C6335d.m22919d().mo22952m(t11.getMessage());
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
                if (response.m160417g()) {
                    C6335d.m22919d().mo22952m(response.m160413a());
                }
            }
        }

        public a(final String val$puid, final String val$fid, final String val$fileArray) {
            this.f140853a = val$puid;
            this.f140854b = val$fid;
            this.f140855c = val$fileArray;
        }

        /* renamed from: a */
        public Boolean m157020a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140570h1(this.f140853a, this.f140854b, this.f140855c).mo160392i(new C42276a());
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM157020a = m157020a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM157020a;
        }
    }

    /* renamed from: b */
    public static C38141a m157018b() {
        if (f140852a == null) {
            synchronized (C38141a.class) {
                try {
                    if (f140852a == null) {
                        f140852a = new C38141a();
                    }
                } finally {
                }
            }
        }
        return f140852a;
    }

    /* renamed from: a */
    public void m157019a(String puid, String fid, List<IllegalParams> list) {
        C40496a.m164886b().mo31222a(new a(puid, fid, C0133a.m642g(list))).execute();
    }
}
