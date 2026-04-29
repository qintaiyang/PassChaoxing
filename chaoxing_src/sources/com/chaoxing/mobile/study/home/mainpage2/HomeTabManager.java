package com.chaoxing.mobile.study.home.mainpage2;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeListener;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.study.account.AccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomeTabManager implements LifecycleOwner {

    /* renamed from: b */
    public InterfaceC22356b f82434b;

    /* renamed from: a */
    public LifecycleRegistry f82433a = new LifecycleRegistry(this);

    /* renamed from: c */
    public final InviteCodeListener f82435c = new C22355a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.HomeTabManager$a */
    public class C22355a implements InviteCodeListener {
        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: a */
        public boolean mo83583a(String message) {
            return false;
        }

        public C22355a() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: b */
        public void mo83584b(InviteCodeListener.Reason reason) {
            if (HomeTabManager.this.f82434b != null) {
                HomeTabManager.this.f82434b.m89084a(HomeTabManager.this.m89082d(), InviteCodeListener.Reason.INVITE_ADD == reason);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.HomeTabManager$b */
    public interface InterfaceC22356b {
        /* renamed from: a */
        void m89084a(boolean isVisible, boolean isChooseTab);
    }

    /* renamed from: b */
    public void m89080b() {
        this.f82433a.markState(Lifecycle.State.DESTROYED);
        InviteCodeManager.m88225n().m88241v(this);
    }

    /* renamed from: e */
    public void m89083e(InterfaceC22356b callback) {
        this.f82434b = callback;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f82433a;
    }

    public HomeTabManager() {
        this.f82433a.markState(Lifecycle.State.RESUMED);
    }

    /* renamed from: c */
    public void m89081c() {
        InviteCodeManager.m88225n().m88228h(this, this.f82435c);
    }

    /* renamed from: d */
    public boolean m89082d() {
        InviteCode inviteCode;
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(C8104e.m30969l().m30979m());
        if (inviteCodeDataM88235p != null && inviteCodeDataM88235p.getList() != null) {
            if (inviteCodeDataM88235p.getList().size() > 1) {
                return true;
            }
            if (inviteCodeDataM88235p.getList().size() == 1 && (inviteCode = inviteCodeDataM88235p.getList().get(0)) != null && !"000000".equals(inviteCode.getDwcode())) {
                return true;
            }
        }
        return false;
    }
}
