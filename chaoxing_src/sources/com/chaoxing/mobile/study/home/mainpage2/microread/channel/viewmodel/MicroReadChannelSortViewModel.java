package com.chaoxing.mobile.study.home.mainpage2.microread.channel.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.viewmodel.MicroReadChannelSortViewModel;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroReadChannelSortViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<DataModel<String>> f82796a;

    /* renamed from: b */
    public LiveData<DataModel<String>> m89588b() {
        return this.f82796a;
    }

    public MicroReadChannelSortViewModel(@NonNull Application application) {
        super(application);
        this.f82796a = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m89587a(MicroReadChannelSortViewModel microReadChannelSortViewModel, LiveData liveData, C32518b c32518b) {
        microReadChannelSortViewModel.getClass();
        if (!c32518b.m132375f()) {
            microReadChannelSortViewModel.f82796a.removeSource(liveData);
            if (c32518b.m132376g()) {
                microReadChannelSortViewModel.f82796a.postValue((DataModel) c32518b.f125855c);
            } else if (c32518b.m132373d()) {
                DataModel<String> dataModel = new DataModel<>();
                dataModel.setErrorMsg(C41628a.m168537a(c32518b.f125856d));
                microReadChannelSortViewModel.f82796a.postValue(dataModel);
            }
        }
    }

    /* renamed from: c */
    public void m89589c(String channels) {
        final LiveData<C32518b<DataModel<String>>> liveDataM89074t = C22350b.m89056g().m89074t("MOBILE", AccountManager.m97946E().m97969F().getPuid(), channels);
        this.f82796a.addSource(liveDataM89074t, new Observer() { // from class: jn.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MicroReadChannelSortViewModel.m89587a(this.f132787a, liveDataM89074t, (C32518b) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
