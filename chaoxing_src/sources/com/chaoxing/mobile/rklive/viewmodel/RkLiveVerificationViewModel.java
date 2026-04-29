package com.chaoxing.mobile.rklive.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rklive.RkLiveVerificationActivity;
import com.chaoxing.mobile.rklive.bean.response.LivePwd;
import com.chaoxing.mobile.rklive.bean.response.PwdVerification;
import com.chaoxing.mobile.rklive.viewmodel.RkLiveVerificationViewModel;
import de.C32518b;
import sl.C40073a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkLiveVerificationViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<PwdVerification> f80285a;

    /* renamed from: b */
    public final MediatorLiveData<LivePwd> f80286b;

    /* renamed from: c */
    public RkLiveVerificationActivity.Params f80287c;

    /* renamed from: d */
    public boolean f80288d;

    /* renamed from: c */
    public void m86095c(String pwd) {
        final LiveData<C32518b<LivePwd>> liveDataM162920a = C40073a.m162920a(this.f80287c.getLiveParams().getLiveId(), pwd);
        this.f80286b.addSource(liveDataM162920a, new Observer() { // from class: tl.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RkLiveVerificationViewModel.m86093a(this.f146905a, liveDataM162920a, (C32518b) obj);
            }
        });
    }

    /* renamed from: d */
    public MediatorLiveData<LivePwd> m86096d() {
        return this.f80286b;
    }

    /* renamed from: f */
    public MediatorLiveData<PwdVerification> m86098f() {
        return this.f80285a;
    }

    /* renamed from: g */
    public String m86099g() {
        return getApplication().getResources().getString(C8207R.string.live_yd_time) + this.f80287c.getLiveParams().getYgDate();
    }

    /* renamed from: h */
    public RkLiveVerificationActivity.Params m86100h() {
        return this.f80287c;
    }

    /* renamed from: i */
    public int m86101i() {
        return C8207R.string.live;
    }

    /* renamed from: j */
    public String m86102j() {
        return getApplication().getResources().getString(C8207R.string.live_user) + this.f80287c.getLiveParams().getUserName();
    }

    /* renamed from: k */
    public boolean m86103k() {
        return this.f80288d;
    }

    /* renamed from: l */
    public void m86104l(RkLiveVerificationActivity.Params params) {
        this.f80287c = params;
    }

    /* renamed from: m */
    public void m86105m(boolean passwordShow) {
        this.f80288d = passwordShow;
    }

    public RkLiveVerificationViewModel(@NonNull Application application) {
        super(application);
        this.f80285a = new MediatorLiveData<>();
        this.f80286b = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m86093a(RkLiveVerificationViewModel rkLiveVerificationViewModel, LiveData liveData, C32518b c32518b) {
        rkLiveVerificationViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            rkLiveVerificationViewModel.f80286b.removeSource(liveData);
            if (c32518b.m132376g()) {
                rkLiveVerificationViewModel.f80286b.setValue((LivePwd) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                rkLiveVerificationViewModel.f80286b.setValue(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m86094b(RkLiveVerificationViewModel rkLiveVerificationViewModel, LiveData liveData, C32518b c32518b) {
        rkLiveVerificationViewModel.getClass();
        if (c32518b != null && !c32518b.m132375f()) {
            rkLiveVerificationViewModel.f80285a.removeSource(liveData);
            if (c32518b.m132376g()) {
                rkLiveVerificationViewModel.f80285a.setValue((PwdVerification) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                rkLiveVerificationViewModel.f80285a.setValue(null);
            }
        }
    }

    /* renamed from: e */
    public void m86097e(String liveId) {
        final LiveData<C32518b<PwdVerification>> liveDataM162921b = C40073a.m162921b(liveId);
        this.f80285a.addSource(liveDataM162921b, new Observer() { // from class: tl.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RkLiveVerificationViewModel.m86094b(this.f146903a, liveDataM162921b, (C32518b) obj);
            }
        });
    }
}
