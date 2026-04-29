package com.chaoxing.mobile.office.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.apiresponse.LeaveTypeResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.LeaveTypeParams;
import com.chaoxing.mobile.office.viewmodel.LeaveRankingViewModel;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveRankingViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73994a;

    /* renamed from: b */
    public final MediatorLiveData<Boolean> f73995b;

    /* renamed from: c */
    public final MediatorLiveData<LeaveTypeParams> f73996c;

    /* renamed from: d */
    public final MediatorLiveData<Boolean> f73997d;

    /* renamed from: e */
    public final MediatorLiveData<LeaveTypeResponse> f73998e;

    /* renamed from: c */
    public MediatorLiveData<Boolean> m79570c() {
        return this.f73997d;
    }

    /* renamed from: d */
    public MediatorLiveData<Boolean> m79571d() {
        return this.f73995b;
    }

    /* renamed from: e */
    public MediatorLiveData<LeaveTypeParams> m79572e() {
        return this.f73996c;
    }

    /* renamed from: f */
    public MediatorLiveData<LeaveTypeResponse> m79573f() {
        return this.f73998e;
    }

    /* renamed from: g */
    public void m79574g(ASQueryParams params, int type) {
        final LiveData<C32518b<LeaveTypeParams>> liveDataM162885t = this.f73994a.m162885t(params, type);
        this.f73996c.addSource(liveDataM162885t, new Observer() { // from class: tk.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LeaveRankingViewModel.m79569b(this.f146884a, liveDataM162885t, (C32518b) obj);
            }
        });
    }

    /* renamed from: h */
    public void m79575h(ASQueryParams params, int type, int cPage, int pageSize) {
        final LiveData<C32518b<LeaveTypeResponse>> liveDataM162891z = this.f73994a.m162891z(params, type, cPage, pageSize);
        this.f73998e.addSource(liveDataM162891z, new Observer() { // from class: tk.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LeaveRankingViewModel.m79568a(this.f146886a, liveDataM162891z, (C32518b) obj);
            }
        });
    }

    /* renamed from: i */
    public void m79576i(boolean show) {
        this.f73997d.setValue(Boolean.valueOf(show));
    }

    /* renamed from: j */
    public void m79577j(boolean show) {
        this.f73995b.setValue(Boolean.valueOf(show));
    }

    public LeaveRankingViewModel(@NonNull Application application) {
        super(application);
        this.f73995b = new MediatorLiveData<>();
        this.f73996c = new MediatorLiveData<>();
        this.f73997d = new MediatorLiveData<>();
        this.f73998e = new MediatorLiveData<>();
        this.f73994a = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m79568a(LeaveRankingViewModel leaveRankingViewModel, LiveData liveData, C32518b c32518b) {
        leaveRankingViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        leaveRankingViewModel.f73998e.removeSource(liveData);
        leaveRankingViewModel.f73998e.setValue((LeaveTypeResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m79569b(LeaveRankingViewModel leaveRankingViewModel, LiveData liveData, C32518b c32518b) {
        leaveRankingViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        leaveRankingViewModel.f73996c.removeSource(liveData);
        leaveRankingViewModel.f73996c.setValue((LeaveTypeParams) c32518b.f125855c);
    }
}
