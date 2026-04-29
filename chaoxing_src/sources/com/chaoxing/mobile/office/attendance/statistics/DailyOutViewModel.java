package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.attendance.statistics.DailyOutViewModel;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.OutParams;
import de.C32518b;
import sk.C40071j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyOutViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40071j f73110a;

    /* renamed from: b */
    public final MediatorLiveData<OutParams> f73111b;

    /* renamed from: b */
    public void m78468b(int cPage, int pageSize, ASQueryParams params) {
        final LiveData<C32518b<OutParams>> liveDataM162873g = this.f73110a.m162873g(cPage, pageSize, params);
        this.f73111b.addSource(liveDataM162873g, new Observer() { // from class: pk.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DailyOutViewModel.m78467a(this.f142051a, liveDataM162873g, (C32518b) obj);
            }
        });
    }

    /* renamed from: c */
    public LiveData<OutParams> m78469c() {
        return this.f73111b;
    }

    public DailyOutViewModel(@NonNull Application application) {
        super(application);
        this.f73111b = new MediatorLiveData<>();
        this.f73110a = C40071j.m162866n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m78467a(DailyOutViewModel dailyOutViewModel, LiveData liveData, C32518b c32518b) {
        dailyOutViewModel.getClass();
        if (!c32518b.m132375f()) {
            dailyOutViewModel.f73111b.removeSource(liveData);
            if (c32518b.m132376g()) {
                dailyOutViewModel.f73111b.setValue((OutParams) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                dailyOutViewModel.f73111b.setValue(null);
            }
        }
    }
}
