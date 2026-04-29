package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.attendance.statistics.DailyAbsentViewModel;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.AbsentParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyAbsentViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73105a;

    /* renamed from: b */
    public final MediatorLiveData<AbsentParams> f73106b;

    /* renamed from: b */
    public LiveData<AbsentParams> m78459b() {
        return this.f73106b;
    }

    /* renamed from: c */
    public void m78460c(int cPage, int pageSize, ASQueryParams params) {
        final LiveData<C32518b<AbsentParams>> liveDataM162868b = this.f73105a.m162868b(cPage, pageSize, params);
        this.f73106b.addSource(liveDataM162868b, new Observer() { // from class: pk.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyAbsentViewModel.m78458a(this.f142029a, liveDataM162868b, (C32518b) obj);
            }
        });
    }

    public DailyAbsentViewModel(@NonNull Application application) {
        super(application);
        this.f73106b = new MediatorLiveData<>();
        this.f73105a = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m78458a(DailyAbsentViewModel dailyAbsentViewModel, LiveData liveData, C32518b c32518b) {
        dailyAbsentViewModel.getClass();
        if (!c32518b.m132375f()) {
            dailyAbsentViewModel.f73106b.removeSource(liveData);
            if (c32518b.m132376g()) {
                dailyAbsentViewModel.f73106b.setValue((AbsentParams) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                dailyAbsentViewModel.f73106b.setValue(null);
            }
        }
    }
}
