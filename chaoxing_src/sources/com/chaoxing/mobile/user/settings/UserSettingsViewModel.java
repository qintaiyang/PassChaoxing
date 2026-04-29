package com.chaoxing.mobile.user.settings;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.user.bean.FollowStatus;
import com.chaoxing.mobile.user.bean.User;
import com.chaoxing.mobile.user.settings.UserSettingsViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.mine.C24686g;
import java.util.Objects;
import p1093xo.C41447d;
import p1129yo.C41732r0;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserSettingsViewModel extends AndroidViewModel {

    /* renamed from: a */
    public UserSettingsParams f84068a;

    /* renamed from: b */
    public final C24686g f84069b;

    /* renamed from: c */
    public final MediatorLiveData<User> f84070c;

    /* renamed from: d */
    public final MediatorLiveData<User> f84071d;

    /* renamed from: e */
    public final MediatorLiveData<FollowStatus> f84072e;

    /* renamed from: f */
    public final MediatorLiveData<String> f84073f;

    /* renamed from: g */
    public final MediatorLiveData<Integer> f84074g;

    /* renamed from: f */
    public UserSettingsParams m91256f() {
        return this.f84068a;
    }

    /* renamed from: g */
    public boolean m91257g() {
        FollowStatus value = this.f84072e.getValue();
        if (value != null) {
            return value.isFollower();
        }
        return false;
    }

    /* renamed from: h */
    public void m91258h() {
        this.f84072e.addSource(C41447d.m167780e(this.f84068a.puid, null), new Observer() { // from class: yo.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserSettingsViewModel.m91252b(this.f151343a, (C35109t) obj);
            }
        });
    }

    /* renamed from: k */
    public void m91261k() {
        LiveData<String> liveDataM101041q = this.f84069b.m101041q(getApplication(), this.f84068a.puid);
        MediatorLiveData<String> mediatorLiveData = this.f84073f;
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(liveDataM101041q, new C41732r0(mediatorLiveData));
    }

    /* renamed from: m */
    public void m91263m(UserSettingsParams params) {
        this.f84068a = params;
    }

    public UserSettingsViewModel(@NonNull Application application) {
        super(application);
        this.f84069b = new C24686g();
        this.f84070c = new MediatorLiveData<>();
        this.f84071d = new MediatorLiveData<>();
        this.f84072e = new MediatorLiveData<>();
        this.f84073f = new MediatorLiveData<>();
        this.f84074g = new MediatorLiveData<>(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m91251a(UserSettingsViewModel userSettingsViewModel, C35109t c35109t) {
        userSettingsViewModel.getClass();
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            userSettingsViewModel.f84071d.postValue((User) ((ResponseData) c35109t.m139286g()).data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m91252b(UserSettingsViewModel userSettingsViewModel, C35109t c35109t) {
        userSettingsViewModel.getClass();
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            userSettingsViewModel.f84072e.postValue((FollowStatus) ((ResponseData) c35109t.m139286g()).data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m91253c(UserSettingsViewModel userSettingsViewModel, C35109t c35109t) {
        userSettingsViewModel.getClass();
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            userSettingsViewModel.f84074g.postValue((Integer) ((ResponseData) c35109t.m139286g()).data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m91254d(UserSettingsViewModel userSettingsViewModel, C35109t c35109t) {
        userSettingsViewModel.getClass();
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            userSettingsViewModel.f84070c.postValue((User) ((ResponseData) c35109t.m139286g()).data);
        }
    }

    /* renamed from: e */
    public LiveData<C35109t<ResponseData<String>>> m91255e(boolean z11) {
        return C41447d.m167778c(AccountManager.m97946E().m97969F().getPuid(), this.f84068a.puid, z11 ? 1 : 0);
    }

    /* renamed from: i */
    public void m91259i() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        User value = this.f84071d.getValue();
        Objects.requireNonNull(value);
        this.f84074g.addSource(C41447d.m167784i(uid, value.getUid()), new Observer() { // from class: yo.q1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserSettingsViewModel.m91253c(this.f151338a, (C35109t) obj);
            }
        });
    }

    /* renamed from: j */
    public void m91260j() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        this.f84070c.addSource(C41447d.m167782g(accountM97969F.getPuid(), accountM97969F.getPuid(), null), new Observer() { // from class: yo.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserSettingsViewModel.m91254d(this.f151329a, (C35109t) obj);
            }
        });
    }

    /* renamed from: l */
    public void m91262l() {
        this.f84071d.addSource(C41447d.m167782g(AccountManager.m97946E().m97969F().getPuid(), this.f84068a.puid, null), new Observer() { // from class: yo.p1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserSettingsViewModel.m91251a(this.f151333a, (C35109t) obj);
            }
        });
    }

    /* renamed from: n */
    public LiveData<C35109t<ResponseData<Void>>> m91264n(boolean follow) {
        int i11;
        String uid = AccountManager.m97946E().m97969F().getUid();
        User value = this.f84071d.getValue();
        Objects.requireNonNull(value);
        String uid2 = value.getUid();
        if (follow) {
            i11 = 1;
        } else {
            i11 = 2;
        }
        return C41447d.m167787l(uid, uid2, i11);
    }

    /* renamed from: o */
    public LiveData<C35109t<ResponseData<Void>>> m91265o() {
        return C41447d.m167785j(AccountManager.m97946E().m97969F().getPuid(), this.f84068a.puid, 0);
    }
}
