package com.chaoxing.study.settings.cache;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import at.C2804e;
import com.chaoxing.study.settings.cache.CacheService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheViewModel extends AndroidViewModel {

    /* renamed from: a */
    public CacheService.BinderC24858i f94508a;

    /* renamed from: b */
    public MediatorLiveData<List<CacheItem>> f94509b;

    /* renamed from: a */
    public void m101633a(CacheItem cacheItem) {
        List<CacheItem> value = this.f94509b.getValue();
        value.add(cacheItem);
        this.f94509b.postValue(value);
    }

    /* renamed from: b */
    public LiveData<C2804e> m101634b() {
        CacheService.BinderC24858i binderC24858i = this.f94508a;
        return binderC24858i != null ? binderC24858i.m101628a(this.f94509b.getValue()) : new MediatorLiveData(new C2804e(0L, 1));
    }

    /* renamed from: c */
    public LiveData<List<CacheItem>> m101635c() {
        return this.f94508a.m101631d();
    }

    /* renamed from: d */
    public MediatorLiveData<List<CacheItem>> m101636d() {
        return this.f94509b;
    }

    /* renamed from: e */
    public boolean m101637e(CacheItem cacheItem) {
        Iterator<CacheItem> it = this.f94509b.getValue().iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getKey(), cacheItem.getKey())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public void m101639g() {
        this.f94509b.postValue(new ArrayList());
    }

    /* renamed from: h */
    public void m101640h(CacheItem cacheItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f94509b.getValue());
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (Objects.equals(((CacheItem) it.next()).getKey(), cacheItem.getKey())) {
                it.remove();
                break;
            }
        }
        this.f94509b.postValue(arrayList);
    }

    /* renamed from: i */
    public void m101641i(CacheService.BinderC24858i cacheBinder) {
        this.f94508a = cacheBinder;
    }

    public CacheViewModel(@NonNull Application application) {
        super(application);
        MediatorLiveData<List<CacheItem>> mediatorLiveData = new MediatorLiveData<>();
        this.f94509b = mediatorLiveData;
        mediatorLiveData.setValue(new ArrayList());
    }

    /* renamed from: f */
    public void m101638f() {
        m101639g();
        this.f94508a.m101632e();
    }
}
