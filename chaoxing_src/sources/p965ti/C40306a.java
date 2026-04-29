package p965ti;

import ae.C0133a;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.ConnectCodeInfo;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.ConnectCodeValidateInfo;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p815oi.InterfaceC38150a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ti.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C40306a {

    /* renamed from: a */
    public static volatile C40306a f146847a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ti.a$a */
    public class a extends AbstractC33340c<ConnectCodeInfo> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ConnectCodeInfo mo879a(ResponseBody responseBody) throws IOException {
            return (ConnectCodeInfo) C0133a.m637b(responseBody.string(), ConnectCodeInfo.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ti.a$b */
    public class b extends AbstractC33340c<ConnectCodeValidateInfo> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ConnectCodeValidateInfo mo879a(ResponseBody responseBody) throws IOException {
            return (ConnectCodeValidateInfo) C0133a.m637b(responseBody.string(), ConnectCodeValidateInfo.class);
        }
    }

    /* renamed from: b */
    public static C40306a m163681b() {
        if (f146847a == null) {
            synchronized (C40306a.class) {
                try {
                    if (f146847a == null) {
                        f146847a = new C40306a();
                    }
                } finally {
                }
            }
        }
        return f146847a;
    }

    /* renamed from: a */
    public LiveData<C32518b<String>> m163682a(String status) {
        return ((InterfaceC38150a) C32535s.m132429a().m135168c("https://x.chaoxing.com/").m160426g(InterfaceC38150a.class)).m157071b(status);
    }

    /* renamed from: c */
    public LiveData<C32518b<ConnectCodeInfo>> m163683c() {
        return ((InterfaceC38150a) C32535s.m132429a().m135176k(new a()).m135168c("https://x.chaoxing.com/").m160426g(InterfaceC38150a.class)).m157070a();
    }

    /* renamed from: d */
    public LiveData<C32518b<ConnectCodeValidateInfo>> m163684d(int connectCode) {
        return ((InterfaceC38150a) C32535s.m132429a().m135176k(new b()).m135168c("https://x.chaoxing.com/").m160426g(InterfaceC38150a.class)).m157073d(connectCode);
    }
}
