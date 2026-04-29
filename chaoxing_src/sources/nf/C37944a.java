package nf;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.clouddisk.bean.CloudApplyRecordResponse;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37944a {

    /* renamed from: a */
    public static C37944a f140182a;

    /* renamed from: a */
    public static synchronized C37944a m156276a() {
        try {
            if (f140182a == null) {
                f140182a = new C37944a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f140182a;
    }

    /* renamed from: b */
    public LiveData<C32518b<CloudApplyRecordResponse>> m156277b(String fid, MirrorConfig mirror, int auditType) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140507G(fid, AccountManager.m97946E().m97969F().getPuid(), auditType);
    }
}
