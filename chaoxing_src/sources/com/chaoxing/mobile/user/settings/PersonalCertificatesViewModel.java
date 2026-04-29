package com.chaoxing.mobile.user.settings;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.user.bean.User;
import com.chaoxing.mobile.user.settings.PersonalCertificatesViewModel;
import com.chaoxing.study.account.AccountManager;
import p1093xo.C41447d;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonalCertificatesViewModel extends AndroidViewModel {

    /* renamed from: a */
    public PersonalCertificatesParams f84019a;

    /* renamed from: b */
    public final MutableLiveData<User> f84020b;

    /* renamed from: b */
    public LiveData<C35109t<ResponseData<User>>> m91148b() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<C35109t<ResponseData<User>>> liveDataM167782g = C41447d.m167782g(AccountManager.m97946E().m97969F().getPuid(), this.f84019a.puid, null);
        mediatorLiveData.addSource(liveDataM167782g, new Observer() { // from class: yo.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PersonalCertificatesViewModel.m91147a(this.f151358a, mediatorLiveData, liveDataM167782g, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: c */
    public void m91149c(PersonalCertificatesParams params) {
        this.f84019a = params;
    }

    public PersonalCertificatesViewModel(@NonNull Application application) {
        super(application);
        this.f84020b = new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m91147a(PersonalCertificatesViewModel personalCertificatesViewModel, MediatorLiveData mediatorLiveData, LiveData liveData, C35109t c35109t) {
        personalCertificatesViewModel.getClass();
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            personalCertificatesViewModel.f84020b.postValue((User) ((ResponseData) c35109t.m139286g()).data);
        }
        mediatorLiveData.postValue(c35109t);
    }
}
