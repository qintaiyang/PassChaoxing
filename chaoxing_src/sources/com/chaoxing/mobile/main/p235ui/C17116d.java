package com.chaoxing.mobile.main.p235ui;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.Model.UserAuth;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import de.C32535s;
import p744lj.InterfaceC37470d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.ui.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17116d {

    /* renamed from: c */
    public static volatile C17116d f61080c;

    /* renamed from: a */
    public CurrentUserAuth f61081a;

    /* renamed from: b */
    public boolean f61082b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.d$a */
    public class a implements Observer<C32518b<TMsg<UserAuth>>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<UserAuth>> response) {
            if (response.m132376g()) {
                C17116d.this.f61082b = false;
                TMsg<UserAuth> tMsg = response.f125855c;
                if (tMsg != null && tMsg.getResult() == 1 && tMsg.getMsg() != null) {
                    C17116d.this.f61081a = tMsg.getMsg().getOperationAuth();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C17116d.this.f61082b = false;
            }
        }
    }

    /* renamed from: d */
    public static C17116d m66319d() {
        if (f61080c == null) {
            synchronized (C17116d.class) {
                try {
                    if (f61080c == null) {
                        f61080c = new C17116d();
                    }
                } finally {
                }
            }
        }
        return f61080c;
    }

    /* renamed from: a */
    public void m66320a() {
        if (this.f61082b) {
            return;
        }
        this.f61082b = true;
        String uid = AccountManager.m97946E().m97969F().getUid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ((InterfaceC37470d) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153992l(puid, puid, uid).observeForever(new a());
    }

    /* renamed from: e */
    public CurrentUserAuth m66321e() {
        if (this.f61081a == null && !AccountManager.m97946E().m98012c0()) {
            m66320a();
        }
        return this.f61081a;
    }

    /* renamed from: f */
    public int m66322f() {
        CurrentUserAuth currentUserAuth = this.f61081a;
        if (currentUserAuth == null) {
            return 0;
        }
        return currentUserAuth.getRole();
    }

    /* renamed from: g */
    public void m66323g(CurrentUserAuth userAuth) {
        this.f61081a = userAuth;
    }
}
