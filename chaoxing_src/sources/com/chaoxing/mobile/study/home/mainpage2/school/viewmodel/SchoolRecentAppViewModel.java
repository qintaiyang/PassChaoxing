package com.chaoxing.mobile.study.home.mainpage2.school.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.List;
import p821on.C38267j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolRecentAppViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<Resource>> f82964a;

    /* renamed from: b */
    public final List<Resource> f82965b;

    /* renamed from: a */
    public static /* synthetic */ void m89777a(SchoolRecentAppViewModel schoolRecentAppViewModel, LiveData liveData, List list) {
        schoolRecentAppViewModel.f82964a.removeSource(liveData);
        schoolRecentAppViewModel.f82964a.postValue(list);
    }

    /* renamed from: b */
    public LiveData<List<Resource>> m89778b() {
        return this.f82964a;
    }

    /* renamed from: d */
    public List<Resource> m89780d() {
        return this.f82965b;
    }

    /* renamed from: e */
    public void m89781e(Resource resource) {
        if (this.f82965b.contains(resource)) {
            this.f82965b.remove(resource);
        } else {
            this.f82965b.add(resource);
        }
    }

    public SchoolRecentAppViewModel(@NonNull Application application) {
        super(application);
        this.f82964a = new MediatorLiveData<>();
        this.f82965b = new ArrayList();
    }

    /* renamed from: c */
    public void m89779c() {
        final LiveData<List<Resource>> liveDataM157996o = C38267j.m157996o(getApplication(), AccountManager.m97946E().m97969F().getPuid(), -1);
        this.f82964a.addSource(liveDataM157996o, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SchoolRecentAppViewModel.m89777a(this.f82972a, liveDataM157996o, (List) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
