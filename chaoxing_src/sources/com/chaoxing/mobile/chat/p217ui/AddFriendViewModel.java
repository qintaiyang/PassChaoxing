package com.chaoxing.mobile.chat.p217ui;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p294to.TMsg;
import p744lj.C37469c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AddFriendViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C37469c f29669a;

    /* renamed from: b */
    public MediatorLiveData<UserProfile> f29670b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.AddFriendViewModel$a */
    public class C8824a implements Observer<TMsg<UserProfile>> {
        public C8824a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<UserProfile> userProfileTMsg) {
            AddFriendViewModel.this.f29670b.postValue(userProfileTMsg == null ? null : userProfileTMsg.getMsg());
        }
    }

    /* renamed from: b */
    public String m34445b() {
        return this.f29670b.getValue() == null ? "" : this.f29670b.getValue().getInviteCode();
    }

    /* renamed from: c */
    public MediatorLiveData<UserProfile> m34446c() {
        return this.f29670b;
    }

    public AddFriendViewModel(@NonNull Application application) {
        super(application);
        this.f29670b = new MediatorLiveData<>();
        this.f29669a = new C37469c();
    }

    /* renamed from: d */
    public void m34447d() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Account accountM97969F = AccountManager.m97946E().m97969F();
        this.f29670b.addSource(this.f29669a.m153973i(accountM97969F.getPuid(), accountM97969F.getPuid(), accountM97969F.getUid()), new C8824a());
    }
}
