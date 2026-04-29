package com.chaoxing.mobile.live.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LiveVerificationActivity;
import com.chaoxing.mobile.live.bean.response.LivePwd;
import com.chaoxing.mobile.live.bean.response.PwdVerification;
import com.chaoxing.mobile.live.viewmodel.LiveVerificationViewModel;
import de.C32518b;
import p657ij.C33978a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveVerificationViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<PwdVerification> f59525a;

    /* renamed from: b */
    public final MediatorLiveData<LivePwd> f59526b;

    /* renamed from: c */
    public LiveVerificationActivity.Params f59527c;

    /* renamed from: d */
    public boolean f59528d;

    /* renamed from: c */
    public void m64815c(String pwd) {
        final LiveData<C32518b<LivePwd>> liveDataM137254a = C33978a.m137254a(this.f59527c.getLiveParams().getLiveId(), pwd);
        this.f59526b.addSource(liveDataM137254a, new Observer() { // from class: jj.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LiveVerificationViewModel.m64813a(this.f132750a, liveDataM137254a, (C32518b) obj);
            }
        });
    }

    /* renamed from: d */
    public MediatorLiveData<LivePwd> m64816d() {
        return this.f59526b;
    }

    /* renamed from: f */
    public MediatorLiveData<PwdVerification> m64818f() {
        return this.f59525a;
    }

    /* renamed from: g */
    public String m64819g() {
        return getApplication().getResources().getString(C8207R.string.live_yd_time) + this.f59527c.getLiveParams().getYgDate();
    }

    /* renamed from: h */
    public LiveVerificationActivity.Params m64820h() {
        return this.f59527c;
    }

    /* renamed from: i */
    public int m64821i() {
        return C8207R.string.live;
    }

    /* renamed from: j */
    public String m64822j() {
        return getApplication().getResources().getString(C8207R.string.live_user) + this.f59527c.getLiveParams().getUserName();
    }

    /* renamed from: k */
    public boolean m64823k() {
        return this.f59528d;
    }

    /* renamed from: l */
    public void m64824l(LiveVerificationActivity.Params params) {
        this.f59527c = params;
    }

    /* renamed from: m */
    public void m64825m(boolean passwordShow) {
        this.f59528d = passwordShow;
    }

    public LiveVerificationViewModel(@NonNull Application application) {
        super(application);
        this.f59525a = new MediatorLiveData<>();
        this.f59526b = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m64813a(LiveVerificationViewModel liveVerificationViewModel, LiveData liveData, C32518b c32518b) {
        liveVerificationViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            liveVerificationViewModel.f59526b.removeSource(liveData);
            if (c32518b.m132376g()) {
                liveVerificationViewModel.f59526b.setValue((LivePwd) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                liveVerificationViewModel.f59526b.setValue(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m64814b(LiveVerificationViewModel liveVerificationViewModel, LiveData liveData, C32518b c32518b) {
        liveVerificationViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            liveVerificationViewModel.f59525a.removeSource(liveData);
            if (c32518b.m132376g()) {
                liveVerificationViewModel.f59525a.setValue((PwdVerification) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                liveVerificationViewModel.f59525a.setValue(null);
            }
        }
    }

    /* renamed from: e */
    public void m64817e(String liveId) {
        final LiveData<C32518b<PwdVerification>> liveDataM137255b = C33978a.m137255b(liveId);
        this.f59525a.addSource(liveDataM137255b, new Observer() { // from class: jj.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LiveVerificationViewModel.m64814b(this.f132752a, liveDataM137255b, (C32518b) obj);
            }
        });
    }
}
