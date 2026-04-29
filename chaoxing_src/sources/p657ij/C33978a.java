package p657ij;

import ae.C0133a;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.live.bean.response.LivePwd;
import com.chaoxing.mobile.live.bean.response.PwdVerification;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p603gj.InterfaceC33361a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ij.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C33978a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ij.a$a */
    public class a extends AbstractC33340c<PwdVerification> {
        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public PwdVerification mo879a(ResponseBody responseBody) throws IOException {
            return (PwdVerification) C0133a.m637b(responseBody.string(), PwdVerification.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ij.a$b */
    public class b extends AbstractC33340c<LivePwd> {
        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LivePwd mo879a(ResponseBody responseBody) throws IOException {
            return (LivePwd) C0133a.m637b(responseBody.string(), LivePwd.class);
        }
    }

    /* renamed from: a */
    public static LiveData<C32518b<LivePwd>> m137254a(String liveId, String pwd) {
        return ((InterfaceC33361a) C32535s.m132429a().m135176k(new b()).m135168c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135205b(liveId, pwd);
    }

    /* renamed from: b */
    public static LiveData<C32518b<PwdVerification>> m137255b(String liveId) {
        return ((InterfaceC33361a) C32535s.m132429a().m135176k(new a()).m135168c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135204a(liveId);
    }
}
