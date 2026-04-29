package ai;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.participate.TopicListLong;
import com.chaoxing.mobile.group.participate.ireply.TopicListReply;
import com.chaoxing.mobile.group.participate.replyme.TopicListReplyMe;
import com.fanzhou.p294to.TData;
import de.C32518b;
import de.C32535s;
import p047bk.C2989d;
import p1157zh.InterfaceC41941b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ai.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0153f {

    /* renamed from: a */
    public static C0153f f632a;

    /* renamed from: a */
    public static C0153f m868a() {
        if (f632a == null) {
            synchronized (C0153f.class) {
                try {
                    if (f632a == null) {
                        f632a = new C0153f();
                    }
                } finally {
                }
            }
        }
        return f632a;
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<TopicListReply>>> m869b(String uid, int maxW, String bbsid, String mLastValue) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169771a(uid, maxW, bbsid, mLastValue);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<TopicListReplyMe>>> m870c(String puid, String bbsid, long mLastValue) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169778d0(puid, bbsid, mLastValue);
    }

    /* renamed from: d */
    public LiveData<C32518b<TData<TopicListLong>>> m871d(String puid, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169772a0(puid, bbsid);
    }
}
