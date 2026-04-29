package nf;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCommonListResponse;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nf.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37947d {
    /* renamed from: a */
    public LiveData<C32518b<CloudBaseResponse>> m156295a(MirrorConfig mirror, String resids) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140566g0(AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: b */
    public LiveData<C32518b<CloudBaseResponse>> m156296b(MirrorConfig mirror, String resids) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140601t(AccountManager.m97946E().m97969F().getPuid(), resids);
    }

    /* renamed from: c */
    public LiveData<C32518b<CloudCommonListResponse>> m156297c(int page, int size, MirrorConfig mirror) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140591o1(AccountManager.m97946E().m97969F().getPuid(), page, size);
    }

    /* renamed from: d */
    public LiveData<C32518b<CloudBaseResponse>> m156298d(MirrorConfig mirror, String resids) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140584m0(AccountManager.m97946E().m97969F().getPuid(), resids);
    }
}
