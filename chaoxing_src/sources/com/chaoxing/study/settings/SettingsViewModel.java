package com.chaoxing.study.settings;

import ae.C0133a;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.Recommend;
import com.chaoxing.study.account.model.UserConfig;
import com.chaoxing.study.settings.SettingsViewModel;
import de.C32518b;
import java.util.HashMap;
import p1167zs.C41981f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SettingsViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C41981f f94411a;

    /* renamed from: d */
    public LiveData<Boolean> m101513d(HashMap<String, String> map) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<C32518b<DataModel<String>>> liveDataM170016c = this.f94411a.m170016c(map);
        mediatorLiveData.addSource(liveDataM170016c, new Observer() { // from class: zs.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SettingsViewModel.m101511b(mediatorLiveData, liveDataM170016c, (C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<Boolean> m101514e(final boolean z11) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (AccountManager.m97946E().m98012c0()) {
            mediatorLiveData.postValue(Boolean.FALSE);
            return mediatorLiveData;
        }
        Recommend recommend = new Recommend();
        recommend.setAll(z11 ? 1 : 0);
        final LiveData<C32518b<DataModel<String>>> liveDataM170017d = this.f94411a.m170017d(C0133a.m642g(recommend));
        mediatorLiveData.addSource(liveDataM170017d, new Observer() { // from class: zs.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SettingsViewModel.m101512c(mediatorLiveData, liveDataM170017d, z11, (C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    public SettingsViewModel(@NonNull Application application) {
        super(application);
        this.f94411a = new C41981f();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m101510a(boolean z11, Account account) {
        UserConfig userConfig;
        Recommend recommend;
        if (account.getUserConfig() != null) {
            userConfig = account.getUserConfig();
        } else {
            userConfig = new UserConfig();
        }
        if (userConfig.getRecommend() != null) {
            recommend = userConfig.getRecommend();
        } else {
            recommend = new Recommend();
        }
        recommend.setAll(z11 ? 1 : 0);
        userConfig.setRecommend(recommend);
        account.setUserConfig(userConfig);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m101511b(MediatorLiveData mediatorLiveData, LiveData liveData, C32518b c32518b) {
        T t11;
        if (c32518b.m132375f()) {
            return;
        }
        mediatorLiveData.removeSource(liveData);
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            mediatorLiveData.postValue(Boolean.TRUE);
        } else {
            mediatorLiveData.postValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m101512c(MediatorLiveData mediatorLiveData, LiveData liveData, final boolean z11, C32518b c32518b) {
        T t11;
        if (c32518b.m132375f()) {
            return;
        }
        mediatorLiveData.removeSource(liveData);
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            AccountManager.m97946E().m98006X0(new InterfaceC24070g0() { // from class: zs.g
                @Override // com.chaoxing.study.account.InterfaceC24070g0
                /* renamed from: a */
                public final boolean mo65079a(Account account) {
                    return SettingsViewModel.m101510a(z11, account);
                }
            });
            mediatorLiveData.postValue(Boolean.TRUE);
        } else {
            mediatorLiveData.postValue(Boolean.FALSE);
        }
    }
}
