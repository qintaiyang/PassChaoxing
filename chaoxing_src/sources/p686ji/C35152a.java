package p686ji;

import ae.C0133a;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.intelligentclassroom.bean.ConnectCodeInfo;
import com.chaoxing.mobile.intelligentclassroom.bean.ConnectCodeValidateInfo;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p628hi.InterfaceC33637a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ji.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C35152a {

    /* renamed from: a */
    public static volatile C35152a f132747a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ji.a$a */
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
    /* renamed from: ji.a$b */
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
    public static C35152a m139504b() {
        if (f132747a == null) {
            synchronized (C35152a.class) {
                try {
                    if (f132747a == null) {
                        f132747a = new C35152a();
                    }
                } finally {
                }
            }
        }
        return f132747a;
    }

    /* renamed from: a */
    public LiveData<C32518b<String>> m139505a(String status) {
        return ((InterfaceC33637a) C32535s.m132429a().m135168c("https://x.chaoxing.com/").m160426g(InterfaceC33637a.class)).m136001b(status);
    }

    /* renamed from: c */
    public LiveData<C32518b<ConnectCodeInfo>> m139506c() {
        return ((InterfaceC33637a) C32535s.m132429a().m135176k(new a()).m135168c("https://x.chaoxing.com/").m160426g(InterfaceC33637a.class)).m136000a();
    }

    /* renamed from: d */
    public LiveData<C32518b<ConnectCodeValidateInfo>> m139507d(int connectCode) {
        return ((InterfaceC33637a) C32535s.m132429a().m135176k(new b()).m135168c("https://x.chaoxing.com/").m160426g(InterfaceC33637a.class)).m136003d(connectCode);
    }
}
