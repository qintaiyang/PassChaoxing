package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.apiresponse.AttendanceGroupResponse;
import com.chaoxing.mobile.office.apiresponse.DailyCountResponse;
import com.chaoxing.mobile.office.apiresponse.DailyDetailsResponse;
import com.chaoxing.mobile.office.apiresponse.DailyUnPunchedResponse;
import com.chaoxing.mobile.office.apiresponse.DailyWorkHoursResponse;
import com.chaoxing.mobile.office.apiresponse.DepartmentResponse;
import com.chaoxing.mobile.office.apiresponse.DeptStructureResponse;
import com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsViewModel;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyStatisticsViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73223a;

    /* renamed from: b */
    public final MediatorLiveData<DailyCountResponse> f73224b;

    /* renamed from: c */
    public final MediatorLiveData<DailyCountResponse> f73225c;

    /* renamed from: d */
    public final MediatorLiveData<DailyDetailsResponse> f73226d;

    /* renamed from: e */
    public final MediatorLiveData<DailyUnPunchedResponse> f73227e;

    /* renamed from: f */
    public final MediatorLiveData<Boolean> f73228f;

    /* renamed from: g */
    public final MediatorLiveData<DepartmentResponse> f73229g;

    /* renamed from: h */
    public final MediatorLiveData<DeptStructureResponse> f73230h;

    /* renamed from: i */
    public final MediatorLiveData<AttendanceGroupResponse> f73231i;

    /* renamed from: j */
    public final MediatorLiveData<DailyWorkHoursResponse> f73232j;

    /* renamed from: i */
    public void m78611i(ASQueryParams queryParams) {
        final LiveData<C32518b<DailyCountResponse>> liveDataM162869c = this.f73223a.m162869c(queryParams);
        this.f73224b.addSource(liveDataM162869c, new Observer() { // from class: pk.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyStatisticsViewModel.m78606d(this.f142114a, liveDataM162869c, (C32518b) obj);
            }
        });
    }

    /* renamed from: j */
    public void m78612j(int cPage, int pageSize, ASQueryParams queryParams) {
        final LiveData<C32518b<DailyDetailsResponse>> liveDataM162872f = this.f73223a.m162872f(cPage, pageSize, queryParams);
        this.f73226d.addSource(liveDataM162872f, new Observer() { // from class: pk.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyStatisticsViewModel.m78608f(this.f142019a, liveDataM162872f, (C32518b) obj);
            }
        });
    }

    /* renamed from: k */
    public void m78613k(ASQueryParams queryParams) {
        final LiveData<C32518b<DailyCountResponse>> liveDataM162875i = this.f73223a.m162875i(queryParams);
        this.f73225c.addSource(liveDataM162875i, new Observer() { // from class: pk.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyStatisticsViewModel.m78605c(this.f142024a, liveDataM162875i, (C32518b) obj);
            }
        });
    }

    /* renamed from: l */
    public void m78614l(int cPage, int pageSize, ASQueryParams queryParams) {
        final LiveData<C32518b<DailyUnPunchedResponse>> liveDataM162876j = this.f73223a.m162876j(cPage, pageSize, queryParams);
        this.f73227e.addSource(liveDataM162876j, new Observer() { // from class: pk.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyStatisticsViewModel.m78607e(this.f142119a, liveDataM162876j, (C32518b) obj);
            }
        });
    }

    /* renamed from: m */
    public void m78615m(ASQueryParams queryParams) {
        final LiveData<C32518b<AttendanceGroupResponse>> liveDataM162877k = this.f73223a.m162877k(queryParams);
        this.f73231i.addSource(liveDataM162877k, new Observer() { // from class: pk.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyStatisticsViewModel.m78610h(this.f142038a, liveDataM162877k, (C32518b) obj);
            }
        });
    }

    /* renamed from: n */
    public MediatorLiveData<AttendanceGroupResponse> m78616n() {
        return this.f73231i;
    }

    /* renamed from: o */
    public MediatorLiveData<DailyCountResponse> m78617o() {
        return this.f73224b;
    }

    /* renamed from: p */
    public MediatorLiveData<DailyDetailsResponse> m78618p() {
        return this.f73226d;
    }

    /* renamed from: q */
    public MediatorLiveData<DailyCountResponse> m78619q() {
        return this.f73225c;
    }

    /* renamed from: r */
    public MediatorLiveData<DailyUnPunchedResponse> m78620r() {
        return this.f73227e;
    }

    /* renamed from: s */
    public void m78621s(ASQueryParams queryParams) {
        final LiveData<C32518b<DailyWorkHoursResponse>> liveDataM162882q = this.f73223a.m162882q(queryParams);
        this.f73232j.addSource(liveDataM162882q, new Observer() { // from class: pk.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyStatisticsViewModel.m78609g(this.f142137a, liveDataM162882q, (C32518b) obj);
            }
        });
    }

    /* renamed from: t */
    public void m78622t(ASQueryParams params) {
        final LiveData<C32518b<DepartmentResponse>> liveDataM162878l = this.f73223a.m162878l(params);
        this.f73229g.addSource(liveDataM162878l, new Observer() { // from class: pk.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyStatisticsViewModel.m78604b(this.f142031a, liveDataM162878l, (C32518b) obj);
            }
        });
    }

    /* renamed from: u */
    public void m78623u(ASQueryParams params) {
        final LiveData<C32518b<DeptStructureResponse>> liveDataM162879m = this.f73223a.m162879m(params);
        this.f73230h.addSource(liveDataM162879m, new Observer() { // from class: pk.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyStatisticsViewModel.m78603a(this.f142131a, liveDataM162879m, (C32518b) obj);
            }
        });
    }

    /* renamed from: v */
    public MediatorLiveData<DepartmentResponse> m78624v() {
        return this.f73229g;
    }

    /* renamed from: w */
    public MediatorLiveData<DeptStructureResponse> m78625w() {
        return this.f73230h;
    }

    /* renamed from: x */
    public MediatorLiveData<Boolean> m78626x() {
        return this.f73228f;
    }

    /* renamed from: y */
    public MediatorLiveData<DailyWorkHoursResponse> m78627y() {
        return this.f73232j;
    }

    /* renamed from: z */
    public void m78628z(boolean show) {
        this.f73228f.setValue(Boolean.valueOf(show));
    }

    public DailyStatisticsViewModel(@NonNull Application application) {
        super(application);
        this.f73224b = new MediatorLiveData<>();
        this.f73225c = new MediatorLiveData<>();
        this.f73226d = new MediatorLiveData<>();
        this.f73227e = new MediatorLiveData<>();
        this.f73228f = new MediatorLiveData<>();
        this.f73229g = new MediatorLiveData<>();
        this.f73230h = new MediatorLiveData<>();
        this.f73231i = new MediatorLiveData<>();
        this.f73232j = new MediatorLiveData<>();
        this.f73223a = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m78603a(DailyStatisticsViewModel dailyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        dailyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyStatisticsViewModel.f73230h.removeSource(liveData);
        dailyStatisticsViewModel.f73230h.setValue((DeptStructureResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m78604b(DailyStatisticsViewModel dailyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        dailyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyStatisticsViewModel.f73229g.removeSource(liveData);
        dailyStatisticsViewModel.f73229g.setValue((DepartmentResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m78605c(DailyStatisticsViewModel dailyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        dailyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyStatisticsViewModel.f73225c.removeSource(liveData);
        dailyStatisticsViewModel.f73225c.setValue((DailyCountResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m78606d(DailyStatisticsViewModel dailyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        dailyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyStatisticsViewModel.f73224b.removeSource(liveData);
        dailyStatisticsViewModel.f73224b.setValue((DailyCountResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static /* synthetic */ void m78607e(DailyStatisticsViewModel dailyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        dailyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyStatisticsViewModel.f73227e.removeSource(liveData);
        dailyStatisticsViewModel.f73227e.setValue((DailyUnPunchedResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ void m78608f(DailyStatisticsViewModel dailyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        dailyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyStatisticsViewModel.f73226d.removeSource(liveData);
        dailyStatisticsViewModel.f73226d.setValue((DailyDetailsResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static /* synthetic */ void m78609g(DailyStatisticsViewModel dailyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        dailyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyStatisticsViewModel.f73232j.removeSource(liveData);
        dailyStatisticsViewModel.f73232j.setValue((DailyWorkHoursResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static /* synthetic */ void m78610h(DailyStatisticsViewModel dailyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        dailyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        dailyStatisticsViewModel.f73231i.removeSource(liveData);
        dailyStatisticsViewModel.f73231i.setValue((AttendanceGroupResponse) c32518b.f125855c);
    }
}
