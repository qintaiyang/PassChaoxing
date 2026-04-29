package sm;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.network.ServerException;
import com.chaoxing.mobile.study.home.invitecode.C22168i;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResult;
import com.chaoxing.mobile.study.model.Data;
import com.fanzhou.loader.Data1;
import com.fanzhou.util.C26108n;
import de.C32518b;
import de.C32535s;
import ge.InterfaceC33345h;
import om.InterfaceC38256a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40074a {

    /* renamed from: a */
    public static C40074a f146069a = new C40074a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sm.a$a */
    public class a implements InterfaceC39534f<Data<InviteCodeData>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33345h f146070a;

        public a(final InterfaceC33345h val$callback) {
            this.f146070a = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Data<InviteCodeData>> call, Throwable t11) {
            this.f146070a.onFailure(t11);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Data<InviteCodeData>> call, C39533e0<Data<InviteCodeData>> response) {
            if (response.m160417g()) {
                Data<InviteCodeData> dataM160413a = response.m160413a();
                if (dataM160413a == null) {
                    dataM160413a = new Data<>();
                }
                this.f146070a.onResponse(dataM160413a);
                return;
            }
            this.f146070a.onFailure(new ServerException(response.m160414b()));
        }
    }

    /* renamed from: b */
    public static C40074a m162924b() {
        return f146069a;
    }

    /* renamed from: a */
    public void m162925a(LifecycleOwner owner, final String inviteCode, Observer<C32518b<Data>> observer) {
        ((InterfaceC38256a) C32535s.m132432d("https://apps.chaoxing.com/", true).m160426g(InterfaceC38256a.class)).m157957d(inviteCode).observe(owner, observer);
    }

    /* renamed from: c */
    public LiveData<C32518b<Data1<InviteCodeData>>> m162926c() {
        return ((InterfaceC38256a) C32535s.m132432d("https://apps.chaoxing.com/", true).m160426g(InterfaceC38256a.class)).m157967n(1);
    }

    /* renamed from: d */
    public void m162927d(final String uid, final InterfaceC33345h<Data<InviteCodeData>> callback) {
        ((InterfaceC38256a) C32535s.m132432d("https://apps.chaoxing.com/", true).m160426g(InterfaceC38256a.class)).m157965l(uid).mo160392i(new a(callback));
    }

    /* renamed from: e */
    public LiveData<C32518b<InviteCodeResult>> m162928e(String inviteCode) {
        return ((InterfaceC38256a) C32535s.m132430b().m135176k(new C22168i()).m135168c("https://apps.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157972s(inviteCode, "recovery");
    }

    /* renamed from: f */
    public void m162929f(LifecycleOwner owner, final String inviteCode, int loginId, int completeValue, int mustBindHome, Observer<C32518b<InviteCodeResult>> observer) {
        ((InterfaceC38256a) C32535s.m132430b().m135176k(new C22168i()).m135168c("https://apps.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157971r(inviteCode, loginId, completeValue, mustBindHome, C26108n.f100229c).observe(owner, observer);
    }

    /* renamed from: g */
    public void m162930g(LifecycleOwner owner, final String inviteCode, Observer<C32518b<InviteCodeResult>> observer) {
        ((InterfaceC38256a) C32535s.m132430b().m135176k(new C22168i()).m135168c("https://apps.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157974u(inviteCode).observe(owner, observer);
    }
}
