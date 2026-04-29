package nf;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.clouddisk.bean.CloudListResponse;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nf.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37950g {

    /* renamed from: a */
    public static volatile C37950g f140198a;

    /* renamed from: c */
    public static C37950g m156311c() {
        if (f140198a == null) {
            synchronized (C37950g.class) {
                try {
                    if (f140198a == null) {
                        f140198a = new C37950g();
                    }
                } finally {
                }
            }
        }
        return f140198a;
    }

    /* renamed from: a */
    public LiveData<C32518b<CloudListResponse>> m156312a(String resid, MirrorConfig mirror) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140612y0(resid, AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: b */
    public LiveData<C32518b<CloudListResponse>> m156313b(String resid, MirrorConfig mirror) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140569h0(resid, AccountManager.m97946E().m97969F().getPuid());
    }
}
