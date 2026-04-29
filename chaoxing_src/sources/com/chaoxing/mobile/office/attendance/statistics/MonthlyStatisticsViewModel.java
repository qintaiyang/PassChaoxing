package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.apiresponse.AttendanceGroupResponse;
import com.chaoxing.mobile.office.apiresponse.DepartmentResponse;
import com.chaoxing.mobile.office.apiresponse.DeptStructureResponse;
import com.chaoxing.mobile.office.apiresponse.MonthlyCountResponse;
import com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsViewModel;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyStatisticsViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<Boolean> f73376a;

    /* renamed from: b */
    public final MediatorLiveData<MonthlyCountResponse> f73377b;

    /* renamed from: c */
    public final MediatorLiveData<DepartmentResponse> f73378c;

    /* renamed from: d */
    public final MediatorLiveData<DeptStructureResponse> f73379d;

    /* renamed from: e */
    public final MediatorLiveData<AttendanceGroupResponse> f73380e;

    /* renamed from: f */
    public final C40071j f73381f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsViewModel$a */
    public class C19904a implements Observer<C32518b<MonthlyCountResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f73382a;

        public C19904a(final LiveData val$liveData) {
            this.f73382a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<MonthlyCountResponse> response) {
            if (response.m132375f()) {
                return;
            }
            MonthlyStatisticsViewModel.this.f73377b.removeSource(this.f73382a);
            MonthlyStatisticsViewModel.this.f73377b.setValue(response.f125855c);
        }
    }

    /* renamed from: e */
    public void m78802e(ASQueryParams queryParams) {
        final LiveData<C32518b<AttendanceGroupResponse>> liveDataM162877k = this.f73381f.m162877k(queryParams);
        this.f73380e.addSource(liveDataM162877k, new Observer() { // from class: pk.f1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MonthlyStatisticsViewModel.m78798a(this.f142049a, liveDataM162877k, (C32518b) obj);
            }
        });
    }

    /* renamed from: f */
    public MediatorLiveData<AttendanceGroupResponse> m78803f() {
        return this.f73380e;
    }

    /* renamed from: g */
    public MediatorLiveData<MonthlyCountResponse> m78804g() {
        return this.f73377b;
    }

    /* renamed from: h */
    public void m78805h(ASQueryParams params) {
        final LiveData<C32518b<DepartmentResponse>> liveDataM162878l = this.f73381f.m162878l(params);
        this.f73378c.addSource(liveDataM162878l, new Observer() { // from class: pk.g1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MonthlyStatisticsViewModel.m78800c(this.f142054a, liveDataM162878l, (C32518b) obj);
            }
        });
    }

    /* renamed from: i */
    public void m78806i(ASQueryParams params) {
        final LiveData<C32518b<DeptStructureResponse>> liveDataM162879m = this.f73381f.m162879m(params);
        this.f73379d.addSource(liveDataM162879m, new Observer() { // from class: pk.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MonthlyStatisticsViewModel.m78799b(this.f142044a, liveDataM162879m, (C32518b) obj);
            }
        });
    }

    /* renamed from: j */
    public MediatorLiveData<DepartmentResponse> m78807j() {
        return this.f73378c;
    }

    /* renamed from: k */
    public MediatorLiveData<DeptStructureResponse> m78808k() {
        return this.f73379d;
    }

    /* renamed from: l */
    public MediatorLiveData<Boolean> m78809l() {
        return this.f73376a;
    }

    /* renamed from: m */
    public void m78810m(ASQueryParams queryParams) {
        LiveData<C32518b<MonthlyCountResponse>> liveDataM162884s = this.f73381f.m162884s(queryParams);
        this.f73377b.addSource(liveDataM162884s, new C19904a(liveDataM162884s));
    }

    /* renamed from: n */
    public void m78811n(boolean show) {
        this.f73376a.setValue(Boolean.valueOf(show));
    }

    public MonthlyStatisticsViewModel(@NonNull Application application) {
        super(application);
        this.f73376a = new MediatorLiveData<>();
        this.f73377b = new MediatorLiveData<>();
        this.f73378c = new MediatorLiveData<>();
        this.f73379d = new MediatorLiveData<>();
        this.f73380e = new MediatorLiveData<>();
        this.f73381f = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m78798a(MonthlyStatisticsViewModel monthlyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        monthlyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        monthlyStatisticsViewModel.f73380e.removeSource(liveData);
        monthlyStatisticsViewModel.f73380e.setValue((AttendanceGroupResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m78799b(MonthlyStatisticsViewModel monthlyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        monthlyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        monthlyStatisticsViewModel.f73379d.removeSource(liveData);
        monthlyStatisticsViewModel.f73379d.setValue((DeptStructureResponse) c32518b.f125855c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m78800c(MonthlyStatisticsViewModel monthlyStatisticsViewModel, LiveData liveData, C32518b c32518b) {
        monthlyStatisticsViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        monthlyStatisticsViewModel.f73378c.removeSource(liveData);
        monthlyStatisticsViewModel.f73378c.setValue((DepartmentResponse) c32518b.f125855c);
    }
}
