package ai;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import de.C32518b;
import de.C32535s;
import java.util.Map;
import p047bk.C2989d;
import p1157zh.InterfaceC41941b;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ai.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0148a {

    /* renamed from: a */
    public static C0148a f501a;

    /* renamed from: c */
    public static C0148a m757c() {
        if (f501a == null) {
            synchronized (C0148a.class) {
                try {
                    if (f501a == null) {
                        f501a = new C0148a();
                    }
                } finally {
                }
            }
        }
        return f501a;
    }

    /* renamed from: a */
    public LiveData<C32518b<TData>> m758a(String uuid, String url) {
        return ((InterfaceC41941b) C32535s.m132434f("https://statisticyd.chaoxing.com/").m160426g(InterfaceC41941b.class)).m169774b0(C40111a.f146200j, uuid, url);
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<Group>>> m759b(String bbsid, int mContentImgMaxW, Map<String, Object> paramMap) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169804q0(AccountManager.m97946E().m97969F().getPuid(), bbsid, mContentImgMaxW, paramMap);
    }
}
