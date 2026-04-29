package com.chaoxing.mobile.main.branch;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p294to.TMsg;
import p744lj.C37469c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LoadQrcodeHelper implements LifecycleOwner {

    /* renamed from: c */
    public static final int f60127c = 65315;

    /* renamed from: a */
    public LifecycleRegistry f60128a;

    /* renamed from: b */
    public C37469c f60129b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.LoadQrcodeHelper$a */
    public class C16899a implements Observer<TMsg<UserProfile>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC16900b f60130a;

        public C16899a(final InterfaceC16900b val$callBack) {
            this.f60130a = val$callBack;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<UserProfile> data) {
            if (data.getResult() == 1) {
                UserProfile msg = data.getMsg();
                InterfaceC16900b interfaceC16900b = this.f60130a;
                if (interfaceC16900b != null) {
                    interfaceC16900b.m65449b(msg);
                    return;
                }
                return;
            }
            this.f60130a.m65448a(data.getErrorMsg());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.LoadQrcodeHelper$b */
    public interface InterfaceC16900b {
        /* renamed from: a */
        void m65448a(String errorMsg);

        /* renamed from: b */
        void m65449b(UserProfile userProfile);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f60128a;
    }

    public LoadQrcodeHelper() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f60128a = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        this.f60129b = new C37469c();
    }

    /* renamed from: a */
    public void m65446a(Context context, InterfaceC16900b callBack) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Account accountM97969F = AccountManager.m97946E().m97969F();
        this.f60129b.m153973i(accountM97969F.getPuid(), accountM97969F.getPuid(), accountM97969F.getUid()).observe(this, new C16899a(callBack));
    }
}
