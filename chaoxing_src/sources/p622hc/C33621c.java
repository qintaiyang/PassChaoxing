package p622hc;

import android.content.ComponentName;
import android.os.IBinder;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.InterfaceC6758b;
import com.chaoxing.http.module.AbstractHttpAsyncService;
import java.util.concurrent.Future;
import okhttp3.Request;
import okhttp3.Response;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hc.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33621c extends AbstractServiceConnectionC33619a implements InterfaceC6758b {

    /* renamed from: h */
    public static final String f128444h = "httpAsyncClientProvider";

    /* renamed from: g */
    public InterfaceC6758b f128445g;

    @Override // p622hc.AbstractServiceConnectionC33619a
    /* renamed from: h */
    public String mo135940h() {
        return C0112b.m560a() + ".HttpAsyncService";
    }

    @Override // com.chaoxing.core.InterfaceC6758b
    /* renamed from: a */
    public void mo24566a(Request request, InterfaceC6758b.a callback) {
        C6335d.m22919d().mo22910v(f128444h, "execute httpAsyncClient.execute(request, callback)");
        this.f128445g.mo24566a(request, callback);
    }

    @Override // com.chaoxing.core.InterfaceC6758b
    /* renamed from: b */
    public Future<Response> mo24567b(Request request) {
        C6335d.m22919d().mo22910v(f128444h, "execute httpAsyncClient.execute(request)");
        return this.f128445g.mo24567b(request);
    }

    @Override // com.chaoxing.core.InterfaceC6758b
    /* renamed from: c */
    public void mo24568c(Request request, Object attachment, InterfaceC6758b.a callback) {
        C6335d.m22919d().mo22910v(f128444h, "execute httpAsyncClient.execute(request, attachment, callback);");
        this.f128445g.mo24568c(request, attachment, callback);
    }

    @Override // p622hc.AbstractServiceConnectionC33619a, com.chaoxing.core.InterfaceC6758b
    public boolean isReady() {
        InterfaceC6758b interfaceC6758b;
        if (super.isReady() && (interfaceC6758b = this.f128445g) != null && interfaceC6758b.isReady()) {
            return true;
        }
        return false;
    }

    @Override // p622hc.AbstractServiceConnectionC33619a, android.content.ServiceConnection
    public void onServiceConnected(ComponentName className, IBinder service) {
        super.onServiceConnected(className, service);
        C6335d.m22919d().mo22910v(f128444h, "onServiceConnected  (HttpAsyncClientBinder) service");
        this.f128445g = ((AbstractHttpAsyncService.BinderC7485b) service).m27853a();
    }

    @Override // p622hc.AbstractServiceConnectionC33619a, android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName arg0) {
        C6335d.m22919d().mo22910v(f128444h, "onServiceDisconnected");
        super.onServiceDisconnected(arg0);
    }
}
