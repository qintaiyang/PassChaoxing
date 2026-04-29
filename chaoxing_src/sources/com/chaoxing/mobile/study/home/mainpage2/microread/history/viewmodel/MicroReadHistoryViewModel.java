package com.chaoxing.mobile.study.home.mainpage2.microread.history.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.study.home.mainpage2.microread.history.viewmodel.MicroReadHistoryViewModel;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroReadHistoryViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<DataModel<List<RecommendData>>> f82817a;

    /* renamed from: b */
    public List<RecommendData> f82818b;

    /* renamed from: c */
    public int f82819c;

    /* renamed from: d */
    public int f82820d;

    /* renamed from: b */
    public RecommendData m89611b(int position) {
        if (position < 0 || position >= this.f82818b.size()) {
            return null;
        }
        return this.f82818b.get(position);
    }

    /* renamed from: c */
    public List<RecommendData> m89612c() {
        return this.f82818b;
    }

    /* renamed from: d */
    public MediatorLiveData<DataModel<List<RecommendData>>> m89613d() {
        return this.f82817a;
    }

    /* renamed from: e */
    public boolean m89614e() {
        return this.f82820d <= this.f82819c;
    }

    /* renamed from: f */
    public void m89615f() {
        final int i11 = this.f82819c + 1;
        final LiveData<C32518b<RecommendResponse>> liveDataM89066l = C22350b.m89056g().m89066l(i11, AccountManager.m97946E().m97969F().getPuid());
        this.f82817a.addSource(liveDataM89066l, new Observer() { // from class: ln.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MicroReadHistoryViewModel.m89610a(this.f138375a, liveDataM89066l, i11, (C32518b) obj);
            }
        });
    }

    public MicroReadHistoryViewModel(@NonNull Application application) {
        super(application);
        this.f82817a = new MediatorLiveData<>();
        this.f82818b = new ArrayList();
        this.f82819c = 0;
        this.f82820d = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m89610a(MicroReadHistoryViewModel microReadHistoryViewModel, LiveData liveData, int i11, C32518b c32518b) {
        microReadHistoryViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        microReadHistoryViewModel.f82817a.removeSource(liveData);
        DataModel<List<RecommendData>> dataModel = new DataModel<>();
        if (c32518b.m132376g()) {
            RecommendResponse recommendResponse = (RecommendResponse) c32518b.f125855c;
            if (recommendResponse != null) {
                if (recommendResponse.isStatus()) {
                    if (i11 == 1) {
                        microReadHistoryViewModel.f82818b.clear();
                    }
                    if (recommendResponse.getData() != null) {
                        microReadHistoryViewModel.f82818b.addAll(recommendResponse.getData());
                    }
                    microReadHistoryViewModel.f82819c = i11;
                    microReadHistoryViewModel.f82820d = (int) recommendResponse.getTotalPage();
                    dataModel.setResult(1);
                    dataModel.setData(microReadHistoryViewModel.f82818b);
                } else {
                    dataModel.setErrorMsg(recommendResponse.getMsg());
                }
            }
        } else if (c32518b.m132373d()) {
            dataModel.setErrorMsg(C41628a.m168537a(c32518b.f125856d));
        }
        microReadHistoryViewModel.f82817a.postValue(dataModel);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
