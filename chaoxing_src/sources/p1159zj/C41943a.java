package p1159zj;

import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.library.network.ServerException;
import com.chaoxing.study.account.PassportResult;
import de.C32535s;
import ge.InterfaceC33345h;
import p1124yj.InterfaceC41642a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41943a {

    /* renamed from: a */
    public static volatile C41943a f152308a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zj.a$a */
    public class a implements InterfaceC39534f<PassportResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f152309a;

        public a(final InterfaceC33345h val$callback) {
            this.f152309a = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<PassportResult> call, Throwable t11) {
            InterfaceC33345h interfaceC33345h = this.f152309a;
            if (interfaceC33345h != null) {
                interfaceC33345h.onFailure(t11);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<PassportResult> call, C39533e0<PassportResult> response) {
            if (response.m160417g()) {
                if (response.m160413a() != null) {
                    InterfaceC33345h interfaceC33345h = this.f152309a;
                    if (interfaceC33345h != null) {
                        interfaceC33345h.onResponse(response.m160413a());
                        return;
                    }
                    return;
                }
                InterfaceC33345h interfaceC33345h2 = this.f152309a;
                if (interfaceC33345h2 != null) {
                    interfaceC33345h2.onFailure(new ApiDataEmptyException());
                    return;
                }
                return;
            }
            InterfaceC33345h interfaceC33345h3 = this.f152309a;
            if (interfaceC33345h3 != null) {
                interfaceC33345h3.onFailure(new ServerException(response.m160414b()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zj.a$b */
    public class b implements InterfaceC39534f<PassportResult> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f152311a;

        public b(final InterfaceC33345h val$callback) {
            this.f152311a = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<PassportResult> call, Throwable t11) {
            InterfaceC33345h interfaceC33345h = this.f152311a;
            if (interfaceC33345h != null) {
                interfaceC33345h.onFailure(t11);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<PassportResult> call, C39533e0<PassportResult> response) {
            if (response.m160417g()) {
                if (response.m160413a() != null) {
                    InterfaceC33345h interfaceC33345h = this.f152311a;
                    if (interfaceC33345h != null) {
                        interfaceC33345h.onResponse(response.m160413a());
                        return;
                    }
                    return;
                }
                InterfaceC33345h interfaceC33345h2 = this.f152311a;
                if (interfaceC33345h2 != null) {
                    interfaceC33345h2.onFailure(new ApiDataEmptyException());
                    return;
                }
                return;
            }
            InterfaceC33345h interfaceC33345h3 = this.f152311a;
            if (interfaceC33345h3 != null) {
                interfaceC33345h3.onFailure(new ServerException(response.m160414b()));
            }
        }
    }

    /* renamed from: a */
    public static C41943a m169823a() {
        if (f152308a == null) {
            synchronized (C41943a.class) {
                try {
                    if (f152308a == null) {
                        f152308a = new C41943a();
                    }
                } finally {
                }
            }
        }
        return f152308a;
    }

    /* renamed from: b */
    public void m169824b(String token, String opToken, String operator, String ip2, InterfaceC33345h<PassportResult> callback) {
        try {
            ((InterfaceC41642a) C32535s.m132429a().m135171f(15000L).m135177l(30000L).m135180o(30000L).m135168c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC41642a.class)).m168629a(token, opToken, operator, ip2).mo160392i(new a(callback));
        } catch (Throwable th2) {
            th2.printStackTrace();
            if (callback != null) {
                callback.onFailure(th2);
            }
        }
    }

    /* renamed from: c */
    public void m169825c(String token, String opToken, String operator, String ip2, InterfaceC33345h<PassportResult> callback) {
        try {
            ((InterfaceC41642a) C32535s.m132429a().m135171f(15000L).m135177l(30000L).m135180o(30000L).m135168c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC41642a.class)).m168630b(token, opToken, operator, ip2).mo160392i(new b(callback));
        } catch (Throwable th2) {
            th2.printStackTrace();
            if (callback != null) {
                callback.onFailure(th2);
            }
        }
    }
}
