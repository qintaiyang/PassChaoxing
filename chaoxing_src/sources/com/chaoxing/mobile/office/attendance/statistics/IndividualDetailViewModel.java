package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.BaseStatisticsDataParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class IndividualDetailViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73274a;

    /* renamed from: b */
    public final MediatorLiveData<BaseStatisticsDataParams> f73275b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.IndividualDetailViewModel$a */
    public class C19879a implements Observer<C32518b<BaseStatisticsDataParams>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f73276a;

        public C19879a(final LiveData val$result) {
            this.f73276a = val$result;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<BaseStatisticsDataParams> r11) {
            if (!r11.m132375f()) {
                IndividualDetailViewModel.this.f73275b.removeSource(this.f73276a);
                if (r11.m132376g()) {
                    IndividualDetailViewModel.this.f73275b.setValue(r11.f125855c);
                } else if (r11.m132373d()) {
                    IndividualDetailViewModel.this.f73275b.setValue(null);
                }
            }
        }
    }

    /* renamed from: b */
    public void m78659b(int cPage, int pageSize, ASQueryParams params, int statisticsType) {
        m78661d(statisticsType == 2 ? this.f73274a.m162888w(cPage, pageSize, params) : statisticsType == 3 ? this.f73274a.m162890y(cPage, pageSize, params) : statisticsType == 1 ? this.f73274a.m162886u(cPage, pageSize, params) : null);
    }

    /* renamed from: c */
    public LiveData<BaseStatisticsDataParams> m78660c() {
        return this.f73275b;
    }

    /* renamed from: d */
    public final void m78661d(LiveData<C32518b<BaseStatisticsDataParams>> result) {
        if (result == null) {
            return;
        }
        this.f73275b.addSource(result, new C19879a(result));
    }

    public IndividualDetailViewModel(@NonNull Application application) {
        super(application);
        this.f73275b = new MediatorLiveData<>();
        this.f73274a = C40071j.m162866n();
    }
}
