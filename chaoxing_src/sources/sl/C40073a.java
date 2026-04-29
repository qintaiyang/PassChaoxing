package sl;

import ae.C0133a;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.rklive.bean.response.LivePwd;
import com.chaoxing.mobile.rklive.bean.response.PwdVerification;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p889ql.InterfaceC39299a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C40073a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sl.a$a */
    public class a extends AbstractC33340c<PwdVerification> {
        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public PwdVerification mo879a(ResponseBody responseBody) throws IOException {
            return (PwdVerification) C0133a.m637b(responseBody.string(), PwdVerification.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sl.a$b */
    public class b extends AbstractC33340c<LivePwd> {
        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LivePwd mo879a(ResponseBody responseBody) throws IOException {
            return (LivePwd) C0133a.m637b(responseBody.string(), LivePwd.class);
        }
    }

    /* renamed from: a */
    public static LiveData<C32518b<LivePwd>> m162920a(String liveId, String pwd) {
        return ((InterfaceC39299a) C32535s.m132429a().m135176k(new b()).m135168c("https://zhibo.chaoxing.com/").m160426g(InterfaceC39299a.class)).m159999b(liveId, pwd);
    }

    /* renamed from: b */
    public static LiveData<C32518b<PwdVerification>> m162921b(String liveId) {
        return ((InterfaceC39299a) C32535s.m132429a().m135176k(new a()).m135168c("https://live.chaoxing.com/").m160426g(InterfaceC39299a.class)).m159998a(liveId);
    }
}
