package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.attendance.statistics.DailyLeaveViewModel;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.LeaveParams;
import com.chaoxing.mobile.office.bean.LeaveTypeParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyLeaveViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73107a;

    /* renamed from: b */
    public final MediatorLiveData<LeaveTypeParams> f73108b;

    /* renamed from: c */
    public final MediatorLiveData<LeaveParams> f73109c;

    /* renamed from: c */
    public LiveData<LeaveParams> m78463c() {
        return this.f73109c;
    }

    /* renamed from: d */
    public void m78464d(int cPage, int pageSize, ASQueryParams params) {
        final LiveData<C32518b<LeaveParams>> liveDataM162870d = this.f73107a.m162870d(cPage, pageSize, params);
        this.f73109c.addSource(liveDataM162870d, new Observer() { // from class: pk.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyLeaveViewModel.m78461a(this.f142041a, liveDataM162870d, (C32518b) obj);
            }
        });
    }

    /* renamed from: e */
    public void m78465e(ASQueryParams params) {
        final LiveData<C32518b<LeaveTypeParams>> liveDataM162871e = this.f73107a.m162871e(params);
        this.f73108b.addSource(liveDataM162871e, new Observer() { // from class: pk.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyLeaveViewModel.m78462b(this.f142046a, liveDataM162871e, (C32518b) obj);
            }
        });
    }

    /* renamed from: f */
    public LiveData<LeaveTypeParams> m78466f() {
        return this.f73108b;
    }

    public DailyLeaveViewModel(@NonNull Application application) {
        super(application);
        this.f73108b = new MediatorLiveData<>();
        this.f73109c = new MediatorLiveData<>();
        this.f73107a = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m78461a(DailyLeaveViewModel dailyLeaveViewModel, LiveData liveData, C32518b c32518b) {
        dailyLeaveViewModel.getClass();
        if (!c32518b.m132375f()) {
            dailyLeaveViewModel.f73109c.removeSource(liveData);
            if (c32518b.m132376g()) {
                dailyLeaveViewModel.f73109c.setValue((LeaveParams) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                dailyLeaveViewModel.f73109c.setValue(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m78462b(DailyLeaveViewModel dailyLeaveViewModel, LiveData liveData, C32518b c32518b) {
        dailyLeaveViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyLeaveViewModel.f73108b.removeSource(liveData);
        if (c32518b.m132376g()) {
            dailyLeaveViewModel.f73108b.setValue((LeaveTypeParams) c32518b.f125855c);
        } else {
            dailyLeaveViewModel.f73108b.setValue(null);
        }
    }
}
