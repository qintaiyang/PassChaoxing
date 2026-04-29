package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.attendance.statistics.DailyOvertimeViewModel;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.OvertimeParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyOvertimeViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73112a;

    /* renamed from: b */
    public final MediatorLiveData<OvertimeParams> f73113b;

    /* renamed from: b */
    public void m78471b(int cPage, int pageSize, ASQueryParams params) {
        final LiveData<C32518b<OvertimeParams>> liveDataM162874h = this.f73112a.m162874h(cPage, pageSize, params);
        this.f73113b.addSource(liveDataM162874h, new Observer() { // from class: pk.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyOvertimeViewModel.m78470a(this.f142056a, liveDataM162874h, (C32518b) obj);
            }
        });
    }

    /* renamed from: c */
    public LiveData<OvertimeParams> m78472c() {
        return this.f73113b;
    }

    public DailyOvertimeViewModel(@NonNull Application application) {
        super(application);
        this.f73113b = new MediatorLiveData<>();
        this.f73112a = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m78470a(DailyOvertimeViewModel dailyOvertimeViewModel, LiveData liveData, C32518b c32518b) {
        dailyOvertimeViewModel.getClass();
        if (!c32518b.m132375f()) {
            dailyOvertimeViewModel.f73113b.removeSource(liveData);
            if (c32518b.m132376g()) {
                dailyOvertimeViewModel.f73113b.setValue((OvertimeParams) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                dailyOvertimeViewModel.f73113b.setValue(null);
            }
        }
    }
}
