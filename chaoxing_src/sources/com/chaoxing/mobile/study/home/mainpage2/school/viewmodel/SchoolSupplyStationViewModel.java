package com.chaoxing.mobile.study.home.mainpage2.school.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolColumn;
import com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolData;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p678j9.C35109t;
import p821on.C38267j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolSupplyStationViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<Resource>> f82966a;

    /* renamed from: b */
    public final MediatorLiveData<List<BannerBean>> f82967b;

    /* renamed from: c */
    public final MediatorLiveData<DataModel<SchoolData>> f82968c;

    /* renamed from: d */
    public final MutableLiveData<List<Resource>> f82969d;

    /* renamed from: e */
    public final Map<String, List<Resource>> f82970e;

    /* renamed from: f */
    public final List<SchoolColumn> f82971f;

    /* renamed from: a */
    public static /* synthetic */ void m89782a(SchoolSupplyStationViewModel schoolSupplyStationViewModel, LiveData liveData, C35109t c35109t) {
        schoolSupplyStationViewModel.f82967b.removeSource(liveData);
        if (!c35109t.isSuccessful() || c35109t.m139286g() == null) {
            return;
        }
        schoolSupplyStationViewModel.f82967b.postValue((List) ((DataModel) c35109t.m139286g()).getData());
    }

    /* renamed from: b */
    public static /* synthetic */ void m89783b(SchoolSupplyStationViewModel schoolSupplyStationViewModel, LiveData liveData, List list) {
        schoolSupplyStationViewModel.f82966a.removeSource(liveData);
        schoolSupplyStationViewModel.f82966a.postValue(list);
    }

    /* renamed from: c */
    public static /* synthetic */ void m89784c(SchoolSupplyStationViewModel schoolSupplyStationViewModel, LiveData liveData, C35109t c35109t) {
        schoolSupplyStationViewModel.f82968c.removeSource(liveData);
        List<SchoolColumn> arrayList = new ArrayList<>();
        if (c35109t.isSuccessful() && c35109t.m139286g() != null && ((DataModel) c35109t.m139286g()).getResult() == 1 && ((DataModel) c35109t.m139286g()).getData() != null) {
            SchoolData schoolData = (SchoolData) ((DataModel) c35109t.m139286g()).getData();
            schoolSupplyStationViewModel.f82970e.putAll(schoolData.getResMap());
            arrayList = schoolData.getLanmu();
        }
        schoolSupplyStationViewModel.f82968c.postValue((DataModel) c35109t.m139286g());
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        schoolSupplyStationViewModel.m89795n(arrayList.get(0));
    }

    /* renamed from: e */
    public LiveData<List<Resource>> m89786e() {
        return this.f82969d;
    }

    /* renamed from: f */
    public BannerBean m89787f(int position) {
        List<BannerBean> value = this.f82967b.getValue();
        if (value == null || position < 0 || position >= value.size()) {
            return null;
        }
        return value.get(position);
    }

    /* renamed from: h */
    public LiveData<List<BannerBean>> m89789h() {
        return this.f82967b;
    }

    /* renamed from: i */
    public LiveData<List<Resource>> m89790i() {
        return this.f82966a;
    }

    /* renamed from: k */
    public void m89792k() {
        this.f82970e.clear();
        this.f82971f.clear();
        final LiveData<C35109t<DataModel<SchoolData>>> liveDataM89798c = C22489c.m89798c();
        this.f82968c.addSource(liveDataM89798c, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SchoolSupplyStationViewModel.m89784c(this.f82976a, liveDataM89798c, (C35109t) obj);
            }
        });
    }

    /* renamed from: l */
    public LiveData<DataModel<SchoolData>> m89793l() {
        return this.f82968c;
    }

    /* renamed from: m */
    public List<SchoolColumn> m89794m() {
        return this.f82971f;
    }

    /* renamed from: n */
    public void m89795n(@NonNull SchoolColumn schoolColumn) {
        if (this.f82971f.contains(schoolColumn)) {
            return;
        }
        this.f82971f.clear();
        this.f82971f.add(schoolColumn);
        this.f82969d.postValue(m89785d(schoolColumn.getId()));
    }

    public SchoolSupplyStationViewModel(@NonNull Application application) {
        super(application);
        this.f82966a = new MediatorLiveData<>();
        this.f82967b = new MediatorLiveData<>();
        this.f82968c = new MediatorLiveData<>();
        this.f82969d = new MutableLiveData<>();
        this.f82970e = new LinkedHashMap();
        this.f82971f = new ArrayList();
    }

    /* renamed from: d */
    public List<Resource> m89785d(String columnId) {
        List<Resource> list;
        if (!TextUtils.isEmpty(columnId)) {
            list = this.f82970e.get(columnId);
        } else {
            list = null;
        }
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    /* renamed from: g */
    public void m89788g() {
        final LiveData<C35109t<DataModel<List<BannerBean>>>> liveDataM89797b = C22489c.m89797b();
        this.f82967b.addSource(liveDataM89797b, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SchoolSupplyStationViewModel.m89782a(this.f82978a, liveDataM89797b, (C35109t) obj);
            }
        });
    }

    /* renamed from: j */
    public void m89791j() {
        final LiveData<List<Resource>> liveDataM157996o = C38267j.m157996o(getApplication(), AccountManager.m97946E().m97969F().getPuid(), 4);
        this.f82966a.addSource(liveDataM157996o, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SchoolSupplyStationViewModel.m89783b(this.f82974a, liveDataM157996o, (List) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
