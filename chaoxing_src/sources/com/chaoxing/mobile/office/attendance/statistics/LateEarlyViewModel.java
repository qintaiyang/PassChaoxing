package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.apiresponse.LateEarlyListResponse;
import com.chaoxing.mobile.office.attendance.statistics.LateEarlyViewModel;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LateEarlyViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73306a;

    /* renamed from: b */
    public final MediatorLiveData<LateEarlyListResponse> f73307b;

    /* renamed from: c */
    public void m78703c(boolean late, int cPage, int pageSize, ASQueryParams queryParams) {
        final LiveData<C32518b<LateEarlyListResponse>> liveDataM162880o = this.f73306a.m162880o(late, cPage, pageSize, queryParams);
        this.f73307b.addSource(liveDataM162880o, new Observer() { // from class: pk.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LateEarlyViewModel.m78702b(this.f142086a, liveDataM162880o, (C32518b) obj);
            }
        });
    }

    /* renamed from: d */
    public MediatorLiveData<LateEarlyListResponse> m78704d() {
        return this.f73307b;
    }

    /* renamed from: e */
    public void m78705e(boolean late, int cPage, int pageSize, ASQueryParams queryParams) {
        final LiveData<C32518b<LateEarlyListResponse>> liveDataM162881p = this.f73306a.m162881p(late, cPage, pageSize, queryParams);
        this.f73307b.addSource(liveDataM162881p, new Observer() { // from class: pk.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LateEarlyViewModel.m78701a(this.f142090a, liveDataM162881p, (C32518b) obj);
            }
        });
    }

    public LateEarlyViewModel(@NonNull Application application) {
        super(application);
        this.f73307b = new MediatorLiveData<>();
        this.f73306a = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m78701a(LateEarlyViewModel lateEarlyViewModel, LiveData liveData, C32518b c32518b) {
        lateEarlyViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        lateEarlyViewModel.f73307b.removeSource(liveData);
        lateEarlyViewModel.f73307b.setValue((LateEarlyListResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m78702b(LateEarlyViewModel lateEarlyViewModel, LiveData liveData, C32518b c32518b) {
        lateEarlyViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        lateEarlyViewModel.f73307b.removeSource(liveData);
        lateEarlyViewModel.f73307b.setValue((LateEarlyListResponse) c32518b.f125855c);
    }
}
