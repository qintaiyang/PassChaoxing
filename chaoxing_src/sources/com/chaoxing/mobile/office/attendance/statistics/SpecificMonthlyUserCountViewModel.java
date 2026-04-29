package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.attendance.statistics.SpecificMonthlyUserCountViewModel;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.UserCountParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SpecificMonthlyUserCountViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73473a;

    /* renamed from: b */
    public final MediatorLiveData<UserCountParams> f73474b;

    /* renamed from: c */
    public void m78904c(int cPage, int pageSize, ASQueryParams params, int statisticsType) {
        m78902d(statisticsType == 4 ? this.f73473a.m162883r(cPage, pageSize, params) : statisticsType == 2 ? this.f73473a.m162887v(cPage, pageSize, params) : statisticsType == 3 ? this.f73473a.m162889x(cPage, pageSize, params) : null);
    }

    /* renamed from: d */
    private void m78902d(final LiveData<C32518b<UserCountParams>> result) {
        if (result == null) {
            return;
        }
        this.f73474b.addSource(result, new Observer() { // from class: pk.w1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SpecificMonthlyUserCountViewModel.m78901a(this.f142117a, result, (C32518b) obj);
            }
        });
    }

    /* renamed from: b */
    public LiveData<UserCountParams> m78903b() {
        return this.f73474b;
    }

    public SpecificMonthlyUserCountViewModel(@NonNull Application application) {
        super(application);
        this.f73474b = new MediatorLiveData<>();
        this.f73473a = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m78901a(SpecificMonthlyUserCountViewModel specificMonthlyUserCountViewModel, LiveData liveData, C32518b c32518b) {
        specificMonthlyUserCountViewModel.getClass();
        if (!c32518b.m132375f()) {
            specificMonthlyUserCountViewModel.f73474b.removeSource(liveData);
            if (c32518b.m132376g()) {
                specificMonthlyUserCountViewModel.f73474b.setValue((UserCountParams) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                specificMonthlyUserCountViewModel.f73474b.setValue(null);
            }
        }
    }
}
