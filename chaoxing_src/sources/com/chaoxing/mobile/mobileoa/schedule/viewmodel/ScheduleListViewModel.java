package com.chaoxing.mobile.mobileoa.schedule.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.mobileoa.schedule.C17256h;
import com.chaoxing.mobile.mobileoa.schedule.ScheduleInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleListViewModel extends AndroidViewModel {
    /* renamed from: a */
    public LiveData<List<ScheduleInfo>> m66933a(int sortFlag) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.setValue(C17256h.m66845a(getApplication()).m66846b(sortFlag));
        return mediatorLiveData;
    }

    /* renamed from: b */
    public LiveData<List<ScheduleInfo>> m66934b() {
        return new MediatorLiveData();
    }

    public ScheduleListViewModel(@NonNull Application application) {
        super(application);
    }
}
